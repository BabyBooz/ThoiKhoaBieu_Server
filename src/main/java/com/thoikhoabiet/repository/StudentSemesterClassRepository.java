package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.StudentSemesterClass;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentSemesterClassRepository extends JpaRepository<StudentSemesterClass, Integer> {
    List<StudentSemesterClass> findByStudentId(Integer studentId);
    boolean existsByStudentIdAndSemesterClassTeacherId(Integer studentId, Integer semesterClassTeacherId);
}

