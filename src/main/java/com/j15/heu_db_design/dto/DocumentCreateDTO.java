package com.j15.heu_db_design.dto;

import lombok.Getter;
import lombok.Setter;

// DTO 用于接收创建文档的请求
@Getter
@Setter
public class DocumentCreateDTO {

    // 文档本身的信息
    private String title;
    private String filePath; // 假设前端会提供一个文件路径

    // --- 用于关联外键 ---
    private Integer componentId;      // 必须指定这份文档属于哪个部件
    private Integer typeId;           // 必须指定这份文档是什么类型
    private Integer createdByUserId;  // 必须指定这份文档是谁创建的
}