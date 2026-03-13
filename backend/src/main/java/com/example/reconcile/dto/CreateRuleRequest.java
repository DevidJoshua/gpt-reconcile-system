package com.example.reconcile.dto;

import com.example.reconcile.enums.RuleType;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record CreateRuleRequest(@NotNull RuleType ruleType, @NotNull Map<String, Object> ruleConfig) {
}
