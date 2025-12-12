package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.SemesterService;
import com.thoikhoabiet.service.dto.request.SemesterRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.SemesterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/semesters")
@RequiredArgsConstructor
public class SemesterController {

    private final SemesterService semesterService;

    @PostMapping
    public ResponseEntity<ApiResponse<SemesterResponse>> create(@RequestBody SemesterRequest request) {
        SemesterResponse response = semesterService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<SemesterResponse>builder()
                        .code(1000)
                        .message("Semester created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SemesterResponse>> update(@PathVariable Integer id, @RequestBody SemesterRequest request) {
        SemesterResponse response = semesterService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<SemesterResponse>builder()
                .code(1000)
                .message("Semester updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        semesterService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Semester deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SemesterResponse>> getById(@PathVariable Integer id) {
        SemesterResponse response = semesterService.getById(id);
        return ResponseEntity.ok(ApiResponse.<SemesterResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getAll() {
        List<SemesterResponse> response = semesterService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<SemesterResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/year/{yearId}")
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getByYearId(@PathVariable Integer yearId) {
        List<SemesterResponse> response = semesterService.getByYearId(yearId);
        return ResponseEntity.ok(ApiResponse.<List<SemesterResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/current")
    public ResponseEntity<ApiResponse<SemesterResponse>> getCurrentSemester() {
        SemesterResponse response = semesterService.getCurrentSemester();
        return ResponseEntity.ok(ApiResponse.<SemesterResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

