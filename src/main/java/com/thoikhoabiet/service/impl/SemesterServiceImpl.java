package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.repository.SemesterRepository;
import com.thoikhoabiet.service.dto.response.SemesterResponse;
import com.thoikhoabiet.service.mapper.SemesterMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.repository.YearRepository;
import com.thoikhoabiet.service.SemesterService;
import com.thoikhoabiet.service.dto.request.SemesterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SemesterServiceImpl implements SemesterService {

    private final SemesterRepository semesterRepository;
    private final YearRepository yearRepository;
    private final SemesterMapper semesterMapper;

    @Override
    public SemesterResponse create(SemesterRequest request) {
        validateRequest(request);

        Year year = yearRepository.findById(request.getYearId())
                .orElseThrow(() -> new AppException(EnumCode.YEAR_NOT_FOUND));

        if (semesterRepository.existsByYearIdAndSemesterNumber(request.getYearId(), request.getSemesterNumber())) {
            throw new AppException(EnumCode.SEMESTER_EXISTS);
        }

        Semester semester = semesterMapper.toEntity(request, year);
        semester = semesterRepository.save(semester);
        return semesterMapper.toResponse(semester);
    }

    @Override
    public SemesterResponse update(Integer id, SemesterRequest request) {
        Semester semester = semesterRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));

        validateRequest(request);

        Year year = yearRepository.findById(request.getYearId())
                .orElseThrow(() -> new AppException(EnumCode.YEAR_NOT_FOUND));

        if (!semester.getYear().getId().equals(request.getYearId()) ||
            !semester.getSemesterNumber().equals(request.getSemesterNumber())) {
            if (semesterRepository.existsByYearIdAndSemesterNumber(request.getYearId(), request.getSemesterNumber())) {
                throw new AppException(EnumCode.SEMESTER_EXISTS);
            }
        }

        semesterMapper.updateEntity(semester, request, year);
        semester = semesterRepository.save(semester);
        return semesterMapper.toResponse(semester);
    }

    @Override
    public void delete(Integer id) {
        if (!semesterRepository.existsById(id)) {
            throw new AppException(EnumCode.SEMESTER_NOT_FOUND);
        }
        semesterRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public SemesterResponse getById(Integer id) {
        Semester semester = semesterRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));
        return semesterMapper.toResponse(semester);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterResponse> getAll() {
        return semesterRepository.findAll().stream()
                .map(semesterMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterResponse> getByYearId(Integer yearId) {
        return semesterRepository.findByYearId(yearId).stream()
                .map(semesterMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SemesterResponse getCurrentSemester() {
        Semester semester = semesterRepository.findBySemesterCurrent((byte) 1)
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));
        return semesterMapper.toResponse(semester);
    }

    private void validateRequest(SemesterRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate()) || request.getEndDate().isEqual(request.getStartDate())) {
            throw new AppException(EnumCode.SEMESTER_INVALID_DATES);
        }
        if (request.getSemesterNumber() < 1 || request.getSemesterNumber() > 3) {
            throw new AppException(EnumCode.SEMESTER_INVALID_NUMBER);
        }
    }
}

