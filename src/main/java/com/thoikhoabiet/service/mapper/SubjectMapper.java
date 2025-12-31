package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Subject;
import com.thoikhoabiet.service.dto.request.SubjectRequest;
import com.thoikhoabiet.service.dto.response.SubjectResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    Subject toEntity(SubjectRequest request);
    SubjectResponse toResponse(Subject subject);
    void updateEntity(Subject subject, SubjectRequest request);
}
