package org.onetech.expense.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/meta")
public class MetaController {

    public record CategoriesMeta(List<String> expense, List<String> income) {
    }

    @GetMapping("/categories")
    public ApiResponse<CategoriesMeta> categories() {
        return ApiResponse.ok(new CategoriesMeta(Categories.EXPENSE_CATEGORIES, Categories.INCOME_CATEGORIES));
    }
}
