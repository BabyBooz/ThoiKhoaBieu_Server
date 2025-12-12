package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.TeacherService;
import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.TeacherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    public ResponseEntity<ApiResponse<TeacherResponse>> create(@RequestBody TeacherRequest request) {
        TeacherResponse response = teacherService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<TeacherResponse>builder()
                        .code(1000)
                        .message("Teacher created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> update(@PathVariable Integer id, @RequestBody TeacherRequest request) {
        TeacherResponse response = teacherService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<TeacherResponse>builder()
                .code(1000)
                .message("Teacher updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        teacherService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Teacher deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> getById(@PathVariable Integer id) {
        TeacherResponse response = teacherService.getById(id);
        return ResponseEntity.ok(ApiResponse.<TeacherResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TeacherResponse>>> getAll() {
        List<TeacherResponse> response = teacherService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<TeacherResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<TeacherResponse>> getByCode(@PathVariable String code) {
        TeacherResponse response = teacherService.getByCode(code);
        return ResponseEntity.ok(ApiResponse.<TeacherResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

