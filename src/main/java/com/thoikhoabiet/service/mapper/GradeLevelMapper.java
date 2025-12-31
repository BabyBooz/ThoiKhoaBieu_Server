package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.GradeLevel;
import com.thoikhoabiet.service.dto.request.GradeLevelRequest;
import com.thoikhoabiet.service.dto.response.GradeLevelResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GradeLevelMapper {
  GradeLevel toEntity(GradeLevelRequest request);
  GradeLevelResponse toResponse(GradeLevel gradeLevel);
}
