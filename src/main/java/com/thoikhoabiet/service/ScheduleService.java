package com.thoikhoabiet.service;

import com.thoikhoabiet.service.dto.response.ScheduleDetailResponse;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;

import java.util.List;

public interface ScheduleService {
    ScheduleResponse create(ScheduleRequest request);
    ScheduleResponse update(Integer id, ScheduleRequest request);
    void delete(Integer id);
    ScheduleResponse getById(Integer id);
    List<ScheduleResponse> getAll();
    List<ScheduleResponse> getByClassId(Integer classId);
    List<ScheduleResponse> getByTeacherId(Integer teacherId);
    List<ScheduleResponse> getBySemesterId(Integer semesterId);
    List<ScheduleResponse> getByClassIdAndSemesterId(Integer classId, Integer semesterId);
    List<ScheduleResponse> getByTeacherIdAndSemesterId(Integer teacherId, Integer semesterId);
    List<ScheduleDetailResponse> getScheduleDetails(String yearName, Integer semesterId, Integer classId);
}
