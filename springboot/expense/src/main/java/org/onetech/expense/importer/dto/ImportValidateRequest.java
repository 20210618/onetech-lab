package org.onetech.expense.importer.dto;

public record ImportValidateRequest(String uploadId, MappingDto mapping, ImportOptions options) {
}
