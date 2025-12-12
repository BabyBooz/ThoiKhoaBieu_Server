package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.PeriodTime;

import java.util.Optional;

@Repository
public interface PeriodTimeRepository extends JpaRepository<PeriodTime, Integer> {
    Optional<PeriodTime> findByPeriodNumber(Byte periodNumber);
    boolean existsByPeriodNumber(Byte periodNumber);
}

