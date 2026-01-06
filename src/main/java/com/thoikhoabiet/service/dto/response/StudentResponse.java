package com.thoikhoabiet.service.dto.response;

import com.thoikhoabiet.domain.Gender;
import com.thoikhoabiet.domain.StudentSemesterClass;
import java.util.List;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private Integer id;
    private String code;
    private String name;
    private LocalDate dob;
    private Gender gender;
    private String email;
    private String address;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

