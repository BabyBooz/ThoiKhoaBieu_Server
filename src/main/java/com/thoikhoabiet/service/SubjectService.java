package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.request.SubjectRequest;
import com.thoikhoabiet.service.dto.response.SubjectResponse;

import java.util.List;

public interface SubjectService {
    SubjectResponse create(SubjectRequest request);
    SubjectResponse update(Integer id, SubjectRequest request);
    void delete(Integer id);
    SubjectResponse getById(Integer id);
    List<SubjectResponse> getAll();
    SubjectResponse getByCode(String code);
}

