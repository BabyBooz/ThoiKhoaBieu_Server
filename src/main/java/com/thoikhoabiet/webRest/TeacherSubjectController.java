package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.TeacherSubjectService;
import com.thoikhoabiet.service.dto.request.TeacherSubjectRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.TeacherSubjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher-subjects")
@RequiredArgsConstructor
public class TeacherSubjectController {

    private final TeacherSubjectService teacherSubjectService;

    @PostMapping
    public ResponseEntity<ApiResponse<TeacherSubjectResponse>> create(@RequestBody TeacherSubjectRequest request) {
        TeacherSubjectResponse response = teacherSubjectService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<TeacherSubjectResponse>builder()
                        .code(1000)
                        .message("Teacher-Subject assignment created successfully")
                        .result(response)
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        teacherSubjectService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Teacher-Subject assignment deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherSubjectResponse>> getById(@PathVariable Integer id) {
        TeacherSubjectResponse response = teacherSubjectService.getById(id);
        return ResponseEntity.ok(ApiResponse.<TeacherSubjectResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TeacherSubjectResponse>>> getAll() {
        List<TeacherSubjectResponse> response = teacherSubjectService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<TeacherSubjectResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<ApiResponse<List<TeacherSubjectResponse>>> getByTeacherId(@PathVariable Integer teacherId) {
        List<TeacherSubjectResponse> response = teacherSubjectService.getByTeacherId(teacherId);
        return ResponseEntity.ok(ApiResponse.<List<TeacherSubjectResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<ApiResponse<List<TeacherSubjectResponse>>> getBySubjectId(@PathVariable Integer subjectId) {
        List<TeacherSubjectResponse> response = teacherSubjectService.getBySubjectId(subjectId);
        return ResponseEntity.ok(ApiResponse.<List<TeacherSubjectResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

