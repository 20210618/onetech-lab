package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SmallSum {
    private long count;
    private BigDecimal amount;
}
