package com.entity;

import java.util.Date;
import java.util.List;

public class OverviewData {
    private Date updateTime;
    private Long totalCount;
    private Double avgScore;
    private Double freeRate;
    private List<Indicator> indicators;

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    public Double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(Double avgScore) {
        this.avgScore = avgScore;
    }

    public Double getFreeRate() {
        return freeRate;
    }

    public void setFreeRate(Double freeRate) {
        this.freeRate = freeRate;
    }

    public List<Indicator> getIndicators() {
        return indicators;
    }

    public void setIndicators(List<Indicator> indicators) {
        this.indicators = indicators;
    }

    public static class Indicator {
        private String title;
        private String value;
        private String icon;
        private String color;
        private Double trend;


        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public Double getTrend() {
            return trend;
        }

        public void setTrend(Double trend) {
            this.trend = trend;
        }
    }
}
