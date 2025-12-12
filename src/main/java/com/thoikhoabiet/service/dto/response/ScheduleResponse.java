package com.thoikhoabiet.service.dto.response;

import java.time.LocalDateTime;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ScheduleResponse {
    private Integer id;
    private Integer classId;
    private String className;
    private Integer subjectId;
    private String subjectName;
    private String subjectCode;
    private Integer teacherId;
    private String teacherName;
    private String teacherCode;
    private Integer semesterId;
    private String semesterName;
    private Byte dayOfWeek;
    private Integer periodTimeId;
    private Integer room;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

