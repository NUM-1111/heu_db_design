package com.j15.heu_db_design.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Immutable; // 导入

import javax.persistence.Column; // 导入
import javax.persistence.Entity;
import javax.persistence.Id; // 导入
import javax.persistence.Table;
import java.time.OffsetDateTime;

/**
 * 这是一个 "只读" 实体，用于映射到 v_full_document_report 视图
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "v_full_document_report") // 映射到我们创建的视图
@Immutable // 告诉 Hibernate 这是一个不可变(只读)的数据结构
public class FullDocumentReport {

    // 视图需要一个主键，我们就用文档ID
    @Id
    @Column(name = "document_id")
    private Integer documentId;

    @Column(name = "document_title")
    private String documentTitle;

    @Column(name = "document_status")
    private String documentStatus;

    @Column(name = "creation_date")
    private OffsetDateTime creationDate;

    @Column(name = "file_path") // <-- *** 在此添加 filePath 字段 ***
    private String filePath;

    @Column(name = "component_name")
    private String componentName;

    @Column(name = "project_hull_number")
    private String projectHullNumber;

    @Column(name = "project_ship_name")
    private String projectShipName;

    @Column(name = "document_type_name")
    private String documentTypeName;

    @Column(name = "created_by_user_name")
    private String createdByUserName;
}