package com.example.mcpserver.repository;

import com.example.mcpserver.model.ChapterStatus;
import com.example.mcpserver.model.ReportChapter;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ReportChapterRepository {

    private static final List<ReportChapter> MOCK_CHAPTERS = List.of(
            new ReportChapter("ch-001", "Executive Summary",
                    ChapterStatus.APPROVED, 850,
                    Instant.parse("2024-11-15T10:00:00Z"),
                    "<h2>Executive Summary</h2><p>This report covers the fiscal year 2024, " +
                    "highlighting record revenues and continued progress on sustainability targets.</p>",
                    "Jane Smith"),
            new ReportChapter("ch-002", "Strategy & Business Model",
                    ChapterStatus.APPROVED, 1420,
                    Instant.parse("2024-11-14T09:30:00Z"),
                    "<h2>Strategy &amp; Business Model</h2><p>Our long-term strategy focuses on " +
                    "sustainable growth, digital transformation, and stakeholder value creation.</p>",
                    "John Doe"),
            new ReportChapter("ch-003", "Sustainability Performance",
                    ChapterStatus.IN_REVIEW, 2100,
                    Instant.parse("2024-11-16T14:00:00Z"),
                    "<h2>Sustainability Performance</h2><p>Aligned with ESRS and GRI standards, " +
                    "we reduced Scope 1 &amp; 2 emissions by 5.8% versus the prior year.</p>",
                    "Anna Müller"),
            new ReportChapter("ch-004", "Governance",
                    ChapterStatus.DRAFT, 980,
                    Instant.parse("2024-11-17T08:00:00Z"),
                    "<h2>Governance</h2><p>Our governance framework ensures accountability, " +
                    "transparency, and compliance with applicable regulations.</p>",
                    "Tom Weber"),
            new ReportChapter("ch-005", "Financial Performance",
                    ChapterStatus.PUBLISHED, 1650,
                    Instant.parse("2024-11-10T11:00:00Z"),
                    "<h2>Financial Performance</h2><p>Revenue grew by 8% year-over-year to " +
                    "EUR 18.4 billion, with EBIT margin improving to 11.7%.</p>",
                    "Lisa Chen")
    );

    private static final Map<String, ReportChapter> BY_ID = MOCK_CHAPTERS.stream()
            .collect(Collectors.toMap(ReportChapter::getId, c -> c));

    public List<ReportChapter> findByReportId(String reportId) {
        return MOCK_CHAPTERS;
    }

    public Optional<ReportChapter> findById(String chapterId) {
        return Optional.ofNullable(BY_ID.get(chapterId));
    }
}
