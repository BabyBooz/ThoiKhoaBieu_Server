package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.service.dto.request.ClassRequest;
import com.thoikhoabiet.service.dto.response.ClassResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClassMapper {
  ClassEntity toEntity(ClassRequest request);
  ClassResponse toResponse(ClassEntity classEntity);
}
