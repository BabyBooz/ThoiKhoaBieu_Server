package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.StudentClassService;
import com.thoikhoabiet.service.dto.request.StudentClassRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.StudentClassResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-classes")
@RequiredArgsConstructor
public class StudentClassController {

    private final StudentClassService studentClassService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentClassResponse>> create(@RequestBody StudentClassRequest request) {
        StudentClassResponse response = studentClassService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<StudentClassResponse>builder()
                        .code(1000)
                        .message("Student-Class assignment created successfully")
                        .result(response)
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        studentClassService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Student-Class assignment deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentClassResponse>> getById(@PathVariable Integer id) {
        StudentClassResponse response = studentClassService.getById(id);
        return ResponseEntity.ok(ApiResponse.<StudentClassResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentClassResponse>>> getAll() {
        List<StudentClassResponse> response = studentClassService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<StudentClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<StudentClassResponse>>> getByStudentId(@PathVariable Integer studentId) {
        List<StudentClassResponse> response = studentClassService.getByStudentId(studentId);
        return ResponseEntity.ok(ApiResponse.<List<StudentClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<ApiResponse<List<StudentClassResponse>>> getByClassId(@PathVariable Integer classId) {
        List<StudentClassResponse> response = studentClassService.getByClassId(classId);
        return ResponseEntity.ok(ApiResponse.<List<StudentClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

