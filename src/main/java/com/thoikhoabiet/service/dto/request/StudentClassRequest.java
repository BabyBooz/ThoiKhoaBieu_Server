package com.thoikhoabiet.service.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentClassRequest {
    private Integer studentId;
    private Integer classId;
}

