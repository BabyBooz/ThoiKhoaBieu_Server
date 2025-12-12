package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.repository.PeriodTimeRepository;
import com.thoikhoabiet.service.PeriodTimeService;
import com.thoikhoabiet.service.dto.request.PeriodTimeRequest;
import com.thoikhoabiet.service.dto.response.PeriodTimeResponse;
import com.thoikhoabiet.service.mapper.PeriodTimeMapper;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.domain.PeriodTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PeriodTimeServiceImpl implements PeriodTimeService {

    private final PeriodTimeRepository periodTimeRepository;
    private final PeriodTimeMapper periodTimeMapper;

    @Override
    public PeriodTimeResponse create(PeriodTimeRequest request) {
        validateRequest(request);

        if (periodTimeRepository.existsByPeriodNumber(request.getPeriodNumber())) {
            throw new AppException(EnumCode.PERIOD_TIME_EXISTS);
        }

        PeriodTime periodTime = periodTimeMapper.toEntity(request);
        periodTime = periodTimeRepository.save(periodTime);
        return periodTimeMapper.toResponse(periodTime);
    }

    @Override
    public PeriodTimeResponse update(Integer id, PeriodTimeRequest request) {
        PeriodTime periodTime = periodTimeRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.PERIOD_TIME_NOT_FOUND));

        validateRequest(request);

        if (!periodTime.getPeriodNumber().equals(request.getPeriodNumber())
                && periodTimeRepository.existsByPeriodNumber(request.getPeriodNumber())) {
            throw new AppException(EnumCode.PERIOD_TIME_EXISTS);
        }

        periodTimeMapper.updateEntity(periodTime, request);
        periodTime = periodTimeRepository.save(periodTime);
        return periodTimeMapper.toResponse(periodTime);
    }

    @Override
    public void delete(Integer id) {
        if (!periodTimeRepository.existsById(id)) {
            throw new AppException(EnumCode.PERIOD_TIME_NOT_FOUND);
        }
        periodTimeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PeriodTimeResponse getById(Integer id) {
        PeriodTime periodTime = periodTimeRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.PERIOD_TIME_NOT_FOUND));
        return periodTimeMapper.toResponse(periodTime);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PeriodTimeResponse> getAll() {
        return periodTimeRepository.findAll().stream()
                .map(periodTimeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PeriodTimeResponse getByPeriodNumber(Byte periodNumber) {
        PeriodTime periodTime = periodTimeRepository.findByPeriodNumber(periodNumber)
                .orElseThrow(() -> new AppException(EnumCode.PERIOD_TIME_NOT_FOUND));
        return periodTimeMapper.toResponse(periodTime);
    }

    private void validateRequest(PeriodTimeRequest request) {
        if (request.getEndTime().isBefore(request.getStartTime()) || request.getEndTime().equals(request.getStartTime())) {
            throw new AppException(EnumCode.PERIOD_TIME_INVALID);
        }
        if (request.getPeriodNumber() < 1 || request.getPeriodNumber() > 12) {
            throw new AppException(EnumCode.SCHEDULE_INVALID_PERIOD);
        }
    }
}

