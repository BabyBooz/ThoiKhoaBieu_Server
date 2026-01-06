package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.repository.SubjectRepository;
import com.thoikhoabiet.repository.TeacherRepository;
import com.thoikhoabiet.repository.TeacherSubjectRepository;
import com.thoikhoabiet.service.dto.request.TeacherSubjectRequest;
import com.thoikhoabiet.service.dto.response.TeacherSubjectResponse;
import com.thoikhoabiet.service.mapper.TeacherSubjectMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.domain.Teacher;
import com.thoikhoabiet.domain.TeacherSubject;
import com.thoikhoabiet.service.TeacherSubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherSubjectServiceImpl implements TeacherSubjectService {

    private final TeacherSubjectRepository teacherSubjectRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherSubjectMapper teacherSubjectMapper;

    @Override
    public TeacherSubjectResponse create(TeacherSubjectRequest request) {
        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));

        if (teacherSubjectRepository.existsByTeacherIdAndSubjectId(request.getTeacherId(), request.getSubjectId())) {
            throw new AppException(EnumCode.TEACHER_SUBJECT_EXISTS);
        }

        TeacherSubject teacherSubject = teacherSubjectMapper.toEntity(request);
        teacherSubject.setTeacher(teacher);
        teacherSubject.setSubject(subject);
        teacherSubject = teacherSubjectRepository.save(teacherSubject);
        return teacherSubjectMapper.toResponse(teacherSubject);
    }

    @Override
    public void delete(Integer id) {
        if (!teacherSubjectRepository.existsById(id)) {
            throw new AppException(EnumCode.TEACHER_SUBJECT_NOT_FOUND);
        }
        teacherSubjectRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherSubjectResponse getById(Integer id) {
        TeacherSubject teacherSubject = teacherSubjectRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_SUBJECT_NOT_FOUND));
        return teacherSubjectMapper.toResponse(teacherSubject);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherSubjectResponse> getAll() {
        return teacherSubjectRepository.findAll().stream()
                .map(teacherSubjectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherSubjectResponse> getByTeacherId(Integer teacherId) {
        return teacherSubjectRepository.findByTeacherId(teacherId).stream()
                .map(teacherSubjectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherSubjectResponse> getBySubjectId(Integer subjectId) {
        return teacherSubjectRepository.findBySubjectId(subjectId).stream()
                .map(teacherSubjectMapper::toResponse)
                .collect(Collectors.toList());
    }
}

