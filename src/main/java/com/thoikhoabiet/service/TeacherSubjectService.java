package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.request.TeacherSubjectRequest;
import com.thoikhoabiet.service.dto.response.TeacherSubjectResponse;

import java.util.List;

public interface TeacherSubjectService {
    TeacherSubjectResponse create(TeacherSubjectRequest request);
    void delete(Integer id);
    TeacherSubjectResponse getById(Integer id);
    List<TeacherSubjectResponse> getAll();
    List<TeacherSubjectResponse> getByTeacherId(Integer teacherId);
    List<TeacherSubjectResponse> getBySubjectId(Integer subjectId);
}

