package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.StudentResponse;
import com.thoikhoabiet.service.dto.request.StudentRequest;

import java.util.List;

public interface StudentService {
    StudentResponse create(StudentRequest request);
    StudentResponse update(Integer id, StudentRequest request);
    void delete(Integer id);
    StudentResponse getById(Integer id);
    List<StudentResponse> getAll();
    StudentResponse getByCode(String code);
}

