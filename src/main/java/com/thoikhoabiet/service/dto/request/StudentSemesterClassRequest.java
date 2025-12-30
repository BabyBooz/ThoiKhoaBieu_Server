package com.thoikhoabiet.service.dto.request;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class StudentSemesterClassRequest {
    private Integer id;
    private Integer semesterClassTeacherId;
    private Integer studentId;
}




