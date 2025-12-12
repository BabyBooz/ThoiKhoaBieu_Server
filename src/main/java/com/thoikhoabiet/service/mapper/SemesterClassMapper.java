package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.ClassEntity;
import com.thoikhoabiet.domain.Semester;
import com.thoikhoabiet.domain.SemesterClass;
import com.thoikhoabiet.service.dto.request.SemesterClassRequest;
import com.thoikhoabiet.service.dto.response.SemesterClassResponse;
import org.springframework.stereotype.Component;

@Component
public class SemesterClassMapper {

    public SemesterClassResponse toResponse(SemesterClass semesterClass) {
        if (semesterClass == null) {
            return null;
        }

        return SemesterClassResponse.builder()
                .id(semesterClass.getId())
                .semesterId(semesterClass.getSemester().getId())
                .semesterName(semesterClass.getSemester().getName())
                .classId(semesterClass.getClassEntity().getId())
                .className(semesterClass.getClassEntity().getName())
                .createdAt(semesterClass.getCreatedAt())
                .build();
    }

    public SemesterClass toEntity(SemesterClassRequest request, Semester semester, ClassEntity classEntity) {
        if (request == null) {
            return null;
        }

        return SemesterClass.builder()
                .semester(semester)
                .classEntity(classEntity)
                .build();
    }
}

