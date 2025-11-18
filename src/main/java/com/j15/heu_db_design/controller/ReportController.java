package com.j15.heu_db_design.controller;

import com.j15.heu_db_design.entity.FullDocumentReport;
import com.j15.heu_db_design.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports") // 新的 API 路由
public class ReportController {

    private final ReportService reportService;

    @Autowired
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    /**
     * API 接口：获取综合报告
     * HTTP 方法: GET
     * 访问 URL: /api/reports/full-document-report
     */
    @GetMapping("/full-document-report")
    public List<FullDocumentReport> getFullReport() {
        // 直接调用 Service，该 Service 直接调用 findAll()
        return reportService.getFullDocumentReport();
    }
}