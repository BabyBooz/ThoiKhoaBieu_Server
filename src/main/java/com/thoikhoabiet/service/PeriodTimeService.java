package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.PeriodTimeResponse;
import com.thoikhoabiet.service.dto.request.PeriodTimeRequest;

import java.util.List;

public interface PeriodTimeService {
    PeriodTimeResponse create(PeriodTimeRequest request);
    PeriodTimeResponse update(Integer id, PeriodTimeRequest request);
    void delete(Integer id);
    PeriodTimeResponse getById(Integer id);
    List<PeriodTimeResponse> getAll();
    PeriodTimeResponse getByPeriodNumber(Byte periodNumber);
}

