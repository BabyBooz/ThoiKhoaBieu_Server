package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.ClassEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassRepository extends JpaRepository<ClassEntity, Integer> {
    List<ClassEntity> findByTeacherId(Integer teacherId);
    Optional<ClassEntity> findByName(String name);
    Optional<ClassEntity> findByCode(String code);
    boolean existsByName(String name);
    boolean existsByCode(String code);
    List<ClassEntity> findByGradeLevelId(Byte gradeLevelId);
}

