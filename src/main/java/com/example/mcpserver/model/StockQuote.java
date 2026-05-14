package com.example.mcpserver.model;

import java.time.Instant;

public record StockQuote(String symbol, double current,
                         double change, double changePercent, double high,
                         double low, double open, Instant timestamp) {
}
