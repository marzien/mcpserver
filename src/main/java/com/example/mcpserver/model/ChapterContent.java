package com.example.mcpserver.model;

public record ChapterContent(String id, String title,
                             String bodyHtml, ChapterStatus status, String author) {
}
