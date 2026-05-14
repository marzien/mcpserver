package com.example.mcpserver.model;

public record CompanyMetrics(String symbol, Object pe,
                             Object eps, Object weekHigh52, Object weekLow52,
                             Object marketCap) {
}
