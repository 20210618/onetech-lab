package org.onetech.expense.importer.dto;

public record ImportOptions(Boolean negativeIsExpense, Boolean dedupe) {

    public boolean negativeIsExpenseOrDefault() {
        return Boolean.TRUE.equals(negativeIsExpense);
    }

    public boolean dedupeOrDefault() {
        return dedupe == null || dedupe;
    }
}
