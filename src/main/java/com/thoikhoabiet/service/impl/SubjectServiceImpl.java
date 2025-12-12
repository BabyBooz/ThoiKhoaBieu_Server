package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.repository.SubjectRepository;
import com.thoikhoabiet.service.mapper.SubjectMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.service.SubjectService;
import com.thoikhoabiet.service.dto.request.SubjectRequest;
import com.thoikhoabiet.service.dto.response.SubjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    @Override
    public SubjectResponse create(SubjectRequest request) {
        if (subjectRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.SUBJECT_CODE_EXISTS);
        }
        Subject subject = subjectMapper.toEntity(request);
        subject = subjectRepository.save(subject);
        return subjectMapper.toResponse(subject);
    }

    @Override
    public SubjectResponse update(Integer id, SubjectRequest request) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));

        if (!subject.getCode().equals(request.getCode()) && subjectRepository.existsByCode(request.getCode())) {
            throw new AppException(EnumCode.SUBJECT_CODE_EXISTS);
        }

        subjectMapper.updateEntity(subject, request);
        subject = subjectRepository.save(subject);
        return subjectMapper.toResponse(subject);
    }

    @Override
    public void delete(Integer id) {
        if (!subjectRepository.existsById(id)) {
            throw new AppException(EnumCode.SUBJECT_NOT_FOUND);
        }
        subjectRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getById(Integer id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));
        return subjectMapper.toResponse(subject);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponse> getAll() {
        return subjectRepository.findAll().stream()
                .map(subjectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getByCode(String code) {
        Subject subject = subjectRepository.findByCode(code)
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));
        return subjectMapper.toResponse(subject);
    }
}

