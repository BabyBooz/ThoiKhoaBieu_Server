package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.repository.ClassRepository;
import com.thoikhoabiet.repository.StudentClassRepository;
import com.thoikhoabiet.repository.StudentRepository;
import com.thoikhoabiet.service.dto.response.StudentClassResponse;
import com.thoikhoabiet.service.mapper.StudentClassMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.domain.StudentClass;
import com.thoikhoabiet.service.StudentClassService;
import com.thoikhoabiet.service.dto.request.StudentClassRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentClassServiceImpl implements StudentClassService {

    private final StudentClassRepository studentClassRepository;
    private final StudentRepository studentRepository;
    private final ClassRepository classRepository;
    private final StudentClassMapper studentClassMapper;

    @Override
    public StudentClassResponse create(StudentClassRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_NOT_FOUND));

        ClassEntity classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));

        if (studentClassRepository.existsByStudentIdAndClassEntityId(request.getStudentId(), request.getClassId())) {
            throw new AppException(EnumCode.STUDENT_CLASS_EXISTS);
        }

        StudentClass studentClass = studentClassMapper.toEntity(student, classEntity);
        studentClass = studentClassRepository.save(studentClass);
        return studentClassMapper.toResponse(studentClass);
    }

    @Override
    public void delete(Integer id) {
        if (!studentClassRepository.existsById(id)) {
            throw new AppException(EnumCode.STUDENT_CLASS_NOT_FOUND);
        }
        studentClassRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentClassResponse getById(Integer id) {
        StudentClass studentClass = studentClassRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_CLASS_NOT_FOUND));
        return studentClassMapper.toResponse(studentClass);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentClassResponse> getAll() {
        return studentClassRepository.findAll().stream()
                .map(studentClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentClassResponse> getByStudentId(Integer studentId) {
        return studentClassRepository.findByStudentId(studentId).stream()
                .map(studentClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentClassResponse> getByClassId(Integer classId) {
        return studentClassRepository.findByClassEntityId(classId).stream()
                .map(studentClassMapper::toResponse)
                .collect(Collectors.toList());
    }
}

