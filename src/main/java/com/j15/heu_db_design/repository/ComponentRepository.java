package com.j15.heu_db_design.repository;

import com.j15.heu_db_design.entity.Component;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComponentRepository extends JpaRepository<Component, Integer> {
    // 基础 CRUD 方法已自动获得
}