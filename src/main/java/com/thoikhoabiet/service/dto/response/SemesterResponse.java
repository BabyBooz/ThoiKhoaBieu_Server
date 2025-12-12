package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemesterResponse {
    private Integer id;
    private Integer yearId;
    private String yearName;
    private String name;
    private Byte semesterNumber;
    private Byte semesterCurrent;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

