package com.example.mcpserver.model;

public record EsgScoreResult(String ticker, double envScore,
                             double socialScore, double govScore, double totalScore,
                             String riskLevel, String performance) {
}
