package com.thoikhoabiet.service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemesterClassResponse {
    private Integer id;
    private Integer semesterId;
    private String semesterName;
    private Integer classId;
    private String className;
    private LocalDateTime createdAt;
}

