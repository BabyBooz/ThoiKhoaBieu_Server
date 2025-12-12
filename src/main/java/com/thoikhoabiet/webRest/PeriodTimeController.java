package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.PeriodTimeService;
import com.thoikhoabiet.service.dto.request.PeriodTimeRequest;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.response.PeriodTimeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/period-times")
@RequiredArgsConstructor
public class PeriodTimeController {

    private final PeriodTimeService periodTimeService;

    @PostMapping
    public ResponseEntity<ApiResponse<PeriodTimeResponse>> create(@RequestBody PeriodTimeRequest request) {
        PeriodTimeResponse response = periodTimeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<PeriodTimeResponse>builder()
                        .code(1000)
                        .message("Period time created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PeriodTimeResponse>> update(@PathVariable Integer id, @RequestBody PeriodTimeRequest request) {
        PeriodTimeResponse response = periodTimeService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<PeriodTimeResponse>builder()
                .code(1000)
                .message("Period time updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        periodTimeService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Period time deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PeriodTimeResponse>> getById(@PathVariable Integer id) {
        PeriodTimeResponse response = periodTimeService.getById(id);
        return ResponseEntity.ok(ApiResponse.<PeriodTimeResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PeriodTimeResponse>>> getAll() {
        List<PeriodTimeResponse> response = periodTimeService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<PeriodTimeResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/period/{periodNumber}")
    public ResponseEntity<ApiResponse<PeriodTimeResponse>> getByPeriodNumber(@PathVariable Byte periodNumber) {
        PeriodTimeResponse response = periodTimeService.getByPeriodNumber(periodNumber);
        return ResponseEntity.ok(ApiResponse.<PeriodTimeResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}

