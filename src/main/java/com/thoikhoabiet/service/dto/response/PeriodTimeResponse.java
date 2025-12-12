package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeriodTimeResponse {
    private Integer id;
    private Byte periodNumber;
    private LocalTime startTime;
    private LocalTime endTime;
}

