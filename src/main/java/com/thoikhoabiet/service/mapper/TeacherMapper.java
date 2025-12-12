package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.TeacherResponse;
import com.thoikhoabiet.domain.Teacher;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {

    public Teacher toEntity(TeacherRequest request) {
        return Teacher.builder()
                .code(request.getCode())
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dob(request.getDob())
                .gender(request.getGender())
                .address(request.getAddress())
                .build();
    }

    public TeacherResponse toResponse(Teacher entity) {
        return TeacherResponse.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .name(entity.getName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .dob(entity.getDob())
                .gender(entity.getGender())
                .address(entity.getAddress())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(Teacher entity, TeacherRequest request) {
        entity.setCode(request.getCode());
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setDob(request.getDob());
        entity.setGender(request.getGender());
        entity.setAddress(request.getAddress());
    }
}

