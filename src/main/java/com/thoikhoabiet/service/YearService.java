package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.request.YearRequest;
import com.thoikhoabiet.service.dto.response.YearResponse;

import java.util.List;

public interface YearService {
    YearResponse create(YearRequest request);
    YearResponse update(Integer id, YearRequest request);
    void delete(Integer id);
    YearResponse getById(Integer id);
    List<YearResponse> getAll();
    YearResponse getByName(String name);
}

