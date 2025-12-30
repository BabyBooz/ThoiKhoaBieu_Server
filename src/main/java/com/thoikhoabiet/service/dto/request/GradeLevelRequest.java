package com.thoikhoabiet.service.dto.request;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class GradeLevelRequest {
    private Byte Id;
    private String name;
    private String code;
    private Integer ord;
}


