package com.j15.heu_db_design.service;
import com.j15.heu_db_design.entity.FullDocumentReport;
import com.j15.heu_db_design.repository.FullDocumentReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final FullDocumentReportRepository reportRepository;

    @Autowired
    public ReportServiceImpl(FullDocumentReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FullDocumentReport> getFullDocumentReport() {
        // *** 演示的关键点 ***
        // 我们的 Java 代码极其简单！
        // 所有的 JOIN 复杂性都被隐藏在了数据库视图中。
        return reportRepository.findAll();
    }
}