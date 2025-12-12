package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.repository.TeacherRepository;
import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.TeacherResponse;
import com.thoikhoabiet.service.mapper.TeacherMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    @Override
    public TeacherResponse create(TeacherRequest request) {
        if (teacherRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.TEACHER_CODE_EXISTS);
        }
        if (request.getEmail() != null && teacherRepository.existsByEmail(request.getEmail())) {
            throw new AppException(EnumCode.TEACHER_EMAIL_EXISTS);
        }
        Teacher teacher = teacherMapper.toEntity(request);
        teacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(teacher);
    }

    @Override
    public TeacherResponse update(Integer id, TeacherRequest request) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));

        if (!teacher.getCode().equals(request.getCode()) && teacherRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.TEACHER_CODE_EXISTS);
        }
        if (request.getEmail() != null && !request.getEmail().equals(teacher.getEmail())
                && teacherRepository.existsByEmail(request.getEmail())) {
            throw new AppException(EnumCode.TEACHER_EMAIL_EXISTS);
        }

        teacherMapper.updateEntity(teacher, request);
        teacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(teacher);
    }

    @Override
    public void delete(Integer id) {
        if (!teacherRepository.existsById(id)) {
            throw new AppException(EnumCode.TEACHER_NOT_FOUND);
        }
        teacherRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherResponse getById(Integer id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));
        return teacherMapper.toResponse(teacher);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherResponse> getAll() {
        return teacherRepository.findAll().stream()
                .map(teacherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherResponse getByCode(String code) {
        Teacher teacher = teacherRepository.findByCode(code)
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));
        return teacherMapper.toResponse(teacher);
    }
}

