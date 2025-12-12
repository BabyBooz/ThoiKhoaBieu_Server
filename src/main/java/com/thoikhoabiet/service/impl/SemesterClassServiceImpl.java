package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.SemesterClass;
import com.thoikhoabiet.repository.ClassRepository;
import com.thoikhoabiet.repository.SemesterClassRepository;
import com.thoikhoabiet.repository.SemesterRepository;
import com.thoikhoabiet.service.SemesterClassService;
import com.thoikhoabiet.service.dto.request.SemesterClassRequest;
import com.thoikhoabiet.service.dto.response.SemesterClassResponse;
import com.thoikhoabiet.service.mapper.SemesterClassMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SemesterClassServiceImpl implements SemesterClassService {

    private final SemesterClassRepository semesterClassRepository;
    private final SemesterRepository semesterRepository;
    private final ClassRepository classRepository;
    private final SemesterClassMapper semesterClassMapper;

    @Override
    public SemesterClassResponse create(SemesterClassRequest request) {
        // Check if already exists
        if (semesterClassRepository.existsBySemesterIdAndClassEntityId(request.getSemesterId(), request.getClassId())) {
            throw new RuntimeException("Lớp học đã được gán cho học kỳ này");
        }

        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học kỳ với ID: " + request.getSemesterId()));

        ClassEntity classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp học với ID: " + request.getClassId()));

        SemesterClass semesterClass = semesterClassMapper.toEntity(request, semester, classEntity);
        SemesterClass saved = semesterClassRepository.save(semesterClass);

        return semesterClassMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterClassResponse> findAll() {
        return semesterClassRepository.findAll().stream()
                .map(semesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SemesterClassResponse findById(Integer id) {
        SemesterClass semesterClass = semesterClassRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy với ID: " + id));
        return semesterClassMapper.toResponse(semesterClass);
    }

    @Override
    public void delete(Integer id) {
        if (!semesterClassRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy với ID: " + id);
        }
        semesterClassRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterClassResponse> findBySemesterId(Integer semesterId) {
        return semesterClassRepository.findBySemesterId(semesterId).stream()
                .map(semesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterClassResponse> findByClassId(Integer classId) {
        return semesterClassRepository.findByClassEntityId(classId).stream()
                .map(semesterClassMapper::toResponse)
                .collect(Collectors.toList());
    }
}

