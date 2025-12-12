package com.thoikhoabiet.repository;

import com.thoikhoabiet.domain.SemesterClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SemesterClassRepository extends JpaRepository<SemesterClass, Integer> {

    List<SemesterClass> findBySemesterId(Integer semesterId);

    List<SemesterClass> findByClassEntityId(Integer classId);

    @Query("SELECT sc FROM SemesterClass sc WHERE sc.semester.id = :semesterId AND sc.classEntity.id = :classId")
    Optional<SemesterClass> findBySemesterIdAndClassId(@Param("semesterId") Integer semesterId, @Param("classId") Integer classId);

    boolean existsBySemesterIdAndClassEntityId(Integer semesterId, Integer classId);
}

