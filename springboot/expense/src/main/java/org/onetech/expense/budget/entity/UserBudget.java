package org.onetech.expense.budget.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
public class UserBudget {
    private Long userId;
    private BigDecimal monthlyAmount;
    private OffsetDateTime updatedAt;
}
