package org.onetech.expense.source.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class SourceView {
    private long id;
    private String name;
    private String kind;
    private long count;
    private String firstDate;
    private String lastDate;
    private OffsetDateTime importedAt;
    private String fileName;
    private Long fileSize;
}
