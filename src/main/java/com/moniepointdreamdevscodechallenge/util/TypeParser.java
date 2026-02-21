package com.moniepointdreamdevscodechallenge.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class TypeParser {
    public static BigDecimal parseSafe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }
        try {
            String cleanValue = value.trim().replaceAll("[^\\d.-]", "");
            return new BigDecimal(cleanValue).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    public static Timestamp parseTimestamp(String value) {
        if (value == null || value.trim().isEmpty() || "NOT-A-DATE".equalsIgnoreCase(value)) {
            return null;
        }
        try {
            return Timestamp.valueOf(LocalDateTime.parse(value.trim()));
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
