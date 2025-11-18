package com.j15.heu_db_design.controller;

import com.j15.heu_db_design.dto.DocumentCreateDTO;
import com.j15.heu_db_design.dto.DocumentResponseDTO;
import com.j15.heu_db_design.service.QualityDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.j15.heu_db_design.dto.DocumentUpdateDTO; // 导入
import org.springframework.web.bind.annotation.PathVariable; // 导入
import org.springframework.web.bind.annotation.PutMapping; //
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController // 声明这是一个 RESTful Controller (自动序列化返回值为 JSON)
@RequestMapping("/api/documents") //为此 Controller 设置基础 URL 路由
public class QualityDocumentController {

    // 1. 注入 Service
    private final QualityDocumentService qualityDocumentService;

    @Autowired
    public QualityDocumentController(QualityDocumentService qualityDocumentService) {
        this.qualityDocumentService = qualityDocumentService;
    }

    /**
     * API 接口：获取所有文档列表
     * HTTP 方法: GET
     * 访问 URL: /api/documents
     *
     * @return 文档DTO列表
     */
    @GetMapping
    public List<DocumentResponseDTO> getAllDocuments() {
        // 2. 调用 Service 层的方法
        return qualityDocumentService.getAllDocuments();
    }

    /**
     * API 接口：创建一份新文档
     * HTTP 方法: POST
     * 访问 URL: /api/documents
     *
     * @param createDTO 包含文档数据的 JSON 对象
     * @return 创建成功后的文档 DTO
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 返回 HTTP 201 (Created) 状态码
    public DocumentResponseDTO createDocument(@RequestBody DocumentCreateDTO createDTO) {
        // @RequestBody 告诉 Spring Boot 从 HTTP 请求体中解析 JSON 并填充到 DTO 中
        return qualityDocumentService.createDocument(createDTO);
    }

    // --- 3. 添加 "修改文档" 的 PUT 接口 ---
    /**
     * API 接口：修改一份已存在的文档
     * HTTP 方法: PUT
     * 访问 URL: /api/documents/{id} (例如 /api/documents/1)
     *
     * @param id 要修改的文档 ID，从 URL 路径中获取
     * @param updateDTO 包含修改数据的 JSON 对象
     * @return 修改成功后的文档 DTO
     */
    @PutMapping("/{id}")
    public DocumentResponseDTO updateDocument(@PathVariable Integer id, @RequestBody DocumentUpdateDTO updateDTO) {
        // @PathVariable 告诉 Spring Boot 从 URL 路径中读取 {id}
        return qualityDocumentService.updateDocument(id, updateDTO);
    }
    // --- 4. 添加 "删除文档" 的 DELETE 接口 ---
    /**
     * API 接口：删除一份已存在的文档
     * HTTP 方法: DELETE
     * 访问 URL: /api/documents/{id} (例如 /api/documents/1)
     *
     * @param id 要删除的文档 ID，从 URL 路径中获取
     * @return 返回 HTTP 204 (No Content)
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 成功删除后返回 HTTP 204 状态码
    public void deleteDocument(@PathVariable Integer id) {
        qualityDocumentService.deleteDocument(id);
    }
    // --- 5. 添加 "复杂搜索" 的 GET 接口 ---
    /**
     * API 接口：复杂搜索
     * HTTP 方法: GET
     * 访问 URL: /api/documents/search?hullNumber=...&componentName=...
     *
     * @param hullNumber    (可选)
     * @param componentName (可选)
     * @param typeName      (可选)
     * @param status        (可选)
     * @return 搜索结果 DTO 列表
     */
    @GetMapping("/search")
    public List<DocumentResponseDTO> searchDocuments(
            @RequestParam(required = false) String hullNumber,
            @RequestParam(required = false) String componentName,
            @RequestParam(required = false) String typeName,
            @RequestParam(required = false) String status
    ) {
        // @RequestParam 允许我们从 URL 参数中读取
        return qualityDocumentService.searchDocuments(hullNumber, componentName, typeName, status);
    }

}