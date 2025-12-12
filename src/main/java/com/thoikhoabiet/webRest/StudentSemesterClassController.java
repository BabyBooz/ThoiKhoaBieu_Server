package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.StudentSemesterClassService;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-semester-classes")
@RequiredArgsConstructor
public class StudentSemesterClassController {

    private final StudentSemesterClassService studentSemesterClassService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentSemesterClassResponse>> create(@RequestBody StudentSemesterClassRequest request) {
        StudentSemesterClassResponse response = studentSemesterClassService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<StudentSemesterClassResponse>builder()
                        .code(1000)
                        .message("Student semester class created successfully")
                        .result(response)
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        studentSemesterClassService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Student semester class deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentSemesterClassResponse>> getById(@PathVariable Integer id) {
        StudentSemesterClassResponse response = studentSemesterClassService.getById(id);
        return ResponseEntity.ok(ApiResponse.<StudentSemesterClassResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentSemesterClassResponse>>> getAll() {
        List<StudentSemesterClassResponse> responses = studentSemesterClassService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<StudentSemesterClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(responses)
                .build());
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<StudentSemesterClassResponse>>> getByStudentId(@PathVariable Integer studentId) {
        List<StudentSemesterClassResponse> responses = studentSemesterClassService.getByStudentId(studentId);
        return ResponseEntity.ok(ApiResponse.<List<StudentSemesterClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(responses)
                .build());
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<ApiResponse<List<StudentSemesterClassResponse>>> getByClassId(@PathVariable Integer classId) {
        List<StudentSemesterClassResponse> responses = studentSemesterClassService.getByClassId(classId);
        return ResponseEntity.ok(ApiResponse.<List<StudentSemesterClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(responses)
                .build());
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<StudentSemesterClassResponse>>> getBySemesterId(@PathVariable Integer semesterId) {
        List<StudentSemesterClassResponse> responses = studentSemesterClassService.getBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.<List<StudentSemesterClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(responses)
                .build());
    }

    @GetMapping("/class/{classId}/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<StudentSemesterClassResponse>>> getByClassIdAndSemesterId(
            @PathVariable Integer classId, @PathVariable Integer semesterId) {
        List<StudentSemesterClassResponse> responses = studentSemesterClassService.getByClassIdAndSemesterId(classId, semesterId);
        return ResponseEntity.ok(ApiResponse.<List<StudentSemesterClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(responses)
                .build());
    }
}

