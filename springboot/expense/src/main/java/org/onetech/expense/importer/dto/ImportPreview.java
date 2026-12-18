package org.onetech.expense.importer.dto;

import java.util.List;

public record ImportPreview(
        String uploadId,
        String name,
        String fileName,
        int totalRows,
        List<ColumnRef> headers,
        List<List<String>> sampleRows,
        int headerIndex,
        MappingDto mapping
) {
}
