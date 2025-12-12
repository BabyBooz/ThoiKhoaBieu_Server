package com.thoikhoabiet.service.dto.response;
import java.time.LocalDateTime;
import java.time.LocalDate;

import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class YearResponse {

    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
    private LocalDate endDate;
    private LocalDate startDate;
    private String name;
    private Integer id;
}




