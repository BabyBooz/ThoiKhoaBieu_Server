package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.PeriodTime;
import com.thoikhoabiet.domain.Schedule;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {
  Schedule toEntity(ScheduleRequest request,ClassEntity classEntity,Subject subject,Teacher teacher,Semester semester,PeriodTime periodTime);
  ScheduleResponse toResponse(Schedule entity);
  void updateEntity(Schedule entity, ScheduleRequest request, ClassEntity classEntity,
      Subject subject, Teacher teacher, Semester semester, PeriodTime periodTime);
}
