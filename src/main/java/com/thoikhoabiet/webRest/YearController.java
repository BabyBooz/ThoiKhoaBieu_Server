package com.thoikhoabiet.webRest;

import com.thoikhoabiet.service.YearService;
import com.thoikhoabiet.service.dto.response.ApiResponse;
import com.thoikhoabiet.service.dto.request.YearRequest;
import com.thoikhoabiet.service.dto.response.YearResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/years")
@RequiredArgsConstructor
public class YearController {

    private final YearService yearService;

    @PostMapping
    public ResponseEntity<ApiResponse<YearResponse>> create(@RequestBody YearRequest request) {
        YearResponse response = yearService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<YearResponse>builder()
                        .code(1000)
                        .message("Year created successfully")
                        .result(response)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<YearResponse>> update(@PathVariable Integer id, @RequestBody YearRequest request) {
        YearResponse response = yearService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<YearResponse>builder()
                .code(1000)
                .message("Year updated successfully")
                .result(response)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        yearService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Year deleted successfully")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<YearResponse>> getById(@PathVariable Integer id) {
        YearResponse response = yearService.getById(id);
        return ResponseEntity.ok(ApiResponse.<YearResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<YearResponse>>> getAll() {
        List<YearResponse> response = yearService.getAll();
        return ResponseEntity.ok(ApiResponse.<List<YearResponse>>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<YearResponse>> getByName(@PathVariable String name) {
        YearResponse response = yearService.getByName(name);
        return ResponseEntity.ok(ApiResponse.<YearResponse>builder()
                .code(1000)
                .message("Success")
                .result(response)
                .build());
    }
}
