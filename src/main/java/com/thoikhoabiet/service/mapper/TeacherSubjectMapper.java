package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.TeacherSubject;
import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.request.TeacherSubjectRequest;
import com.thoikhoabiet.service.dto.response.TeacherSubjectResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherSubjectMapper {
  TeacherSubject toEntity(TeacherSubjectRequest request);
  TeacherSubjectResponse toResponse(TeacherSubject teacherSubject);
}
