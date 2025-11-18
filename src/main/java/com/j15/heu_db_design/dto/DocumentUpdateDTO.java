package com.j15.heu_db_design.dto;

import lombok.Getter;
import lombok.Setter;

// DTO 用于接收更新文档的请求
@Getter
@Setter
public class DocumentUpdateDTO {

    // 允许被修改的字段
    private String title;
    private String filePath;
    private String status; // 我们的“审批”功能C，本质上就是修改这个字段

    // 通常，我们不允许在“修改”时更改外键（如 componentId），
    // 如果需要，那属于“重新分配”操作，逻辑会更复杂。
    private Integer modifiedByUserId;
}