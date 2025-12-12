package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.*;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;
import org.springframework.stereotype.Component;

@Component
public class ScheduleMapper {

    public Schedule toEntity(ScheduleRequest request, ClassEntity classEntity, Subject subject,
                             Teacher teacher, Semester semester, PeriodTime periodTime) {
        return Schedule.builder()
                .classEntity(classEntity)
                .subject(subject)
                .teacher(teacher)
                .semester(semester)
                .dayOfWeek(request.getDayOfWeek())
                .periodTime(periodTime)
                .room(request.getRoom())
                .build();
    }

    public ScheduleResponse toResponse(Schedule entity) {
        return ScheduleResponse.builder()
                .id(entity.getId())
                .classId(entity.getClassEntity().getId())
                .className(entity.getClassEntity().getName())
                .subjectId(entity.getSubject().getId())
                .subjectName(entity.getSubject().getName())
                .subjectCode(entity.getSubject().getCode())
                .teacherId(entity.getTeacher().getId())
                .teacherName(entity.getTeacher().getName())
                .teacherCode(entity.getTeacher().getCode())
                .semesterId(entity.getSemester().getId())
                .semesterName(entity.getSemester().getName())
                .dayOfWeek(entity.getDayOfWeek())
                .periodTimeId(entity.getPeriodTime() != null ? entity.getPeriodTime().getId() : null)
                .room(entity.getRoom())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }



    public void updateEntity(Schedule entity, ScheduleRequest request, ClassEntity classEntity,
                             Subject subject, Teacher teacher, Semester semester, PeriodTime periodTime) {
        entity.setClassEntity(classEntity);
        entity.setSubject(subject);
        entity.setTeacher(teacher);
        entity.setSemester(semester);
        entity.setDayOfWeek(request.getDayOfWeek());
        entity.setPeriodTime(periodTime);
        entity.setRoom(request.getRoom());
    }
}

