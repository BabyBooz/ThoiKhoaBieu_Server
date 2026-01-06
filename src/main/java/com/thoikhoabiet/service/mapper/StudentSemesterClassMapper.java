package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.StudentSemesterClass;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;
import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentSemesterClassMapper {
  StudentSemesterClass toEntity(StudentSemesterClassRequest request);
  @Mapping(target = "studentId", source = "student.id")
  @Mapping(target = "semesterClassTeacherId", source = "semesterClassTeacher.id")
  StudentSemesterClassResponse toResponse(StudentSemesterClass studentSemesterClass);
}
