package com.thoikhoabiet.service.dto.request;

import lombok.*;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeriodTimeRequest {
    private Integer id;
    private Byte periodNumber;
    private LocalTime startTime;
    private LocalTime endTime;
}

