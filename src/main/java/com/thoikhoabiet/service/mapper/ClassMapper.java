package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.service.dto.request.ClassRequest;
import com.thoikhoabiet.service.dto.response.ClassResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClassMapper {
  ClassEntity toEntity(ClassRequest request);
  @Mapping(target = "gradeLevelId", source = "gradeLevel.id")
  @Mapping(target = "gradeLevelName", source = "gradeLevel.name")
  ClassResponse toResponse(ClassEntity classEntity);
}
