package com.weather.api.dto;

public class MonthlyStatsDTO {

    private String month;
    private Double min;
    private Double median;
    private Double max;

    public MonthlyStatsDTO(String month, Double min, Double median, Double max) {
        this.month = month;
        this.min = min;
        this.median = median;
        this.max = max;
    }

    public String getMonth() {
        return month;
    }

    public Double getMin() {
        return min;
    }

    public Double getMedian() {
        return median;
    }

    public Double getMax() {
        return max;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setMin(Double min) {
        this.min = min;
    }

    public void setMedian(Double median) {
        this.median = median;
    }

    public void setMax(Double max) {
        this.max = max;
    }
}