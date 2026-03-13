package com.example.reconcile.service;

import com.example.reconcile.dto.CreateRuleRequest;
import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.repository.ReconciliationRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RuleService {
    private final ReconciliationRuleRepository repository;
    private final ReconciliationBatchService batchService;

    public RuleService(ReconciliationRuleRepository repository, ReconciliationBatchService batchService) {
        this.repository = repository;
        this.batchService = batchService;
    }

    public ReconciliationRule create(Long batchId, CreateRuleRequest request) {
        ReconciliationRule rule = new ReconciliationRule();
        rule.setBatch(batchService.get(batchId));
        rule.setRuleType(request.ruleType());
        rule.setRuleConfig(request.ruleConfig());
        return repository.save(rule);
    }

    public List<ReconciliationRule> listByBatch(Long batchId) {
        return repository.findByBatchId(batchId);
    }
}
