package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.TeacherSubject;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherSubjectRepository extends JpaRepository<TeacherSubject, Integer> {
    List<TeacherSubject> findByTeacherId(Integer teacherId);
    List<TeacherSubject> findBySubjectId(Integer subjectId);
    Optional<TeacherSubject> findByTeacherIdAndSubjectId(Integer teacherId, Integer subjectId);
    boolean existsByTeacherIdAndSubjectId(Integer teacherId, Integer subjectId);
    void deleteByTeacherIdAndSubjectId(Integer teacherId, Integer subjectId);
}

