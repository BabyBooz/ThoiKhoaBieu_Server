package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.Student;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByCode(String code);
    Optional<Student> findByEmail(String email);
    boolean existsByCode(String code);
    boolean existsByEmail(String email);
}

