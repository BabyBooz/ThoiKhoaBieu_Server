package com.thoikhoabiet.service.dto.response;

import com.thoikhoabiet.domain.Gender;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherResponse {
    private Integer id;
    private String code;
    private String name;
    private String email;
    private String phone;
    private LocalDate dob;
    private Gender gender;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

