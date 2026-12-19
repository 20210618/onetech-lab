package org.onetech.expense.importer.entity;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ImportUpload {
    private String id;
    private Long userId;
    private String kind;
    private String fileName;
    private String storedPath;
    private Long fileSize;
    private OffsetDateTime createdAt;
}
