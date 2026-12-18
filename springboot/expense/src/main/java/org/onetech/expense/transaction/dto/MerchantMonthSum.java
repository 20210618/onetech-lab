package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MerchantMonthSum {
    private String merchant;
    private String month;
    private BigDecimal amount;
    private long count;
}
