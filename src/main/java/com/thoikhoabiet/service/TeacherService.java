package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.request.TeacherRequest;
import com.thoikhoabiet.service.dto.response.TeacherResponse;

import java.util.List;

public interface TeacherService {
    TeacherResponse create(TeacherRequest request);
    TeacherResponse update(Integer id, TeacherRequest request);
    void delete(Integer id);
    TeacherResponse getById(Integer id);
    List<TeacherResponse> getAll();
    TeacherResponse getByCode(String code);
}

