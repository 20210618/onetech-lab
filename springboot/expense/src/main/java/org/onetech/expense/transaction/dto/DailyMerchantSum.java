package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DailyMerchantSum {
    private String date;
    private String merchant;
    private BigDecimal amount;
}
