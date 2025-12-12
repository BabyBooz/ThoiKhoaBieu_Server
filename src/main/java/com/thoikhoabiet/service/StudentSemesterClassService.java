package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.StudentSemesterClassResponse;
import com.thoikhoabiet.service.dto.request.StudentSemesterClassRequest;

import java.util.List;

public interface StudentSemesterClassService {
    StudentSemesterClassResponse create(StudentSemesterClassRequest request);
    void delete(Integer id);
    StudentSemesterClassResponse getById(Integer id);
    List<StudentSemesterClassResponse> getAll();
    List<StudentSemesterClassResponse> getByStudentId(Integer studentId);
    List<StudentSemesterClassResponse> getByClassId(Integer classId);
    List<StudentSemesterClassResponse> getBySemesterId(Integer semesterId);
    List<StudentSemesterClassResponse> getByClassIdAndSemesterId(Integer classId, Integer semesterId);
}

