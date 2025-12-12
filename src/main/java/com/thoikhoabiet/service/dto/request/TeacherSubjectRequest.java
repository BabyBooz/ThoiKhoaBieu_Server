package com.thoikhoabiet.service.dto.request;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherSubjectRequest {
    private Integer teacherId;
    private Integer subjectId;
}

