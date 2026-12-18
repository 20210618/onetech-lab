package org.onetech.expense.importer.dto;

import org.onetech.expense.transaction.dto.TransactionView;

import java.util.List;

public record ImportValidateResult(
        int validCount,
        int duplicates,
        int income,
        List<SkippedRow> skips,
        List<TransactionView> samples,
        MappingErrors errors
) {
    public record MappingErrors(String date, String amount) {
    }
}
