package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TimeSum {
    private String time;
    private BigDecimal amount;
    private long count;
}
