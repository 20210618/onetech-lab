package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CategorySum {
    private String category;
    private BigDecimal amount;
    private long count;
}
