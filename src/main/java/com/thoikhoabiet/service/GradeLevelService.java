package com.thoikhoabiet.service;
import java.util.List;
import com.thoikhoabiet.service.dto.request.GradeLevelRequest;

import com.thoikhoabiet.service.dto.response.GradeLevelResponse;
public interface GradeLevelService {
    GradeLevelResponse getByCode(String code);
    List<GradeLevelResponse> getAll();
    GradeLevelResponse getById(Byte id);
    void delete(Byte id);
    GradeLevelResponse update(Byte id, GradeLevelRequest request);
    GradeLevelResponse create(GradeLevelRequest request);
}




