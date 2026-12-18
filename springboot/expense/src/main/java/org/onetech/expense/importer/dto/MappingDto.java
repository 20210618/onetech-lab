package org.onetech.expense.importer.dto;

public record MappingDto(
        Integer date,
        Integer time,
        Integer amount,
        Integer merchant,
        Integer category,
        Integer type,
        Integer note
) {
}
