package com.j15.heu_db_design.service;

import com.j15.heu_db_design.dto.DocumentResponseDTO;
import com.j15.heu_db_design.dto.DocumentCreateDTO;
import com.j15.heu_db_design.dto.DocumentUpdateDTO;


import java.util.List;

public interface QualityDocumentService {
    /**
     * 获取所有质量文档的基础信息列表
     * @return DTO 列表
     */
    List<DocumentResponseDTO> getAllDocuments();
    /**
     * 创建一份新的质量文档
     * @param createDTO 包含新文档数据的 DTO
     * @return 创建成功后返回的 DTO
     */
    DocumentResponseDTO createDocument(DocumentCreateDTO createDTO);
    /**
     * 修改一份已存在的质量文档
     * @param documentId 要修改的文档ID
     * @param updateDTO 包含新数据的 DTO
     * @return 修改成功后返回的 DTO
     */
    DocumentResponseDTO updateDocument(Integer documentId, DocumentUpdateDTO updateDTO);
    /**
     * 根据 ID 删除一份文档
     * @param documentId 要删除的文档ID
     */
    void deleteDocument(Integer documentId);
    /**
     * 功能 B：复杂动态搜索
     * @param hullNumber 船体号 (可选)
     * @param componentName 部件名 (可选)
     * @param typeName 文档类型 (可选)
     * @param status 状态 (可选)
     * @return 复合查询后的 DTO 列表
     */
    List<DocumentResponseDTO> searchDocuments(String hullNumber, String componentName, String typeName, String status);
}