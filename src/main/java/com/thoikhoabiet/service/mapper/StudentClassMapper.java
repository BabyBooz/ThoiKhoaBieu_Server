package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.service.dto.response.StudentClassResponse;
import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.domain.StudentClass;
import org.springframework.stereotype.Component;

@Component
public class StudentClassMapper {

    public StudentClass toEntity(Student student, ClassEntity classEntity) {
        return StudentClass.builder()
                .student(student)
                .classEntity(classEntity)
                .build();
    }

    public StudentClassResponse toResponse(StudentClass entity) {
        return StudentClassResponse.builder()
                .id(entity.getId())
                .studentId(entity.getStudent().getId())
                .studentCode(entity.getStudent().getCode())
                .studentName(entity.getStudent().getName())
                .classId(entity.getClassEntity().getId())
                .className(entity.getClassEntity().getName())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

