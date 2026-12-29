package org.onetech.expense.stats.dto;

import java.math.BigDecimal;

public record Slot(String label, String full, BigDecimal current, BigDecimal previous, boolean future, boolean today,
                   BigDecimal incomeCurrent, BigDecimal incomePrevious) {
}
