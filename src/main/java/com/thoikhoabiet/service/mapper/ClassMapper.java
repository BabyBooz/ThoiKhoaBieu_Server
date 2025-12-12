package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.GradeLevel;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.dto.request.ClassRequest;
import com.thoikhoabiet.service.dto.response.ClassResponse;
import org.springframework.stereotype.Component;

@Component
public class ClassMapper {

    public ClassEntity toEntity(ClassRequest request, Teacher teacher, GradeLevel gradeLevel) {
        return ClassEntity.builder()
                .name(request.getName())
                .code(request.getCode())
                .gradeLevel(gradeLevel)
                .teacher(teacher)
                .build();
    }

    public ClassResponse toResponse(ClassEntity entity) {
        return ClassResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .gradeLevelId(entity.getGradeLevel() != null ? entity.getGradeLevel().getId() : null)
                .gradeLevelName(entity.getGradeLevel() != null ? entity.getGradeLevel().getName() : null)
                .teacherId(entity.getTeacher() != null ? entity.getTeacher().getId() : null)
                .teacherName(entity.getTeacher() != null ? entity.getTeacher().getName() : null)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(ClassEntity entity, ClassRequest request, Teacher teacher, GradeLevel gradeLevel) {
        entity.setName(request.getName());
        entity.setCode(request.getCode());
        entity.setGradeLevel(gradeLevel);
        entity.setTeacher(teacher);
    }
}

