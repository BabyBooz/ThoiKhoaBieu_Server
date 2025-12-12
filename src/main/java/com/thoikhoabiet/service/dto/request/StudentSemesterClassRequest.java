package com.thoikhoabiet.service.dto.request;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class StudentSemesterClassRequest {
private Integer semesterId;
    private Integer classId;
    private Integer studentId;
}




