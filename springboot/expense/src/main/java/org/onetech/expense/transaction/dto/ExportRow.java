package org.onetech.expense.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportRow {
    private String date;
    private String time;
    private String type;
    private String merchant;
    private String category;
    private BigDecimal amount;
    private String note;
    private String sourceName;
}
