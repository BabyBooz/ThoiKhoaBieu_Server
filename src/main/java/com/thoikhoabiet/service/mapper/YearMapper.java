package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.Year;
import com.thoikhoabiet.service.dto.request.YearRequest;
import com.thoikhoabiet.service.dto.response.YearResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface YearMapper {
  YearResponse toResponse(Year year);
  Year toEntity(YearRequest request);
}
