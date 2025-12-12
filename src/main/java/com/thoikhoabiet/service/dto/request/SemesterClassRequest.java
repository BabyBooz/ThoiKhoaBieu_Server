package com.thoikhoabiet.service.dto.request;
import lombok.NoArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class SemesterClassRequest {
    private Integer classId;
    private Integer semesterId;
}





