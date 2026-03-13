package com.example.reconcile.reconciliation;

import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.enums.RuleType;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
public class FieldMappingRuleEvaluator implements ReconciliationRuleEvaluator {
    @Override
    public boolean supports(ReconciliationRule rule) {
        return rule.getRuleType() == RuleType.CUSTOM_FIELD_MAPPING;
    }

    @Override
    public boolean evaluate(Map<String, Object> bankTx, Map<String, Object> paymentTx, ReconciliationRule rule) {
        String bankField = String.valueOf(rule.getRuleConfig().get("bankField"));
        String paymentField = String.valueOf(rule.getRuleConfig().get("paymentField"));
        return Objects.equals(String.valueOf(bankTx.get(bankField)), String.valueOf(paymentTx.get(paymentField)));
    }
}
