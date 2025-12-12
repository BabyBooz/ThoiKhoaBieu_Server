package com.thoikhoabiet.service.dto.request;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class GradeLevelRequest {
    private Integer ord;
    private String code;
    private String name;
}


