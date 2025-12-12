package com.thoikhoabiet.service.dto.request;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemesterRequest {
    private Integer yearId;
    private String name;
    private Byte semesterNumber;
    private Byte semesterCurrent;
    private LocalDate startDate;
    private LocalDate endDate;
}

