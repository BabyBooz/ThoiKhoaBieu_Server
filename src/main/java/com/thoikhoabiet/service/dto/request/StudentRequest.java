package com.thoikhoabiet.service.dto.request;

import com.thoikhoabiet.domain.Gender;
import java.time.LocalDateTime;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {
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

