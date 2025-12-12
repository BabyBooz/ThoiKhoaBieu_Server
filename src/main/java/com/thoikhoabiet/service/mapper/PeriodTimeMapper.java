package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.service.dto.response.PeriodTimeResponse;
import com.thoikhoabiet.domain.PeriodTime;
import com.thoikhoabiet.service.dto.request.PeriodTimeRequest;
import org.springframework.stereotype.Component;

@Component
public class PeriodTimeMapper {

    public PeriodTime toEntity(PeriodTimeRequest request) {
        return PeriodTime.builder()
                .periodNumber(request.getPeriodNumber())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();
    }

    public PeriodTimeResponse toResponse(PeriodTime entity) {
        return PeriodTimeResponse.builder()
                .id(entity.getId())
                .periodNumber(entity.getPeriodNumber())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .build();
    }

    public void updateEntity(PeriodTime entity, PeriodTimeRequest request) {
        entity.setPeriodNumber(request.getPeriodNumber());
        entity.setStartTime(request.getStartTime());
        entity.setEndTime(request.getEndTime());
    }
}

