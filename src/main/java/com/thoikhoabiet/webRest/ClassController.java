package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.ClassService;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.ClassResponse;
import com.thoikhoabiet.service.dto.request.ClassRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClassResponse>> create(@RequestBody ClassRequest request) {
        ClassResponse response = classService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ClassResponse>builder()
                        .code(1000)
                        .message("Class created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassResponse>> update(@PathVariable Integer id, @RequestBody ClassRequest request) {
        ClassResponse response = classService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<ClassResponse>builder()
                .code(1000)
                .message("Class updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        classService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Class deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassResponse>> getById(@PathVariable Integer id) {
        ClassResponse response = classService.getById(id);
        return ResponseEntity.ok(ApiResponse.<ClassResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClassResponse>>> getAll() {
        List<ClassResponse> response = classService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<ClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }


    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<ApiResponse<List<ClassResponse>>> getByTeacherId(@PathVariable Integer teacherId) {
        List<ClassResponse> response = classService.getByTeacherId(teacherId);
        return ResponseEntity.ok(ApiResponse.<List<ClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/grade-level/{gradeLevelId}")
    public ResponseEntity<ApiResponse<List<ClassResponse>>> getByGradeLevelId(@PathVariable Byte gradeLevelId) {
        List<ClassResponse> response = classService.getByGradeLevelId(gradeLevelId);
        return ResponseEntity.ok(ApiResponse.<List<ClassResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

