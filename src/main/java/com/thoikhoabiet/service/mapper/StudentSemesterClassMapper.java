package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.domain.StudentSemesterClass;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;
import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import org.springframework.stereotype.Component;

@Component
public class StudentSemesterClassMapper {

    public StudentSemesterClass toEntity(Student student, ClassEntity classEntity, Semester semester) {
        return StudentSemesterClass.builder()
                .student(student)
                .classEntity(classEntity)
                .semester(semester)
                .build();
    }

    public StudentSemesterClassResponse toResponse(StudentSemesterClass entity) {
        return StudentSemesterClassResponse.builder()
                .id(entity.getId())
                .studentId(entity.getStudent().getId())
                .studentCode(entity.getStudent().getCode())
                .studentName(entity.getStudent().getName())
                .classId(entity.getClassEntity().getId())
                .className(entity.getClassEntity().getName())
                .semesterId(entity.getSemester().getId())
                .semesterName(entity.getSemester().getName())
                .build();
    }
}

