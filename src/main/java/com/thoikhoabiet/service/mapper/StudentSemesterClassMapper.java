package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.StudentSemesterClass;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;
import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentSemesterClassMapper {
  StudentSemesterClass toEntity(StudentSemesterClassRequest response);
  StudentSemesterClassResponse toResponse(StudentSemesterClass studentSemesterClass);
}
