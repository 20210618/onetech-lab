package org.onetech.expense.source.entity;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ExpenseSource {
    private Long id;
    private Long userId;
    private String name;
    private String kind;
    private String fileName;
    private String filePath;
    private Long fileSize;
    private OffsetDateTime importedAt;
}
