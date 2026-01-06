package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.PeriodTime;
import com.thoikhoabiet.domain.Schedule;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.SemesterClassTeacher;
import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {
  @Mapping(target ="roomId", source = "room.id")
  @Mapping(target ="subjectId", source = "subject.id")
  @Mapping(target ="subjectName", source = "subject.name")
  @Mapping(target ="subjectCode", source = "subject.code")
  @Mapping(target ="teacherId", source = "teacher.id")
  @Mapping(target ="teacherName", source = "teacher.name")
  @Mapping(target ="teacherCode", source = "teacher.code")
  @Mapping(target ="semesterId", source = "semester.id")
  @Mapping(target ="semesterName", source = "semester.name")
  @Mapping(target ="periodTimeId", source = "periodTime.id")
  ScheduleResponse toResponse(Schedule entity);


  @Mapping(target = "room", ignore = true)
  Schedule simpleToEntity(ScheduleRequest request);
}
