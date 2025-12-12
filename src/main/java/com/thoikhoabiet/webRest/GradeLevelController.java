package com.thoikhoabiet.webRest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.thoikhoabiet.service.GradeLevelService;
import com.thoikhoabiet.service.dto.request.GradeLevelRequest;
import com.thoikhoabiet.service.dto.response.GradeLevelResponse;
import com.thoikhoabiet.service.dto.response.ApiResponse;

@RestController
@RequestMapping("/api/grade-levels")
@RequiredArgsConstructor
public class GradeLevelController {

  private final GradeLevelService gradeLevelService;

  // =============================
  //            CREATE
  // =============================
  @PostMapping
  public ResponseEntity<ApiResponse<GradeLevelResponse>> create(@RequestBody GradeLevelRequest request) {
    GradeLevelResponse response = gradeLevelService.create(request);

    return ResponseEntity.status(HttpStatus.CREATED)
        .body(ApiResponse.<GradeLevelResponse>builder()
            .code(1000)
            .message("Grade level created successfully")
            .result(response)
            .build());
  }

  // =============================
  //            UPDATE
  // =============================
  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<GradeLevelResponse>> update(
      @PathVariable Byte id,
      @RequestBody GradeLevelRequest request) {

    GradeLevelResponse response = gradeLevelService.update(id, request);

    return ResponseEntity.ok(ApiResponse.<GradeLevelResponse>builder()
        .code(1000)
        .message("Grade level updated successfully")
        .result(response)
        .build());
  }

  // =============================
  //            DELETE
  // =============================
  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Byte id) {
    gradeLevelService.delete(id);

    return ResponseEntity.ok(ApiResponse.<Void>builder()
        .code(1000)
        .message("Grade level deleted successfully")
        .build());
  }

  // =============================
  //         GET BY ID
  // =============================
  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<GradeLevelResponse>> getById(@PathVariable Byte id) {
    GradeLevelResponse response = gradeLevelService.getById(id);

    return ResponseEntity.ok(ApiResponse.<GradeLevelResponse>builder()
        .code(1000)
        .message("Success")
        .result(response)
        .build());
  }

  // =============================
  //        GET BY CODE
  // =============================
  @GetMapping("/code/{code}")
  public ResponseEntity<ApiResponse<GradeLevelResponse>> getByCode(@PathVariable String code) {
    GradeLevelResponse response = gradeLevelService.getByCode(code);

    return ResponseEntity.ok(ApiResponse.<GradeLevelResponse>builder()
        .code(1000)
        .message("Success")
        .result(response)
        .build());
  }

  // =============================
  //           GET ALL
  // =============================
  @GetMapping
  public ResponseEntity<ApiResponse<List<GradeLevelResponse>>> getAll() {
    List<GradeLevelResponse> responses = gradeLevelService.getAll();

    return ResponseEntity.ok(ApiResponse.<List<GradeLevelResponse>>builder()
        .code(1000)
        .message("Success")
        .result(responses)
        .build());
  }
}
