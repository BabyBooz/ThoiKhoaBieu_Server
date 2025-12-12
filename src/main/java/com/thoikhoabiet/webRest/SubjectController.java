package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.SubjectService;
import com.thoikhoabiet.service.dto.request.SubjectRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.SubjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping
    public ResponseEntity<ApiResponse<SubjectResponse>> create(@RequestBody SubjectRequest request) {
        SubjectResponse response = subjectService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<SubjectResponse>builder()
                        .code(1000)
                        .message("Subject created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SubjectResponse>> update(@PathVariable Integer id, @RequestBody SubjectRequest request) {
        SubjectResponse response = subjectService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<SubjectResponse>builder()
                .code(1000)
                .message("Subject updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        subjectService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Subject deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SubjectResponse>> getById(@PathVariable Integer id) {
        SubjectResponse response = subjectService.getById(id);
        return ResponseEntity.ok(ApiResponse.<SubjectResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getAll() {
        List<SubjectResponse> response = subjectService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<SubjectResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<SubjectResponse>> getByCode(@PathVariable String code) {
        SubjectResponse response = subjectService.getByCode(code);
        return ResponseEntity.ok(ApiResponse.<SubjectResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

