package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.StudentClassResponse;
import com.thoikhoabiet.service.dto.request.StudentClassRequest;

import java.util.List;

public interface StudentClassService {
    StudentClassResponse create(StudentClassRequest request);
    void delete(Integer id);
    StudentClassResponse getById(Integer id);
    List<StudentClassResponse> getAll();
    List<StudentClassResponse> getByStudentId(Integer studentId);
    List<StudentClassResponse> getByClassId(Integer classId);
}

