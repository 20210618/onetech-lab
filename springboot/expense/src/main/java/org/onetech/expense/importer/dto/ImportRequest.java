package org.onetech.expense.importer.dto;

public record ImportRequest(String uploadId, MappingDto mapping, ImportOptions options, String sourceName) {
}
