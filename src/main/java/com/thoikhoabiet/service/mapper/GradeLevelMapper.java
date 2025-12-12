package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.GradeLevel;
import com.thoikhoabiet.service.dto.request.GradeLevelRequest;
import com.thoikhoabiet.service.dto.response.GradeLevelResponse;
import org.springframework.stereotype.Component;

@Component
public class GradeLevelMapper {

    public GradeLevel toEntity(GradeLevelRequest request) {
        return GradeLevel.builder()
                .name(request.getName())
                .code(request.getCode())
                .ord(request.getOrd())
                .build();
    }

    public GradeLevelResponse toResponse(GradeLevel entity) {
        return GradeLevelResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .ord(entity.getOrd())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(GradeLevel entity, GradeLevelRequest request) {
        entity.setName(request.getName());
        entity.setCode(request.getCode());
        entity.setOrd(request.getOrd());
    }
}

