package com.thoikhoabiet.service.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentSemesterClassResponse {
    private Integer id;
    private Integer studentId;
    private String studentCode;
    private String studentName;
    private Integer classId;
    private String className;
    private Integer semesterId;
    private String semesterName;
}

