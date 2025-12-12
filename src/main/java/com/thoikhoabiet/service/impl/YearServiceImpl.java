package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.YearService;
import com.thoikhoabiet.service.mapper.YearMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.repository.YearRepository;
import com.thoikhoabiet.service.dto.request.YearRequest;
import com.thoikhoabiet.service.dto.response.YearResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class YearServiceImpl implements YearService {

    private final YearRepository yearRepository;
    private final YearMapper yearMapper;

    @Override
    public YearResponse create(YearRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate()) || request.getEndDate().isEqual(request.getStartDate())) {
            throw new AppException(EnumCode.YEAR_INVALID_DATES);
        }
        if (yearRepository.existsByName(request.getName())) {
            throw new AppException(EnumCode.YEAR_NAME_EXISTS);
        }
        Year year = yearMapper.toEntity(request);
        year = yearRepository.save(year);
        return yearMapper.toResponse(year);
    }

    @Override
    public YearResponse update(Integer id, YearRequest request) {
        Year year = yearRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.YEAR_NOT_FOUND));

        if (request.getEndDate().isBefore(request.getStartDate()) || request.getEndDate().isEqual(request.getStartDate())) {
            throw new AppException(EnumCode.YEAR_INVALID_DATES);
        }
        if (!year.getName().equals(request.getName()) && yearRepository.existsByName(request.getName())) {
            throw new AppException(EnumCode.YEAR_NAME_EXISTS);
        }

        yearMapper.updateEntity(year, request);
        year = yearRepository.save(year);
        return yearMapper.toResponse(year);
    }

    @Override
    public void delete(Integer id) {
        if (!yearRepository.existsById(id)) {
            throw new AppException(EnumCode.YEAR_NOT_FOUND);
        }
        yearRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public YearResponse getById(Integer id) {
        Year year = yearRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.YEAR_NOT_FOUND));
        return yearMapper.toResponse(year);
    }

    @Override
    @Transactional(readOnly = true)
    public List<YearResponse> getAll() {
        return yearRepository.findAll().stream()
                .map(yearMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public YearResponse getByName(String name) {
        Year year = yearRepository.findByName(name)
                .orElseThrow(() -> new AppException(EnumCode.YEAR_NOT_FOUND));
        return yearMapper.toResponse(year);
    }
}

