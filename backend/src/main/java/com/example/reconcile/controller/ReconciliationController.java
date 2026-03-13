package com.example.reconcile.controller;

import com.example.reconcile.dto.CreateBatchRequest;
import com.example.reconcile.dto.CreateRuleRequest;
import com.example.reconcile.entity.MerchantSettlement;
import com.example.reconcile.entity.ReconciliationBatch;
import com.example.reconcile.entity.ReconciliationResult;
import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.entity.TransactionRecord;
import com.example.reconcile.enums.SourceType;
import com.example.reconcile.service.ReconciliationBatchService;
import com.example.reconcile.service.ReconciliationService;
import com.example.reconcile.service.RuleService;
import com.example.reconcile.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/batches")
public class ReconciliationController {
    private final ReconciliationBatchService batchService;
    private final TransactionService transactionService;
    private final RuleService ruleService;
    private final ReconciliationService reconciliationService;

    public ReconciliationController(ReconciliationBatchService batchService,
                                    TransactionService transactionService,
                                    RuleService ruleService,
                                    ReconciliationService reconciliationService) {
        this.batchService = batchService;
        this.transactionService = transactionService;
        this.ruleService = ruleService;
        this.reconciliationService = reconciliationService;
    }

    @PostMapping
    public ReconciliationBatch createBatch(@Valid @RequestBody CreateBatchRequest request) {
        return batchService.create(request);
    }

    @GetMapping
    public List<ReconciliationBatch> listBatches() {
        return batchService.list();
    }

    @PostMapping("/{id}/transactions/bank")
    public List<TransactionRecord> uploadBankTransactions(@PathVariable Long id, @RequestBody List<Map<String, Object>> payloads) {
        return transactionService.saveTransactions(id, SourceType.BANK, payloads);
    }

    @PostMapping("/{id}/transactions/payment")
    public List<TransactionRecord> uploadPaymentTransactions(@PathVariable Long id, @RequestBody List<Map<String, Object>> payloads) {
        return transactionService.saveTransactions(id, SourceType.PAYMENT, payloads);
    }

    @Operation(summary = "Upload CSV or JSON transaction files")
    @PostMapping(value = "/{id}/transactions/upload-file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<TransactionRecord> uploadFile(@PathVariable Long id,
                                              @RequestParam SourceType sourceType,
                                              @RequestPart MultipartFile file) throws IOException {
        return transactionService.uploadFile(id, sourceType, file);
    }

    @PostMapping("/{id}/rules")
    public ReconciliationRule createRule(@PathVariable Long id, @Valid @RequestBody CreateRuleRequest request) {
        return ruleService.create(id, request);
    }

    @PostMapping("/{id}/reconcile")
    public List<ReconciliationResult> reconcile(@PathVariable Long id) {
        return reconciliationService.reconcile(id);
    }

    @GetMapping("/{id}/results")
    public List<ReconciliationResult> getResults(@PathVariable Long id) {
        return reconciliationService.results(id);
    }

    @GetMapping("/{id}/settlement")
    public List<MerchantSettlement> getSettlement(@PathVariable Long id) {
        return reconciliationService.settlements(id);
    }
}
