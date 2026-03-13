package com.example.reconcile.reconciliation;

import com.example.reconcile.entity.ReconciliationRule;
import com.example.reconcile.enums.RuleType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class AmountMatchRuleEvaluator implements ReconciliationRuleEvaluator {
    @Override
    public boolean supports(ReconciliationRule rule) {
        return rule.getRuleType() == RuleType.AMOUNT_MATCH;
    }

    @Override
    public boolean evaluate(Map<String, Object> bankTx, Map<String, Object> paymentTx, ReconciliationRule rule) {
        String bankField = String.valueOf(rule.getRuleConfig().getOrDefault("bankField", "amount"));
        String paymentField = String.valueOf(rule.getRuleConfig().getOrDefault("paymentField", "amount"));
        BigDecimal bank = RuleSupport.toBigDecimal(RuleSupport.getField(bankTx, bankField));
        BigDecimal payment = RuleSupport.toBigDecimal(RuleSupport.getField(paymentTx, paymentField));
        return bank != null && payment != null && bank.compareTo(payment) == 0;
    }
}
