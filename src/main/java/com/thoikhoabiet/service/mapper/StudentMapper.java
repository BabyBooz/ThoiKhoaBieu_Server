package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.service.dto.request.StudentRequest;
import com.thoikhoabiet.service.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequest request) {
        return Student.builder()
                .code(request.getCode())
                .name(request.getName())
                .dob(request.getDob())
                .gender(request.getGender())
                .email(request.getEmail())
                .address(request.getAddress())
                .phone(request.getPhone())
                .build();
    }

    public StudentResponse toResponse(Student entity) {
        return StudentResponse.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .name(entity.getName())
                .dob(entity.getDob())
                .gender(entity.getGender())
                .email(entity.getEmail())
                .address(entity.getAddress())
                .phone(entity.getPhone())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(Student entity, StudentRequest request, ClassEntity classEntity) {
        entity.setCode(request.getCode());
        entity.setName(request.getName());
        entity.setDob(request.getDob());
        entity.setGender(request.getGender());
        entity.setEmail(request.getEmail());
        entity.setAddress(request.getAddress());
        entity.setPhone(request.getPhone());
    }
}

