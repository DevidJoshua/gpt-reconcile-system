package com.example.reconcile.service;

import com.example.reconcile.entity.MerchantSettlement;
import com.example.reconcile.entity.ReconciliationResult;
import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.entity.TransactionRecord;
import com.example.reconcile.enums.ReconciliationStatus;
import com.example.reconcile.enums.SettlementStatus;
import com.example.reconcile.enums.SourceType;
import com.example.reconcile.reconciliation.ReconciliationRuleEvaluator;
import com.example.reconcile.repository.MerchantSettlementRepository;
import com.example.reconcile.repository.ReconciliationResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ReconciliationService {
    private final TransactionService transactionService;
    private final RuleService ruleService;
    private final ReconciliationBatchService batchService;
    private final ReconciliationResultRepository resultRepository;
    private final MerchantSettlementRepository settlementRepository;
    private final List<ReconciliationRuleEvaluator> evaluators;

    public ReconciliationService(TransactionService transactionService,
                                 RuleService ruleService,
                                 ReconciliationBatchService batchService,
                                 ReconciliationResultRepository resultRepository,
                                 MerchantSettlementRepository settlementRepository,
                                 List<ReconciliationRuleEvaluator> evaluators) {
        this.transactionService = transactionService;
        this.ruleService = ruleService;
        this.batchService = batchService;
        this.resultRepository = resultRepository;
        this.settlementRepository = settlementRepository;
        this.evaluators = evaluators;
    }

    @Transactional
    public List<ReconciliationResult> reconcile(Long batchId) {
        resultRepository.deleteByBatchId(batchId);
        settlementRepository.deleteByBatchId(batchId);

        List<TransactionRecord> banks = transactionService.findByBatchAndSource(batchId, SourceType.BANK);
        List<TransactionRecord> payments = transactionService.findByBatchAndSource(batchId, SourceType.PAYMENT);
        List<ReconciliationRule> rules = ruleService.listByBatch(batchId);

        Set<Long> usedPayments = new HashSet<>();
        List<ReconciliationResult> results = new ArrayList<>();

        for (TransactionRecord bank : banks) {
            TransactionRecord matched = null;
            for (TransactionRecord payment : payments) {
                if (usedPayments.contains(payment.getId())) continue;
                if (isMatch(bank, payment, rules)) {
                    matched = payment;
                    usedPayments.add(payment.getId());
                    break;
                }
            }
            ReconciliationResult result = new ReconciliationResult();
            result.setBatch(batchService.get(batchId));
            result.setBankTransaction(bank);
            if (matched != null) {
                result.setPaymentTransaction(matched);
                result.setStatus(ReconciliationStatus.MATCHED);
                result.setReason("All rules satisfied");
                createSettlement(batchId, matched);
            } else {
                result.setStatus(ReconciliationStatus.UNMATCHED_BANK);
                result.setReason("No payment record satisfied configured rules");
            }
            results.add(result);
        }

        for (TransactionRecord payment : payments) {
            if (!usedPayments.contains(payment.getId())) {
                ReconciliationResult result = new ReconciliationResult();
                result.setBatch(batchService.get(batchId));
                result.setPaymentTransaction(payment);
                result.setStatus(ReconciliationStatus.UNMATCHED_PAYMENT);
                result.setReason("Payment has no corresponding bank transaction");
                results.add(result);
            }
        }

        return resultRepository.saveAll(results);
    }

    private boolean isMatch(TransactionRecord bank, TransactionRecord payment, List<ReconciliationRule> rules) {
        for (ReconciliationRule rule : rules) {
            ReconciliationRuleEvaluator evaluator = evaluators.stream()
                    .filter(e -> e.supports(rule))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("No evaluator for " + rule.getRuleType()));
            if (!evaluator.evaluate(bank.getPayload(), payment.getPayload(), rule)) {
                return false;
            }
        }
        return true;
    }

    private void createSettlement(Long batchId, TransactionRecord payment) {
        Map<String, Object> payload = payment.getPayload();
        MerchantSettlement settlement = new MerchantSettlement();
        settlement.setBatch(batchService.get(batchId));
        settlement.setMerchantId(String.valueOf(payload.getOrDefault("merchantId", "UNKNOWN")));
        settlement.setAmount(new BigDecimal(String.valueOf(payload.getOrDefault("amount", "0"))));
        settlement.setStatus(SettlementStatus.READY);
        settlementRepository.save(settlement);
    }

    public List<ReconciliationResult> results(Long batchId) {
        return resultRepository.findByBatchId(batchId);
    }

    public List<MerchantSettlement> settlements(Long batchId) {
        return settlementRepository.findByBatchId(batchId);
    }
}
