package com.thoikhoabiet.service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class SemesterClassTeacherResponse {
  private Integer id;
  private Integer teacherId;
  private Integer classId;
  private Integer semesterId;
}
