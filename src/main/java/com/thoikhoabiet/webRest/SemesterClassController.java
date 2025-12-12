package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.SemesterClassService;
import com.thoikhoabiet.service.dto.request.SemesterClassRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.SemesterClassResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/semester-classes")
@RequiredArgsConstructor
public class SemesterClassController {

    private final SemesterClassService semesterClassService;

    @PostMapping
    public ResponseEntity<ApiResponse<SemesterClassResponse>> create(@RequestBody SemesterClassRequest request) {
        try {
            SemesterClassResponse response = semesterClassService.create(request);
            return ResponseEntity.ok(ApiResponse.<SemesterClassResponse>builder()
                    .code(1000)
                    .message("Gán lớp học cho học kỳ thành công")
                    .result(response)
                    .build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.<SemesterClassResponse>builder()
                    .code(1001)
                    .message(e.getMessage())
                    .build());
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SemesterClassResponse>>> findAll() {
        List<SemesterClassResponse> responses = semesterClassService.findAll();
        return ResponseEntity.ok(ApiResponse.<List<SemesterClassResponse>>builder()
                .code(1000)
                .message("Lấy danh sách thành công")
                .result(responses)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SemesterClassResponse>> findById(@PathVariable Integer id) {
        try {
            SemesterClassResponse response = semesterClassService.findById(id);
            return ResponseEntity.ok(ApiResponse.<SemesterClassResponse>builder()
                    .code(1000)
                    .message("Lấy thông tin thành công")
                    .result(response)
                    .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<SemesterClassResponse>builder()
                            .code(1001)
                            .message(e.getMessage())
                            .build());
        }
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<SemesterClassResponse>>> findBySemesterId(@PathVariable Integer semesterId) {
        List<SemesterClassResponse> responses = semesterClassService.findBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.<List<SemesterClassResponse>>builder()
                .code(1000)
                .message("Lấy danh sách lớp theo học kỳ thành công")
                .result(responses)
                .build());
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<ApiResponse<List<SemesterClassResponse>>> findByClassId(@PathVariable Integer classId) {
        List<SemesterClassResponse> responses = semesterClassService.findByClassId(classId);
        return ResponseEntity.ok(ApiResponse.<List<SemesterClassResponse>>builder()
                .code(1000)
                .message("Lấy danh sách học kỳ theo lớp thành công")
                .result(responses)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        try {
            semesterClassService.delete(id);
            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .code(1000)
                    .message("Xóa thành công")
                    .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .code(1001)
                            .message(e.getMessage())
                            .build());
        }
    }
}

