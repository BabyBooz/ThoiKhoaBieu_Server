package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.Semester;

import java.util.List;
import java.util.Optional;

@Repository
public interface SemesterRepository extends JpaRepository<Semester, Integer> {
    List<Semester> findByYearId(Integer yearId);
    Optional<Semester> findByYearIdAndSemesterNumber(Integer yearId, Byte semesterNumber);
    boolean existsByYearIdAndSemesterNumber(Integer yearId, Byte semesterNumber);
    Optional<Semester> findBySemesterCurrent(Byte semesterCurrent);
}

