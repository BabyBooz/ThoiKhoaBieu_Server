package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.TeacherResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
  Teacher toEntity(TeacherRequest request);
  TeacherResponse toResponse(Teacher teacher);
  void updateEntity(Teacher teacher, TeacherRequest request);
}
