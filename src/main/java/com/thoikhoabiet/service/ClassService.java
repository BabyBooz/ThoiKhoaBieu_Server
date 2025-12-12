package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.ClassResponse;
import com.thoikhoabiet.service.dto.request.ClassRequest;

import java.util.List;

public interface ClassService {
    ClassResponse create(ClassRequest request);
    ClassResponse update(Integer id, ClassRequest request);
    void delete(Integer id);
    ClassResponse getById(Integer id);
    List<ClassResponse> getAll();
    List<ClassResponse> getByTeacherId(Integer teacherId);
    List<ClassResponse> getByGradeLevelId(Byte gradeLevelId);
}

