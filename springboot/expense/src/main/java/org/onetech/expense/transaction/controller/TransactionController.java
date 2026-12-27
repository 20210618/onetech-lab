package org.onetech.expense.transaction.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.common.PageResult;
import org.onetech.expense.security.CurrentUser;
import org.onetech.expense.transaction.dto.TransactionRequest;
import org.onetech.expense.transaction.dto.TransactionView;
import org.onetech.expense.transaction.service.TransactionService;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ApiResponse<PageResult<TransactionView>> list(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "60") int size) {
        return ApiResponse.ok(transactionService.list(CurrentUser.id(), from, to, category, keyword, type, page, size));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TransactionView>> create(@RequestBody TransactionRequest request) {
        TransactionView view = transactionService.create(CurrentUser.id(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(view));
    }

    @PutMapping("/{id}")
    public ApiResponse<TransactionView> update(@PathVariable long id, @RequestBody TransactionRequest request) {
        return ApiResponse.ok(transactionService.update(CurrentUser.id(), id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable long id) {
        transactionService.delete(CurrentUser.id(), id);
        return ApiResponse.ok();
    }
}
