package com.example.mcpserver.model;

import java.time.Instant;

public record ChapterSummary(String id, String title,
                             ChapterStatus status, int wordCount, Instant lastModified) {
}
