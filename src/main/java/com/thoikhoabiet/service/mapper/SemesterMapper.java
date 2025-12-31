package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.dto.request.SemesterRequest;
import com.thoikhoabiet.service.dto.response.SemesterResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SemesterMapper {
  Semester toEntity(SemesterRequest request, Year year);
  SemesterResponse toResponse(Semester semester);
  void updateEntity(Semester request, SemesterRequest semesterRequest, Year year);
}
