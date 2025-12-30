package com.thoikhoabiet.service.dto.request;

import com.thoikhoabiet.domain.Gender;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherRequest {
    private Integer id;
    private String code;
    private String name;
    private String email;
    private String phone;
    private LocalDate dob;
    private Gender gender;
    private String address;
}

