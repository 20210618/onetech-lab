package org.onetech.expense.budget.dto;

import java.math.BigDecimal;

public record BudgetRequest(BigDecimal monthlyAmount) {
}
