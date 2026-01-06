package com.thoikhoabiet.service.dto.request;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ScheduleRequest {
    private Integer id;
    private Integer room;
    private Integer periodTimeId;
    private Byte dayOfWeek;
    private Integer semesterId;
    private Integer teacherId;
    private Integer subjectId;
    private Integer semesterClassTeacherId;
}



