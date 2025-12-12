package com.thoikhoabiet.service;
import java.util.List;

import com.thoikhoabiet.service.dto.response.SemesterClassResponse;
import com.thoikhoabiet.service.dto.request.SemesterClassRequest;

public interface SemesterClassService {

    List<SemesterClassResponse> findByClassId(Integer classId);

    List<SemesterClassResponse> findBySemesterId(Integer semesterId);

    void delete(Integer id);

    SemesterClassResponse findById(Integer id);

    List<SemesterClassResponse> findAll();

    SemesterClassResponse create(SemesterClassRequest request);
}



