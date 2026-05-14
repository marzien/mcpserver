package com.example.mcpserver.model;

public record KpiUpdateResult(String kpiKey, double previousValue,
                              double newValue, String message, boolean success) {
}
