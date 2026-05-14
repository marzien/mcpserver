package com.example.mcpserver.model;

public record FinnhubEsgResponse(double environmentScore,
                                 double socialScore, double governanceScore,
                                 double totalEsgScore, String esgRiskLevel,
                                 String esgPerformance) {
}
