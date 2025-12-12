package com.thoikhoabiet.service.dto.request;
import java.time.LocalDate;

import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class YearRequest {
    private LocalDate endDate;
    private LocalDate startDate;
    private String name;

}
