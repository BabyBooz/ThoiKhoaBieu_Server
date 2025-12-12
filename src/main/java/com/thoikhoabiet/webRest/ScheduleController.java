package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.ScheduleService;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.ScheduleDetailResponse;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    public ResponseEntity<ApiResponse<ScheduleResponse>> create(@RequestBody ScheduleRequest request) {
        ScheduleResponse response = scheduleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ScheduleResponse>builder()
                        .code(1000)
                        .message("Schedule created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleResponse>> update(@PathVariable Integer id, @RequestBody ScheduleRequest request) {
        ScheduleResponse response = scheduleService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<ScheduleResponse>builder()
                .code(1000)
                .message("Schedule updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        scheduleService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Schedule deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleResponse>> getById(@PathVariable Integer id) {
        ScheduleResponse response = scheduleService.getById(id);
        return ResponseEntity.ok(ApiResponse.<ScheduleResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getAll() {
        List<ScheduleResponse> response = scheduleService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByClassId(@PathVariable Integer classId) {
        List<ScheduleResponse> response = scheduleService.getByClassId(classId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByTeacherId(@PathVariable Integer teacherId) {
        List<ScheduleResponse> response = scheduleService.getByTeacherId(teacherId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getBySemesterId(@PathVariable Integer semesterId) {
        List<ScheduleResponse> response = scheduleService.getBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/class/{classId}/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByClassIdAndSemesterId(
            @PathVariable Integer classId, @PathVariable Integer semesterId) {
        List<ScheduleResponse> response = scheduleService.getByClassIdAndSemesterId(classId, semesterId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/teacher/{teacherId}/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByTeacherIdAndSemesterId(
            @PathVariable Integer teacherId, @PathVariable Integer semesterId) {
        List<ScheduleResponse> response = scheduleService.getByTeacherIdAndSemesterId(teacherId, semesterId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<ScheduleDetailResponse>>> getScheduleDetails(
            @RequestParam(required = false) String yearName,
            @RequestParam(required = false) Integer semesterId,
            @RequestParam(required = false) Integer classId) {
        List<ScheduleDetailResponse> response = scheduleService.getScheduleDetails(yearName, semesterId, classId);
        return ResponseEntity.ok(ApiResponse.<List<ScheduleDetailResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}
