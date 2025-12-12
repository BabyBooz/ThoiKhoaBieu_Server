package com.thoikhoabiet.service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDetailResponse {
    private String className;
    private String subjectName;
    private String teacherName;
    private String semesterName;
    private Byte dayOfWeek;
    private  Byte periodNumber;
    private int room;
    private String yearName;
}
