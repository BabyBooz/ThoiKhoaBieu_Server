package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.GradeLevel;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.repository.ClassRepository;
import com.thoikhoabiet.repository.GradeLevelRepository;
import com.thoikhoabiet.repository.TeacherRepository;
import com.thoikhoabiet.service.ClassService;
import com.thoikhoabiet.service.dto.request.ClassRequest;
import com.thoikhoabiet.service.dto.response.ClassResponse;
import com.thoikhoabiet.service.mapper.ClassMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.ClassEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ClassServiceImpl implements ClassService {

    private final ClassRepository classRepository;
    private final TeacherRepository teacherRepository;
    private final GradeLevelRepository gradeLevelRepository;
    private final ClassMapper classMapper;

    @Override
    public ClassResponse create(ClassRequest request) {
        GradeLevel gradeLevel = gradeLevelRepository.findById(request.getGradeLevelId())
                .orElseThrow(() -> new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND));

        Teacher teacher = null;
        if (request.getTeacherId() != null) {
            teacher = teacherRepository.findById(request.getTeacherId())
                    .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));
        }

        if (classRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.CLASS_EXISTS);
        }

        ClassEntity classEntity = classMapper.toEntity(request, teacher, gradeLevel);
        classEntity = classRepository.save(classEntity);
        return classMapper.toResponse(classEntity);
    }

    @Override
    public ClassResponse update(Integer id, ClassRequest request) {
        ClassEntity classEntity = classRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));

        GradeLevel gradeLevel = gradeLevelRepository.findById(request.getGradeLevelId())
                .orElseThrow(() -> new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND));

        Teacher teacher = null;
        if (request.getTeacherId() != null) {
            teacher = teacherRepository.findById(request.getTeacherId())
                    .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));
        }

        if (!classEntity.getCode().equals(request.getCode())) {
            if (classRepository.existsByCode(request.getCode())) {
                throw new AppException(EnumCode.CLASS_EXISTS);
            }
        }

        classMapper.updateEntity(classEntity, request, teacher, gradeLevel);
        classEntity = classRepository.save(classEntity);
        return classMapper.toResponse(classEntity);
    }

    @Override
    public void delete(Integer id) {
        if (!classRepository.existsById(id)) {
            throw new AppException(EnumCode.CLASS_NOT_FOUND);
        }
        classRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public ClassResponse getById(Integer id) {
        ClassEntity classEntity = classRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));
        return classMapper.toResponse(classEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassResponse> getAll() {
        return classRepository.findAll().stream()
                .map(classMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassResponse> getByTeacherId(Integer teacherId) {
        return classRepository.findByTeacherId(teacherId).stream()
                .map(classMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassResponse> getByGradeLevelId(Byte gradeLevelId) {
        return classRepository.findByGradeLevelId(gradeLevelId).stream()
                .map(classMapper::toResponse)
                .collect(Collectors.toList());
    }
}

