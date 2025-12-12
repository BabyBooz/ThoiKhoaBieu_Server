package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.request.SemesterRequest;
import com.thoikhoabiet.service.dto.response.SemesterResponse;

import java.util.List;

public interface SemesterService {
    SemesterResponse create(SemesterRequest request);
    SemesterResponse update(Integer id, SemesterRequest request);
    void delete(Integer id);
    SemesterResponse getById(Integer id);
    List<SemesterResponse> getAll();
    List<SemesterResponse> getByYearId(Integer yearId);
    SemesterResponse getCurrentSemester();
}

