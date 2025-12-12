package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.Student;
import com.thoikhoabiet.domain.StudentSemesterClass;
import com.thoikhoabiet.repository.ClassRepository;
import com.thoikhoabiet.repository.SemesterRepository;
import com.thoikhoabiet.repository.StudentRepository;
import com.thoikhoabiet.repository.StudentSemesterClassRepository;
import com.thoikhoabiet.service.StudentSemesterClassService;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;
import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import com.thoikhoabiet.service.mapper.StudentSemesterClassMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentSemesterClassServiceImpl implements StudentSemesterClassService {

    private final StudentSemesterClassRepository studentSemesterClassRepository;
    private final StudentRepository studentRepository;
    private final ClassRepository classRepository;
    private final SemesterRepository semesterRepository;
    private final StudentSemesterClassMapper studentSemesterClassMapper;

    @Override
    public StudentSemesterClassResponse create(StudentSemesterClassRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_NOT_FOUND));

        ClassEntity classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));

        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));

        if (studentSemesterClassRepository.existsByStudentIdAndSemesterId(request.getStudentId(), request.getSemesterId())) {
            throw new AppException(EnumCode.STUDENT_SEMESTER_CLASS_EXISTS);
        }

        StudentSemesterClass studentSemesterClass = studentSemesterClassMapper.toEntity(student, classEntity, semester);
        studentSemesterClass = studentSemesterClassRepository.save(studentSemesterClass);
        return studentSemesterClassMapper.toResponse(studentSemesterClass);
    }

    @Override
    public void delete(Integer id) {
        if (!studentSemesterClassRepository.existsById(id)) {
            throw new AppException(EnumCode.STUDENT_SEMESTER_CLASS_NOT_FOUND);
        }
        studentSemesterClassRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentSemesterClassResponse getById(Integer id) {
        StudentSemesterClass studentSemesterClass = studentSemesterClassRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.STUDENT_SEMESTER_CLASS_NOT_FOUND));
        return studentSemesterClassMapper.toResponse(studentSemesterClass);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSemesterClassResponse> getAll() {
        return studentSemesterClassRepository.findAll().stream()
                .map(studentSemesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSemesterClassResponse> getByStudentId(Integer studentId) {
        return studentSemesterClassRepository.findByStudentId(studentId).stream()
                .map(studentSemesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSemesterClassResponse> getByClassId(Integer classId) {
        return studentSemesterClassRepository.findByClassEntityId(classId).stream()
                .map(studentSemesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSemesterClassResponse> getBySemesterId(Integer semesterId) {
        return studentSemesterClassRepository.findBySemesterId(semesterId).stream()
                .map(studentSemesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSemesterClassResponse> getByClassIdAndSemesterId(Integer classId, Integer semesterId) {
        return studentSemesterClassRepository.findByClassEntityIdAndSemesterId(classId, semesterId).stream()
                .map(studentSemesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }
}

