package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DailySum {
    private String date;
    private BigDecimal amount;
    private long count;
}
