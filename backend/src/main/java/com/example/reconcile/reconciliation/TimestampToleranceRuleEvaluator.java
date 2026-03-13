package com.example.reconcile.reconciliation;

import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.enums.RuleType;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

@Component
public class TimestampToleranceRuleEvaluator implements ReconciliationRuleEvaluator {
    @Override
    public boolean supports(ReconciliationRule rule) {
        return rule.getRuleType() == RuleType.TIMESTAMP_TOLERANCE;
    }

    @Override
    public boolean evaluate(Map<String, Object> bankTx, Map<String, Object> paymentTx, ReconciliationRule rule) {
        String bankField = String.valueOf(rule.getRuleConfig().getOrDefault("bankField", "timestamp"));
        String paymentField = String.valueOf(rule.getRuleConfig().getOrDefault("paymentField", "timestamp"));
        long tolerance = Long.parseLong(String.valueOf(rule.getRuleConfig().getOrDefault("toleranceSeconds", 30)));
        Instant bank = RuleSupport.toInstant(bankTx.get(bankField));
        Instant payment = RuleSupport.toInstant(paymentTx.get(paymentField));
        return bank != null && payment != null && Math.abs(Duration.between(bank, payment).getSeconds()) <= tolerance;
    }
}
