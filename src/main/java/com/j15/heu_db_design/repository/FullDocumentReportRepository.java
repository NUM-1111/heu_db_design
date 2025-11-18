package com.j15.heu_db_design.repository;

import com.j15.heu_db_design.entity.FullDocumentReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 用于查询 v_full_document_report 视图的 Repository
 */
@Repository
public interface FullDocumentReportRepository extends JpaRepository<FullDocumentReport, Integer> {
    // 继承 JpaRepository 会自动给我们 findAll(), findById() 等方法
    // 因为实体是 @Immutable，我们不会使用 save() 或 delete()
}