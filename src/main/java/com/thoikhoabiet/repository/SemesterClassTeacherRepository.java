package com.thoikhoabiet.repository;

import com.thoikhoabiet.domain.SemesterClassTeacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SemesterClassTeacherRepository extends JpaRepository<SemesterClassTeacher, Integer> {

}

