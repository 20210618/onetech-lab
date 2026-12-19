package org.onetech.expense.stats.dto;

import java.math.BigDecimal;

public record BudgetProgress(
        boolean enabled,
        BigDecimal monthlyAmount,
        BigDecimal used,
        BigDecimal ratio,
        BigDecimal timeRatio,
        BigDecimal forecast,
        BigDecimal diff,
        boolean overBudget
) {
}
