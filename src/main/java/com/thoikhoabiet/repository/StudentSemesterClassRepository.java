package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.StudentSemesterClass;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentSemesterClassRepository extends JpaRepository<StudentSemesterClass, Integer> {
    List<StudentSemesterClass> findByStudentId(Integer studentId);
    List<StudentSemesterClass> findByClassEntityId(Integer classId);
    List<StudentSemesterClass> findBySemesterId(Integer semesterId);
    List<StudentSemesterClass> findByClassEntityIdAndSemesterId(Integer classId, Integer semesterId);
    Optional<StudentSemesterClass> findByStudentIdAndSemesterId(Integer studentId, Integer semesterId);
    boolean existsByStudentIdAndSemesterClassTeacherId(Integer studentId, Integer semesterClassTeacherId);
    void deleteByStudentIdAndSemesterId(Integer studentId, Integer semesterId);
}

