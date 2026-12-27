package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionView {
    private long id;
    private String date;
    private String time;
    private String type;
    private String merchant;
    private String note;
    private String category;
    private BigDecimal amount;
    private Boolean excluded;
    private Long sourceId;
    private String sourceName;
}
