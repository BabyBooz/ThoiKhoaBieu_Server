package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.ClassEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassRepository extends JpaRepository<ClassEntity, Integer> {
    Optional<ClassEntity> findByName(String name);
    Optional<ClassEntity> findByCode(String code);
    boolean existsByName(String name);
    boolean existsByCode(String code);
    List<ClassEntity> findByGradeLevelId(Byte gradeLevelId);
}

