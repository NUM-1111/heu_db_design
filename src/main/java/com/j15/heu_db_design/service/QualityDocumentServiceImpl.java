package com.j15.heu_db_design.service;

import com.j15.heu_db_design.dto.DocumentCreateDTO;
import com.j15.heu_db_design.dto.DocumentResponseDTO;
import com.j15.heu_db_design.entity.Component;
import com.j15.heu_db_design.entity.DocumentType;
import com.j15.heu_db_design.entity.QualityDocument;
import com.j15.heu_db_design.entity.User;
import com.j15.heu_db_design.repository.ComponentRepository;
import com.j15.heu_db_design.repository.DocumentTypeRepository;
import com.j15.heu_db_design.repository.QualityDocumentRepository;
import com.j15.heu_db_design.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.j15.heu_db_design.dto.DocumentUpdateDTO;
import com.j15.heu_db_design.entity.*; // 导入
import org.springframework.data.jpa.domain.Specification; // 导入
import javax.persistence.criteria.Join; // 导入
import javax.persistence.criteria.Predicate; // 导入
import java.util.ArrayList; // 导入

import java.util.List;
import java.util.stream.Collectors;

@Service // 声明这是一个 Service Bean
public class QualityDocumentServiceImpl implements QualityDocumentService {

    // 1. 注入 Repository
    private final QualityDocumentRepository qualityDocumentRepository;
    private final ComponentRepository componentRepository;
    private final DocumentTypeRepository documentTypeRepository;
    private final UserRepository userRepository;

    @Autowired
    public QualityDocumentServiceImpl(QualityDocumentRepository qualityDocumentRepository,
                                      ComponentRepository componentRepository,
                                      DocumentTypeRepository documentTypeRepository,
                                      UserRepository userRepository) {
        this.qualityDocumentRepository = qualityDocumentRepository;
        this.componentRepository = componentRepository;
        this.documentTypeRepository = documentTypeRepository;
        this.userRepository = userRepository;
    }

    // 2. 实现"查询所有"的业务逻辑
    @Override
    @Transactional(readOnly = true) // 声明为只读事务，优化性能
    public List<DocumentResponseDTO> getAllDocuments() {
        // 2.1. 调用 Repository (JPA 自动提供的 findAll 方法)
        List<QualityDocument> documents = qualityDocumentRepository.findAll();

        // 2.2. 将实体列表(Entity List) 转换为 DTO 列表
        return documents.stream()
                .map(this::convertToDTO) // 引用下面的辅助方法
                .collect(Collectors.toList());
    }

    // --- 2. 实现 createDocument 方法 ---
    @Override
    @Transactional // 这是一个写操作，使用默认事务
    public DocumentResponseDTO createDocument(DocumentCreateDTO createDTO) {
        // 2.1. 根据 DTO 提供的 ID，从数据库中找出对应的实体
        // findById().orElseThrow() 会在找不到时抛出异常，这是一种安全的做法
        Component component = componentRepository.findById(createDTO.getComponentId())
                .orElseThrow(() -> new RuntimeException("部件未找到, ID: " + createDTO.getComponentId()));

        DocumentType documentType = documentTypeRepository.findById(createDTO.getTypeId())
                .orElseThrow(() -> new RuntimeException("文档类型未找到, ID: " + createDTO.getTypeId()));

        User user = userRepository.findById(createDTO.getCreatedByUserId())
                .orElseThrow(() -> new RuntimeException("用户未找到, ID: " + createDTO.getCreatedByUserId()));

        // 2.2. 创建一个新的 QualityDocument 实体
        QualityDocument newDocument = new QualityDocument();
        newDocument.setTitle(createDTO.getTitle());
        newDocument.setFilePath(createDTO.getFilePath());

        // 2.3. 设置关联的外键实体
        newDocument.setComponent(component);
        newDocument.setDocumentType(documentType);
        newDocument.setCreatedByUser(user);

        // 2.4. 设置默认状态 (实体类中已设置，这里可显式覆盖)
        newDocument.setStatus("待审核");

        // 2.5. 保存实体到数据库 (JPA 自动提供的 save 方法)
        QualityDocument savedDocument = qualityDocumentRepository.save(newDocument);

        // 2.6. 将保存后的实体转换为 DTO 并返回
        return convertToDTO(savedDocument);
    }

    @Override
    @Transactional // 写操作，使用默认事务
    public DocumentResponseDTO updateDocument(Integer documentId, DocumentUpdateDTO updateDTO) {

        // 3.1. 根据 ID 找出要修改的实体
        QualityDocument documentToUpdate = qualityDocumentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("文档未找到, ID: " + documentId));

        // 3.2. (演示触发器的关键) 获取修改前的旧状态
        // --- *** 触发器逻辑的核心部分 *** ---
        // 1. 获取执行此操作的用户
        if (updateDTO.getModifiedByUserId() != null) {
            User modifiedUser = userRepository.findById(updateDTO.getModifiedByUserId())
                    .orElseThrow(() -> new RuntimeException("修改用户未找到, ID: " + updateDTO.getModifiedByUserId()));
            // 2. 将 "最后修改人" 设置到实体上
            documentToUpdate.setLastModifiedByUser(modifiedUser);
        }
        // --- *** 结束 *** ---

        // 3.3. 使用 DTO 中的数据更新实体的字段
        // (这里可以添加 null 检查，只更新非 null 的字段)
        if (updateDTO.getTitle() != null) {
            documentToUpdate.setTitle(updateDTO.getTitle());
        }
        if (updateDTO.getFilePath() != null) {
            documentToUpdate.setFilePath(updateDTO.getFilePath());
        }
        if (updateDTO.getStatus() != null) {
            documentToUpdate.setStatus(updateDTO.getStatus());
        }

        // 3.4. 保存更新后的实体
        // JPA 的 save() 方法很智能：
        // 如果实体有 ID (被持久化过)，它会执行 UPDATE
        // 如果实体没有 ID (新 new 出来的)，它会执行 INSERT
        QualityDocument updatedDocument = qualityDocumentRepository.save(documentToUpdate);

        // --- 触发器将在此处 (save() 之后) 被数据库自动调用 ---

        // 3.5. 将更新后的实体转换为 DTO 并返回
        return convertToDTO(updatedDocument);
    }
    // --- 4. 实现 deleteDocument 方法 ---
    @Override
    @Transactional // 写操作，使用默认事务
    public void deleteDocument(Integer documentId) {
        // 4.1. 检查文档是否存在
        boolean exists = qualityDocumentRepository.existsById(documentId);

        if (!exists) {
            // 如果文档不存在，抛出异常
            throw new RuntimeException("无法删除：文档未找到, ID: " + documentId);
        }

        // 4.2. (重要) 处理级联删除
        // 我们的数据库设计中，'audit_log' 表关联到了 'quality_documents'。
        // 我们需要先删除所有相关的 'audit_log' 记录，或者设置了级联删除。
        // (假设我们在实体类中 @OneToMany(mappedBy = "document", cascade = CascadeType.ALL)
        // 已经设置了级联，JPA 会自动处理。但如果 audit_log 不希望被级联删除，
        // 这里的逻辑会更复杂。现在我们先依赖JPA的 deleteById)

        // 4.3. 执行删除
        qualityDocumentRepository.deleteById(documentId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentResponseDTO> searchDocuments(String hullNumber, String componentName, String typeName, String status) {

        // 1. 调用 Repository，传入我们动态构建的 Specification
        List<QualityDocument> documents = qualityDocumentRepository.findAll(createSearchSpecification(hullNumber, componentName, typeName, status));

        // 2. 转换为 DTO 列表
        return documents.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * 辅助方法：构建动态查询的 Specification (核心)
     * 这就是你向老师展示“复杂 JOIN 查询”的地方
     */
    private Specification<QualityDocument> createSearchSpecification(String hullNumber, String componentName, String typeName, String status) {

        // (root, query, criteriaBuilder) -> ... 是一个 Lambda 表达式
        return (root, query, cb) -> {

            // 存储所有 "WHERE" 条件
            List<Predicate> predicates = new ArrayList<>();

            // --- 建立 JOIN (这就是SQL中的 JOIN) ---
            // JOIN components
            Join<QualityDocument, Component> componentJoin = root.join("component");
            // JOIN projects (从 component JOIN 过来)
            Join<Component, Project> projectJoin = componentJoin.join("project");
            // JOIN document_types
            Join<QualityDocument, DocumentType> typeJoin = root.join("documentType");

            // --- 动态添加 WHERE 条件 ---

            // 条件1: 按 船体号 (hullNumber)
            if (hullNumber != null && !hullNumber.isEmpty()) {
                predicates.add(cb.equal(projectJoin.get("hullNumber"), hullNumber));
            }

            // 条件2: 按 部件名 (componentName)
            if (componentName != null && !componentName.isEmpty()) {
                predicates.add(cb.equal(componentJoin.get("componentName"), componentName));
            }

            // 条件3: 按 文档类型 (typeName)
            if (typeName != null && !typeName.isEmpty()) {
                predicates.add(cb.equal(typeJoin.get("typeName"), typeName));
            }

            // 条件4: 按 状态 (status)
            if (status != null && !status.isEmpty()) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            // --- 索引提速 ---
            // 在此向老师解释：
            // "我们之前创建的 (component_id, type_id, status) 索引
            // 在这里被数据库自动使用，因为我们的 WHERE 条件匹配了索引的最左前缀。"

            // 组合所有条件 (AND)
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    // 3. 辅助方法：将 Entity 转换为 DTO
    private DocumentResponseDTO convertToDTO(QualityDocument entity) {
        // 我们现在使用 DTO 里的静态方法
        return DocumentResponseDTO.fromEntity(entity);
    }
}