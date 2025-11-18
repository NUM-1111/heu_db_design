package com.j15.heu_db_design.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import com.j15.heu_db_design.entity.QualityDocument;

/**
 * 用于在API响应中返回文档列表的数据传输对象
 */
@Getter
@Setter
public class DocumentResponseDTO {
    private Integer documentId;
    private String title;
    private String status;
    private OffsetDateTime creationDate;

    // --- 新增字段 (来自 JOIN 查询) ---
    private String componentName; // 来自 Component 表
    private String projectHullNumber; // 来自 Project 表
    private String projectShipName; // 来自 Project 表
    private String documentTypeName; // 来自 DocumentType 表
    private String createdByUserName; // 来自 User 表

    /**
     * 新增一个辅助构造函数或静态方法，用于从实体转换
     */
    public static DocumentResponseDTO fromEntity(QualityDocument entity) {
        DocumentResponseDTO dto = new DocumentResponseDTO();
        dto.setDocumentId(entity.getDocumentId());
        dto.setTitle(entity.getTitle());
        dto.setStatus(entity.getStatus());
        dto.setCreationDate(entity.getCreationDate());

        // --- 填充关联数据 ---
        // (注意: 这需要一个已 'fetch' 的实体，或者在事务中)
        // (在我们的 Specification 查询中, JpaSpecificationExecutor 会处理好)
        if (entity.getComponent() != null) {
            dto.setComponentName(entity.getComponent().getComponentName());
            if (entity.getComponent().getProject() != null) {
                dto.setProjectHullNumber(entity.getComponent().getProject().getHullNumber());
                dto.setProjectShipName(entity.getComponent().getProject().getShipName());
            }
        }
        if (entity.getDocumentType() != null) {
            dto.setDocumentTypeName(entity.getDocumentType().getTypeName());
        }
        if (entity.getCreatedByUser() != null) {
            dto.setCreatedByUserName(entity.getCreatedByUser().getFullName());
        }

        return dto;
    }
}