package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.dto.request.SemesterRequest;
import com.thoikhoabiet.service.dto.response.SemesterResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SemesterMapper {
  @Mapping(target = "name", source = "semesterRequest.name")
  @Mapping(target = "startDate", source = "semesterRequest.startDate")
  @Mapping(target = "endDate", source = "semesterRequest.endDate")
  @Mapping(target = "year", source = "year")
  Semester toEntity(SemesterRequest semesterRequest, Year year);

  @Mapping(target = "yearId", source = "year.id")
  @Mapping(target = "yearName", source = "year.name")
  SemesterResponse toResponse(Semester semester);

  @Mapping(target = "name", source = "semesterRequest.name")
  @Mapping(target = "startDate", source = "semesterRequest.startDate")
  @Mapping(target = "endDate", source = "semesterRequest.endDate")
  @Mapping(target = "year", source = "year")
  void updateEntity(@MappingTarget Semester semester, SemesterRequest semesterRequest, Year year);
}
