package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.dto.request.YearRequest;
import com.thoikhoabiet.service.dto.response.YearResponse;
import org.springframework.stereotype.Component;

@Component
public class YearMapper {

    public Year toEntity(YearRequest request) {
        return Year.builder()
                .name(request.getName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();
    }

    public YearResponse toResponse(Year entity) {
        return YearResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(Year entity, YearRequest request) {
        entity.setName(request.getName());
        entity.setStartDate(request.getStartDate());
        entity.setEndDate(request.getEndDate());
    }
}

