package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.domain.TeacherSubject;
import com.thoikhoabiet.service.dto.response.TeacherSubjectResponse;
import org.springframework.stereotype.Component;

@Component
public class TeacherSubjectMapper {

    public TeacherSubject toEntity(Teacher teacher, Subject subject) {
        return TeacherSubject.builder()
                .teacher(teacher)
                .subject(subject)
                .build();
    }

    public TeacherSubjectResponse toResponse(TeacherSubject entity) {
        return TeacherSubjectResponse.builder()
                .id(entity.getId())
                .teacherId(entity.getTeacher().getId())
                .teacherName(entity.getTeacher().getName())
                .teacherCode(entity.getTeacher().getCode())
                .subjectId(entity.getSubject().getId())
                .subjectName(entity.getSubject().getName())
                .subjectCode(entity.getSubject().getCode())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}

