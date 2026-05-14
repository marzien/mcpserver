package com.example.mcpserver.model;

public record SustainabilityKpi(String key, String displayName,
                                double value, String unit, String esrsRef,
                                String griRef, Double yoyChangePercent) {
}
