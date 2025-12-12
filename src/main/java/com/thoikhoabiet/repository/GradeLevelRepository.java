package com.thoikhoabiet.repository;
import java.util.Optional;
import com.thoikhoabiet.domain.GradeLevel;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GradeLevelRepository extends JpaRepository<GradeLevel, Byte> {
    boolean existsByCode(String code);
    Optional<GradeLevel> findByName(String name);
    Optional<GradeLevel> findByCode(String code);
}






