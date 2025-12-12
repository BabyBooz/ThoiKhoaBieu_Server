package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.dto.request.SemesterRequest;
import com.thoikhoabiet.service.dto.response.SemesterResponse;
import org.springframework.stereotype.Component;

@Component
public class SemesterMapper {

    public Semester toEntity(SemesterRequest request, Year year) {
        return Semester.builder()
                .year(year)
                .name(request.getName())
                .semesterNumber(request.getSemesterNumber())
                .semesterCurrent(request.getSemesterCurrent())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();
    }

    public SemesterResponse toResponse(Semester entity) {
        return SemesterResponse.builder()
                .id(entity.getId())
                .yearId(entity.getYear().getId())
                .yearName(entity.getYear().getName())
                .name(entity.getName())
                .semesterNumber(entity.getSemesterNumber())
                .semesterCurrent(entity.getSemesterCurrent())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(Semester entity, SemesterRequest request, Year year) {
        entity.setYear(year);
        entity.setName(request.getName());
        entity.setSemesterNumber(request.getSemesterNumber());
        entity.setSemesterCurrent(request.getSemesterCurrent());
        entity.setStartDate(request.getStartDate());
        entity.setEndDate(request.getEndDate());
    }
}

