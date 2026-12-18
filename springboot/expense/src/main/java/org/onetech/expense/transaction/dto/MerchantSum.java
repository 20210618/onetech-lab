package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MerchantSum {
    private String merchant;
    private BigDecimal amount;
    private long count;
}
