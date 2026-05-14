package com.example.mcpserver.model;

import java.time.Instant;

public class ReportChapter {

    private final String id;
    private final String title;
    private final ChapterStatus status;
    private final int wordCount;
    private final Instant lastModified;
    private final String bodyHtml;
    private final String author;

    public ReportChapter(String id, String title, ChapterStatus status, int wordCount,
                         Instant lastModified, String bodyHtml, String author) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.wordCount = wordCount;
        this.lastModified = lastModified;
        this.bodyHtml = bodyHtml;
        this.author = author;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public ChapterStatus getStatus() { return status; }
    public int getWordCount() { return wordCount; }
    public Instant getLastModified() { return lastModified; }
    public String getBodyHtml() { return bodyHtml; }
    public String getAuthor() { return author; }
}
