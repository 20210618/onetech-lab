package org.onetech.expense.source.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.onetech.expense.common.ApiResponse;
import org.onetech.expense.security.CurrentUser;
import org.onetech.expense.source.dto.DeleteSourceResult;
import org.onetech.expense.source.dto.SourceView;
import org.onetech.expense.source.service.SourceService;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/sources")
@RequiredArgsConstructor
public class SourceController {

    private final SourceService sourceService;

    @GetMapping
    public ApiResponse<List<SourceView>> list() {
        return ApiResponse.ok(sourceService.list(CurrentUser.id()));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<DeleteSourceResult> delete(@PathVariable long id) {
        return ApiResponse.ok(sourceService.delete(CurrentUser.id(), id));
    }

    @GetMapping("/{id}/file")
    public ResponseEntity<byte[]> file(@PathVariable long id) {
        SourceService.FilePayload payload = sourceService.file(CurrentUser.id(), id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename(payload.fileName(), StandardCharsets.UTF_8)
                .build());
        return ResponseEntity.ok().headers(headers).body(payload.bytes());
    }
}
