package com.thoikhoabiet.service.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRequest {
    private String code;
    private String name;
    private String description;
}

