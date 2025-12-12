package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentClassResponse {
    private Integer id;
    private Integer studentId;
    private String studentCode;
    private String studentName;
    private Integer classId;
    private String className;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

