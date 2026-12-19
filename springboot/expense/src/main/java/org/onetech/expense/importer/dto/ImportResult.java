package org.onetech.expense.importer.dto;

public record ImportResult(
        long sourceId,
        int imported,
        int duplicates,
        int income,
        int skipped,
        int total,
        String firstDate,
        String lastDate
) {
}
