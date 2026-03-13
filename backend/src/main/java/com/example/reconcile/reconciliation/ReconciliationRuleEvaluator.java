package com.example.reconcile.reconciliation;

import com.example.reconcile.entity.ReconciliationRule;

import java.util.Map;

public interface ReconciliationRuleEvaluator {
    boolean supports(ReconciliationRule rule);
    boolean evaluate(Map<String, Object> bankTx, Map<String, Object> paymentTx, ReconciliationRule rule);
}
