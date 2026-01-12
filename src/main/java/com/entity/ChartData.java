package com.entity;

import java.util.List;
import java.util.Map;

public class ChartData {
    // 1. 景点类型分布
    private Map<String, Integer> types;

    // 2. 评分分布
    private Map<String, Integer> scores;

    // 3. 价格区间统计
    private Map<String, Integer> prices;

    // 4. 季节推荐分布
    private Map<String, Integer> seasons;

    // 5. 游玩时长统计
    private Map<String, Integer> durations;

    // 6. 评分与价格关系
    private List<ScorePriceRelation> relations;

    // 7. 地区分布统计
    private Map<String, Integer> regions;

    // 8. 开放时间分布
    private Map<String, Integer> openTimes;

    // 9. 热门小贴士统计
    private Map<String, Integer> topTips;

    // 10. 类型与价格关系
    private Map<String, Double> typePrice;

    // 11. 月度访问预测
    private MonthlyVisits monthlyVisits;

    // 12. 评分等级分布
    private List<GradeDistribution> gradeDistribution;

    public Map<String, Integer> getTypes() {
        return types;
    }

    public void setTypes(Map<String, Integer> types) {
        this.types = types;
    }

    public Map<String, Integer> getScores() {
        return scores;
    }

    public void setScores(Map<String, Integer> scores) {
        this.scores = scores;
    }

    public Map<String, Integer> getPrices() {
        return prices;
    }

    public void setPrices(Map<String, Integer> prices) {
        this.prices = prices;
    }

    public Map<String, Integer> getSeasons() {
        return seasons;
    }

    public void setSeasons(Map<String, Integer> seasons) {
        this.seasons = seasons;
    }

    public Map<String, Integer> getDurations() {
        return durations;
    }

    public void setDurations(Map<String, Integer> durations) {
        this.durations = durations;
    }

    public List<ScorePriceRelation> getRelations() {
        return relations;
    }

    public void setRelations(List<ScorePriceRelation> relations) {
        this.relations = relations;
    }

    public Map<String, Integer> getRegions() {
        return regions;
    }

    public void setRegions(Map<String, Integer> regions) {
        this.regions = regions;
    }

    public Map<String, Integer> getOpenTimes() {
        return openTimes;
    }

    public void setOpenTimes(Map<String, Integer> openTimes) {
        this.openTimes = openTimes;
    }

    public Map<String, Integer> getTopTips() {
        return topTips;
    }

    public void setTopTips(Map<String, Integer> topTips) {
        this.topTips = topTips;
    }

    public Map<String, Double> getTypePrice() {
        return typePrice;
    }

    public void setTypePrice(Map<String, Double> typePrice) {
        this.typePrice = typePrice;
    }

    public MonthlyVisits getMonthlyVisits() {
        return monthlyVisits;
    }

    public void setMonthlyVisits(MonthlyVisits monthlyVisits) {
        this.monthlyVisits = monthlyVisits;
    }

    public List<GradeDistribution> getGradeDistribution() {
        return gradeDistribution;
    }

    public void setGradeDistribution(List<GradeDistribution> gradeDistribution) {
        this.gradeDistribution = gradeDistribution;
    }

    public static class ScorePriceRelation {
        private Double score;
        private Double price;
        private Integer count;

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }

        public Double getPrice() {
            return price;
        }

        public void setPrice(Double price) {
            this.price = price;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }


    public static class MonthlyVisits {
        private List<Integer> actual;
        private List<Integer> forecast;

        public List<Integer> getActual() {
            return actual;
        }

        public void setActual(List<Integer> actual) {
            this.actual = actual;
        }

        public List<Integer> getForecast() {
            return forecast;
        }

        public void setForecast(List<Integer> forecast) {
            this.forecast = forecast;
        }
    }


    public static class GradeDistribution {
        private String name;
        private Integer value;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getValue() {
            return value;
        }

        public void setValue(Integer value) {
            this.value = value;
        }
    }
}
