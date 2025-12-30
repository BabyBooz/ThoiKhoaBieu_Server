package com.thoikhoabiet.service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class SemesterClassTeacherRequest {
    private Integer id;
    private Integer teacherId;
    private Integer classId;
    private Integer semesterId;
}
