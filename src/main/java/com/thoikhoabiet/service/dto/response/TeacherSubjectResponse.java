package com.thoikhoabiet.service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherSubjectResponse {
    private Integer id;
    private Integer teacherId;
    private String teacherName;
    private String teacherCode;
    private Integer subjectId;
    private String subjectName;
    private String subjectCode;
    private LocalDateTime createdAt;
}

