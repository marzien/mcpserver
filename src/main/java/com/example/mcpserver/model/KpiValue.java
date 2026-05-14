package com.example.mcpserver.model;

import java.time.Instant;

public class KpiValue {

    private final String key;
    private double value;
    private String sourceNote;
    private Instant updatedAt;

    public KpiValue(String key, double value, String sourceNote, Instant updatedAt) {
        this.key = key;
        this.value = value;
        this.sourceNote = sourceNote;
        this.updatedAt = updatedAt;
    }

    public String getKey() { return key; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
    public String getSourceNote() { return sourceNote; }
    public void setSourceNote(String sourceNote) { this.sourceNote = sourceNote; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
