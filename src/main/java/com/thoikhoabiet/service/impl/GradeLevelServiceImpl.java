package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.GradeLevel;
import com.thoikhoabiet.repository.GradeLevelRepository;
import com.thoikhoabiet.service.GradeLevelService;
import com.thoikhoabiet.service.dto.request.GradeLevelRequest;
import com.thoikhoabiet.service.dto.response.GradeLevelResponse;
import com.thoikhoabiet.service.mapper.GradeLevelMapper;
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
public class GradeLevelServiceImpl implements GradeLevelService {

    private final GradeLevelRepository gradeLevelRepository;
    private final GradeLevelMapper gradeLevelMapper;

    @Override
    public GradeLevelResponse create(GradeLevelRequest request) {
        if (gradeLevelRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.GRADE_LEVEL_EXISTS);
        }

        GradeLevel gradeLevel = gradeLevelMapper.toEntity(request);
        gradeLevel = gradeLevelRepository.save(gradeLevel);
        return gradeLevelMapper.toResponse(gradeLevel);
    }

    @Override
    public GradeLevelResponse update(Byte id, GradeLevelRequest request) {
        GradeLevel gradeLevel = gradeLevelRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND));

        if (!gradeLevel.getCode().equals(request.getCode())) {
            if (gradeLevelRepository.existsByCode(request.getCode())) {
                throw new AppException(EnumCode.GRADE_LEVEL_EXISTS);
            }
        }
        gradeLevel.setCode(request.getCode());
        gradeLevel.setName(request.getName());

        gradeLevel = gradeLevelRepository.save(gradeLevel);
        return gradeLevelMapper.toResponse(gradeLevel);
    }

    @Override
    public void delete(Byte id) {
        if (!gradeLevelRepository.existsById(id)) {
            throw new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND);
        }
        gradeLevelRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public GradeLevelResponse getById(Byte id) {
        GradeLevel gradeLevel = gradeLevelRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND));
        return gradeLevelMapper.toResponse(gradeLevel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeLevelResponse> getAll() {
        return gradeLevelRepository.findAll().stream()
                .map(gradeLevelMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public GradeLevelResponse getByCode(String code) {
        GradeLevel gradeLevel = gradeLevelRepository.findByCode(code)
                .orElseThrow(() -> new AppException(EnumCode.GRADE_LEVEL_NOT_FOUND));
        return gradeLevelMapper.toResponse(gradeLevel);
    }
}

