package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.StudentClass;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentClassRepository extends JpaRepository<StudentClass, Integer> {
    List<StudentClass> findByStudentId(Integer studentId);
    List<StudentClass> findByClassEntityId(Integer classId);
    Optional<StudentClass> findByStudentIdAndClassEntityId(Integer studentId, Integer classId);
    boolean existsByStudentIdAndClassEntityId(Integer studentId, Integer classId);
    void deleteByStudentIdAndClassEntityId(Integer studentId, Integer classId);
}

