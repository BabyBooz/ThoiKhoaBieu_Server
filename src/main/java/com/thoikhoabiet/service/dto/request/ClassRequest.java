package com.thoikhoabiet.service.dto.request;

import java.time.LocalDateTime;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassRequest {
    private String name;
    private String code;
    private Byte gradeLevelId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

