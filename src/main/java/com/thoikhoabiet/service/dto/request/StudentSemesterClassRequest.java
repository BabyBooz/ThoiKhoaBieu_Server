package com.thoikhoabiet.service.dto.request;
import java.time.LocalDateTime;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class StudentSemesterClassRequest {
    private Integer id;
    private Integer semesterClassTeacherId;
    private Integer studentId;
    private LocalDateTime createdAt;
}




