package com.j15.heu_db_design.repository;

import com.j15.heu_db_design.entity.QualityDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

@Repository
public interface QualityDocumentRepository extends JpaRepository<QualityDocument, Integer>,JpaSpecificationExecutor<QualityDocument> {
    // 基础 CRUD 方法已自动获得
}