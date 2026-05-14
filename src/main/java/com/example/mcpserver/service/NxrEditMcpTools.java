package com.example.mcpserver.service;

import com.example.mcpserver.model.ChapterContent;
import com.example.mcpserver.model.ChapterSummary;
import com.example.mcpserver.model.KpiUpdateResult;
import com.example.mcpserver.repository.KpiValueRepository;
import com.example.mcpserver.repository.ReportChapterRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NxrEditMcpTools {

    private final ReportChapterRepository chapters;
    private final KpiValueRepository kpiValues;

    public NxrEditMcpTools(ReportChapterRepository chapters,
                           KpiValueRepository kpiValues) {
        this.chapters = chapters;
        this.kpiValues = kpiValues;
    }

    @Tool(description = """
        List all chapters of a specific report with their
        completion status (DRAFT, REVIEW, APPROVED, PUBLISHED).
        Input: reportId (e.g. "omv-annual-2024")
        """)
    public List<ChapterSummary> listReportChapters(
            @ToolParam(description = "Report identifier") String reportId) {

        return chapters.findByReportId(reportId).stream()
                .map(c -> new ChapterSummary(
                        c.getId(), c.getTitle(),
                        c.getStatus(), c.getWordCount(),
                        c.getLastModified()))
                .toList();
    }

    @Tool(description = """
        Retrieve the full text content of a specific report chapter.
        Use this to review or proofread a chapter before publication.
        """)
    public ChapterContent getChapterContent(
            @ToolParam(description = "Chapter ID") String chapterId) {

        var chapter = chapters.findById(chapterId)
                .orElseThrow(() -> new McpToolException(
                        "Chapter not found: " + chapterId));

        return new ChapterContent(
                chapter.getId(),
                chapter.getTitle(),
                chapter.getBodyHtml(),
                chapter.getStatus(),
                chapter.getAuthor()
        );
    }

    @Tool(description = """
        Update a KPI value in the report (e.g. revenue, headcount,
        CO2 emissions). Triggers a re-render of all chart components
        that reference this KPI. Requires EDITOR role.
        """)
    public KpiUpdateResult updateKpiValue(
            @ToolParam(description = "KPI key, e.g. 'revenue_eur_m'")
            String kpiKey,
            @ToolParam(description = "New numeric value")
            double value,
            @ToolParam(description = "Source / audit note")
            String sourceNote) {

        var kpi = kpiValues.findByKey(kpiKey)
                .orElseThrow(() -> new McpToolException(
                        "KPI not found: " + kpiKey));

        var previous = kpi.getValue();
        kpi.setValue(value);
        kpi.setSourceNote(sourceNote);
        kpi.setUpdatedAt(Instant.now());
        kpiValues.save(kpi);

        return new KpiUpdateResult(kpiKey, previous, value,
                "KPI updated. Dependent charts will re-render.", true);
    }
}
