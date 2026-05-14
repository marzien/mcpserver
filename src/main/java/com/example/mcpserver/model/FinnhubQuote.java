package com.example.mcpserver.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Standard Finnhub Quote structure enriched with nexxar metadata.
 * Lombok handles all boilerplate (getters, setters, toString).
 */

public class FinnhubQuote {

    @JsonProperty("c") private Double currentPrice;
    @JsonProperty("d") private Double change;
    @JsonProperty("dp") private Double percentChange;
    @JsonProperty("h") private Double highPrice;
    @JsonProperty("l") private Double lowPrice;
    @JsonProperty("o") private Double openPrice;
    @JsonProperty("pc") private Double previousClose;

    // Custom metadata for nexxar reporting
    private String reportStatus;
    private String lastUpdated;
    private String dataSource;

    public Double getChange() {
        return change;
    }

    public void setChange(Double change) {
        this.change = change;
    }

    public Double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Double getPercentChange() {
        return percentChange;
    }

    public void setPercentChange(Double percentChange) {
        this.percentChange = percentChange;
    }

    public Double getHighPrice() {
        return highPrice;
    }

    public void setHighPrice(Double highPrice) {
        this.highPrice = highPrice;
    }

    public Double getLowPrice() {
        return lowPrice;
    }

    public void setLowPrice(Double lowPrice) {
        this.lowPrice = lowPrice;
    }

    public Double getOpenPrice() {
        return openPrice;
    }

    public void setOpenPrice(Double openPrice) {
        this.openPrice = openPrice;
    }

    public Double getPreviousClose() {
        return previousClose;
    }

    public void setPreviousClose(Double previousClose) {
        this.previousClose = previousClose;
    }

    public String getReportStatus() {
        return reportStatus;
    }

    public void setReportStatus(String reportStatus) {
        this.reportStatus = reportStatus;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }
}