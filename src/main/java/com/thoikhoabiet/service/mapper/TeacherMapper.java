package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.TeacherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
  Teacher toEntity(TeacherRequest request);
  TeacherResponse toResponse(Teacher teacher);
  void updateEntity(@MappingTarget Teacher teacher, TeacherRequest request);
}
