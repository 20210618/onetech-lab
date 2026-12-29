package org.onetech.expense.importer.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.importer.dto.ImportPreview;
import org.onetech.expense.importer.dto.ImportRequest;
import org.onetech.expense.importer.dto.ImportResult;
import org.onetech.expense.importer.dto.ImportValidateRequest;
import org.onetech.expense.importer.dto.ImportValidateResult;
import org.onetech.expense.importer.service.ImportService;
import org.onetech.expense.security.CurrentUser;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/imports")
@RequiredArgsConstructor
public class ImportController {

    private final ImportService importService;

    @PostMapping(value = "/preview", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ImportPreview> preview(@RequestParam(required = false) MultipartFile file,
                                              @RequestParam(required = false) String text,
                                              @RequestParam(required = false) String name) {
        return ApiResponse.ok(importService.preview(CurrentUser.id(), file, text, name));
    }

    @PostMapping("/preview/validate")
    public ApiResponse<ImportValidateResult> validate(@RequestBody ImportValidateRequest request) {
        return ApiResponse.ok(importService.validate(CurrentUser.id(), request));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ImportResult>> commit(@RequestBody ImportRequest request) {
        ImportResult result = importService.commit(CurrentUser.id(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(result));
    }

    @DeleteMapping("/{uploadId}")
    public ApiResponse<Void> cancel(@PathVariable String uploadId) {
        importService.cancel(CurrentUser.id(), uploadId);
        return ApiResponse.ok();
    }

    @GetMapping("/template")
    public ResponseEntity<byte[]> template() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("text", "csv", StandardCharsets.UTF_8));
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename("收支账本-导入模板.csv", StandardCharsets.UTF_8)
                .build());
        return ResponseEntity.ok().headers(headers).body(importService.template());
    }
}
