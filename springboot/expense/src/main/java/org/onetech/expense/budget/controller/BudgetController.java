package org.onetech.expense.budget.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.onetech.expense.budget.dto.BudgetRequest;
import org.onetech.expense.budget.dto.BudgetView;
import org.onetech.expense.budget.service.BudgetService;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.security.CurrentUser;

@RestController
@RequestMapping("/api/budget")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    @GetMapping
    public ApiResponse<BudgetView> get() {
        return ApiResponse.ok(budgetService.get(CurrentUser.id()));
    }

    @PutMapping
    public ApiResponse<BudgetView> put(@RequestBody BudgetRequest request) {
        return ApiResponse.ok(budgetService.put(CurrentUser.id(), request.monthlyAmount()));
    }
}
