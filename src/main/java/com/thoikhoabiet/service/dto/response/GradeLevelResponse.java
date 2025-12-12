package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeLevelResponse {
    private Byte id;
    private String name;
    private String code;
    private Integer ord;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

