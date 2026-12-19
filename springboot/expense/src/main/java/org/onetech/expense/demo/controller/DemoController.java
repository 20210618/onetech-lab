package org.onetech.expense.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.demo.dto.DemoResult;
import org.onetech.expense.demo.service.DemoService;
import org.onetech.expense.security.CurrentUser;

@RestController
@RequestMapping("/api/demo-data")
@RequiredArgsConstructor
public class DemoController {

    private final DemoService demoService;

    @PostMapping
    public ResponseEntity<ApiResponse<DemoResult>> generate() {
        DemoResult result = demoService.generate(CurrentUser.id());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(result));
    }
}
