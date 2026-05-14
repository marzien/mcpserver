package com.example.mcpserver.model;

public class SustainabilityMetric {

    private final String key;
    private final String displayName;
    private final double value;
    private final String unit;
    private final String esrsReference;
    private final String griReference;
    private final Double yoyChange;

    public SustainabilityMetric(String key, String displayName, double value, String unit,
                                String esrsReference, String griReference, Double yoyChange) {
        this.key = key;
        this.displayName = displayName;
        this.value = value;
        this.unit = unit;
        this.esrsReference = esrsReference;
        this.griReference = griReference;
        this.yoyChange = yoyChange;
    }

    public String getKey() { return key; }
    public String getDisplayName() { return displayName; }
    public double getValue() { return value; }
    public String getUnit() { return unit; }
    public String getEsrsReference() { return esrsReference; }
    public String getGriReference() { return griReference; }
    public Double getYoyChange() { return yoyChange; }
}
