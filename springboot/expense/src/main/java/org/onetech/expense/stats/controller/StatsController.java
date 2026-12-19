package org.onetech.expense.stats.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.security.CurrentUser;
import org.onetech.expense.stats.dto.StatsResponse;
import org.onetech.expense.stats.service.StatsService;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatsController {

    private final StatsService statsService;

    @GetMapping
    public ApiResponse<StatsResponse> stats(
            @RequestParam(required = false, defaultValue = "month") String period,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate anchor) {
        return ApiResponse.ok(statsService.stats(CurrentUser.id(), period, anchor));
    }
}
