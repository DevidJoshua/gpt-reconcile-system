package com.example.reconcile.reconciliation;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Map;

public final class RuleSupport {
    private RuleSupport() {}

    public static Object getField(Map<String, Object> data, String field) {
        return data.get(field);
    }

    public static BigDecimal toBigDecimal(Object value) {
        if (value == null) return null;
        try {
            return new BigDecimal(String.valueOf(value));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    public static Instant toInstant(Object value) {
        if (value == null) return null;
        try {
            return Instant.parse(String.valueOf(value));
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
