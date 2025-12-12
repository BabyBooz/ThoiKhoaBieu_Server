package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.StudentService;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.StudentResponse;
import com.thoikhoabiet.service.dto.request.StudentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponse>> create(@RequestBody StudentRequest request) {
        StudentResponse response = studentService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<StudentResponse>builder()
                        .code(1000)
                        .message("Student created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> update(@PathVariable Integer id, @RequestBody StudentRequest request) {
        StudentResponse response = studentService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<StudentResponse>builder()
                .code(1000)
                .message("Student updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        studentService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Student deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getById(@PathVariable Integer id) {
        StudentResponse response = studentService.getById(id);
        return ResponseEntity.ok(ApiResponse.<StudentResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAll() {
        List<StudentResponse> response = studentService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<StudentResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<StudentResponse>> getByCode(@PathVariable String code) {
        StudentResponse response = studentService.getByCode(code);
        return ResponseEntity.ok(ApiResponse.<StudentResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

