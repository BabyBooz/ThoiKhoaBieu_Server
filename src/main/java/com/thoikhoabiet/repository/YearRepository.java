package com.thoikhoabiet.repository;

import com.thoikhoabiet.domain.Year;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface YearRepository extends JpaRepository<Year, Integer> {
    Optional<Year> findByName(String name);
    boolean existsByName(String name);
}

