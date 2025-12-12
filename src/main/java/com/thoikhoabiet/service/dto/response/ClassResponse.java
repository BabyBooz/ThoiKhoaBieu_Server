package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassResponse {
    private Integer id;
    private String name;
    private String code;
    private Byte gradeLevelId;
    private String gradeLevelName;
    private Integer teacherId;
    private String teacherName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

