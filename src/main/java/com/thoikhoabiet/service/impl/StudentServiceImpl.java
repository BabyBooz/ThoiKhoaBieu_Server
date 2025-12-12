package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.repository.ClassRepository;
import com.thoikhoabiet.repository.StudentRepository;
import com.thoikhoabiet.service.dto.response.StudentResponse;
import com.thoikhoabiet.service.mapper.StudentMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.service.StudentService;
import com.thoikhoabiet.service.dto.request.StudentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ClassRepository classRepository;
    private final StudentMapper studentMapper;

    @Override
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.STUDENT_CODE_EXISTS);
        }
        if (request.getEmail() != null && studentRepository.existsByEmail(request.getEmail())) {
            throw new AppException(EnumCode.STUDENT_EMAIL_EXISTS);
        }

        ClassEntity classEntity = null;

        Student student = studentMapper.toEntity(request);
        student = studentRepository.save(student);
        return studentMapper.toResponse(student);
    }

    @Override
    public StudentResponse update(Integer id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_NOT_FOUND));

        if (!student.getCode().equals(request.getCode()) && studentRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.STUDENT_CODE_EXISTS);
        }
        if (request.getEmail() != null && !request.getEmail().equals(student.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new AppException(EnumCode.STUDENT_EMAIL_EXISTS);
        }

        ClassEntity classEntity = null;

        studentMapper.updateEntity(student, request, classEntity);
        student = studentRepository.save(student);
        return studentMapper.toResponse(student);
    }

    @Override
    public void delete(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new AppException(EnumCode.STUDENT_NOT_FOUND);
        }
        studentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Integer id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_NOT_FOUND));
        return studentMapper.toResponse(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getByCode(String code) {
        Student student = studentRepository.findByCode(code)
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_NOT_FOUND));
        return studentMapper.toResponse(student);
    }
}

