package com.thoikhoabiet.service.mapper;

import com.thoikhoabiet.domain.PeriodTime;
import com.thoikhoabiet.service.dto.request.PeriodTimeRequest;
import com.thoikhoabiet.service.dto.response.PeriodTimeResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PeriodTimeMapper {
  PeriodTime toEntity(PeriodTimeRequest request);
  PeriodTimeResponse toResponse(PeriodTime periodTime);
  void updateEntity(PeriodTime periodTime, PeriodTimeRequest request);
}
