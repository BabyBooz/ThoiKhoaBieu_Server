package com.thoikhoabiet.service.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassRequest {
    private String name;
    private String code;
    private Byte gradeLevelId;
    private Integer teacherId;
}

