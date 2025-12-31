package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.service.dto.request.StudentRequest;
import com.thoikhoabiet.service.dto.response.StudentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {
  Student toEntity(StudentRequest request);
  StudentResponse toResponse(Student student);
}
