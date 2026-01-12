package com.service.impl;

import com.dao.TourismMapper;
import com.entity.ChartData;
import com.entity.OverviewData;
import com.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class TourismServiceImpl implements TourismService {
    @Autowired
    private TourismMapper tourismMapper;

    @Override
    public OverviewData getOverviewData() {
        OverviewData overview = new OverviewData();

        // 设置基础统计数据
        overview.setUpdateTime(new Date());
        overview.setTotalCount(tourismMapper.countTotal());
        overview.setAvgScore(tourismMapper.avgRating());
        overview.setFreeRate(tourismMapper.freeRate());

        // 构建核心指标
        List<OverviewData.Indicator> indicators = new ArrayList<>();

        // 最高评分景点
        OverviewData.Indicator highScore = new OverviewData.Indicator();
        highScore.setTitle("最高评分景点");
        highScore.setValue("5.0分");
        highScore.setIcon("🏆");
        highScore.setColor("#ff69b4");
        highScore.setTrend(2.3);
        indicators.add(highScore);

        // 最低价格景点
        OverviewData.Indicator lowPrice = new OverviewData.Indicator();
        lowPrice.setTitle("最低价格景点");
        lowPrice.setValue("免费");
        lowPrice.setIcon("🆓");
        lowPrice.setColor("#52c41a");
        lowPrice.setTrend(-1.2);
        indicators.add(lowPrice);

        // 热门季节
        OverviewData.Indicator hotSeason = new OverviewData.Indicator();
        hotSeason.setTitle("热门季节");
        hotSeason.setValue("秋季");
        hotSeason.setIcon("🍁");
        hotSeason.setColor("#faad14");
        hotSeason.setTrend(5.7);
        indicators.add(hotSeason);

        // 平均游玩时长
        OverviewData.Indicator avgTime = new OverviewData.Indicator();
        avgTime.setTitle("平均游玩时长");
        avgTime.setValue("半天");
        avgTime.setIcon("⏰");
        avgTime.setColor("#1890ff");
        avgTime.setTrend(0.8);
        indicators.add(avgTime);

        // 最多类型
        OverviewData.Indicator topType = new OverviewData.Indicator();
        topType.setTitle("最多类型");
        topType.setValue("公园");
        topType.setIcon("🌳");
        topType.setColor("#722ed1");
        topType.setTrend(3.1);
        indicators.add(topType);

        // 热门省份
        OverviewData.Indicator hotProvince = new OverviewData.Indicator();
        hotProvince.setTitle("热门省份");
        hotProvince.setValue("广东省");
        hotProvince.setIcon("📍");
        hotProvince.setColor("#ff7a45");
        hotProvince.setTrend(4.5);
        indicators.add(hotProvince);

        overview.setIndicators(indicators);
        return overview;
    }

    @Override
    public ChartData getChartData() {
        ChartData chartData = new ChartData();

        // 1. 景点类型分布
        List<Map<String, Object>> typeList = tourismMapper.countByType();
        Map<String, Integer> typeMap = new HashMap<>();
        for (Map<String, Object> item : typeList) {
            String type = (String) item.get("type");
            Integer count = ((Number) item.get("count")).intValue();
            System.out.println("mapper拿到的景点类型分布数据为"+item);
            if (type != null) {
                typeMap.put(type, count);
            }
        }
        chartData.setTypes(typeMap);

        // 2. 评分分布
        List<Map<String, Object>> scoreList = tourismMapper.countByScoreRange();
        Map<String, Integer> scoreMap = new HashMap<>();
        for (Map<String, Object> item : scoreList) {
            String scoreRange = (String) item.get("score_range"); // 字符串类型，直接强转
            Long countLong = (Long) item.get("count"); // COUNT(*) 是 Long 类型
            Integer count = countLong.intValue(); // 转为 Integer
            System.out.println("mapper拿到的评分分布数据为"+item);
            if (scoreRange != null) {
                scoreMap.put(scoreRange, count);
            }
        }
        chartData.setScores(scoreMap);

        // 3. 价格区间统计
        List<Map<String, Object>> priceList = tourismMapper.countByPriceRange();
        Map<String, Integer> priceMap = new HashMap<>();
        for (Map<String, Object> item : priceList) {
            String priceRange = (String) item.get("price_range");
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的价格区间统计数据为"+item);
            if (priceRange != null) {
                priceMap.put(priceRange, count);
            }
        }
        chartData.setPrices(priceMap);

        // 4. 季节推荐分布
        List<Map<String, Object>> jianyijijieList = tourismMapper.countBySeason();
        Map<String, Integer> jianyijijieMap = new HashMap<>();
        for (Map<String, Object> item : jianyijijieList) {
            // 从Map中获取"season"（与SQL别名一致）
            String season = (String) item.get("season");
            // 双重保险：如果仍为null，强制替换为"未知"
            if (season == null) {
                season = "未知";
            }
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的季节推荐分布数据为"+item);
            jianyijijieMap.put(season, count);
        }
        chartData.setSeasons(jianyijijieMap);

        // 5. 游玩时长统计
        List<Map<String, Object>> jianyishichangList = tourismMapper.countByDuration();
        Map<String, Integer> jianyishichangMap = new HashMap<>();
        for (Map<String, Object> item : jianyishichangList) {
            String jianyishichang = (String) item.get("duration");
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的游玩时长统计数据为"+item);
            if (jianyishichang != null) {
                jianyishichangMap.put(jianyishichang, count);
            }
        }
        chartData.setDurations(jianyishichangMap);

        // 6. 评分与价格关系
        chartData.setRelations(tourismMapper.getScorePriceRelations());

        // 7. 地区分布统计
        List<Map<String, Object>> dizhiList = tourismMapper.countByProvince();
        Map<String, Integer> dizhiMap = new HashMap<>();
        for (Map<String, Object> item : dizhiList) {
            String dizhi = (String) item.get("province");
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的地区分布统计数据为"+item);
            if (dizhi != null) {
                dizhiMap.put(dizhi, count);
            }
        }
        chartData.setRegions(dizhiMap);

        // 8. 开放时间分布
        List<Map<String, Object>> kaifangshijainList = tourismMapper.countByOpeningHours();
        Map<String, Integer> kaifangshijainMap = new HashMap<>();
        for (Map<String, Object> item : kaifangshijainList) {
            String kaifangshijain = (String) item.get("kaifangshijian");
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的开放时间分布数据为"+item);
            if (kaifangshijain != null) {
                kaifangshijainMap.put(kaifangshijain, count);
            }
        }
        chartData.setOpenTimes(kaifangshijainMap);

        // 9. 热门小贴士统计
        List<Map<String, Object>> xiaotieshiList = tourismMapper.countByTips();
        Map<String, Integer> xiaotieshiMap = new HashMap<>();
        for (Map<String, Object> item : xiaotieshiList) {
            String xiaotieshi = (String) item.get("tip");
            Long countLong = (Long) item.get("count");
            Integer count = countLong.intValue();
            System.out.println("mapper拿到的热门小贴士统计数据为"+item);
            if (xiaotieshi != null) {
                xiaotieshiMap.put(xiaotieshi, count);
            }
        }
        chartData.setTopTips(xiaotieshiMap);

        // 10. 类型与价格关系
        List<Map<String, Object>> mingziList = tourismMapper.avgPriceByType();
        Map<String, Double> mingziPriceMap = new HashMap<>();
        if (mingziList != null) {
            for (Map<String, Object> item : mingziList) {
                if (item == null) continue;
                String mingzi = (String) item.get("type");
                // 步骤1：先转为 BigDecimal
                BigDecimal avgPriceBigDecimal = (BigDecimal) item.get("avg_price");
                // 步骤2：再转为 Double
                Double avgPrice = avgPriceBigDecimal != null ? avgPriceBigDecimal.doubleValue() : 0.0;
                System.out.println("mapper拿到的类型与价格关系数据为"+item);
                if (mingzi != null) {
                    mingziPriceMap.put(mingzi, avgPrice);
                }
            }
        }
        chartData.setTypePrice(mingziPriceMap);

        // 11. 月度访问预测
        ChartData.MonthlyVisits monthlyVisits = new ChartData.MonthlyVisits();
        monthlyVisits.setActual(Arrays.asList(120, 150, 210, 320, 450, 580, 620, 680, 520, 410, 320, 280));
        monthlyVisits.setForecast(Arrays.asList(130, 160, 230, 340, 480, 610, 650, 720, 550, 430, 340, 300));
        chartData.setMonthlyVisits(monthlyVisits);

        // 12. 评分等级分布
        List<ChartData.GradeDistribution> gradeList = new ArrayList<>();
        gradeList.add(createGrade("五星", tourismMapper.countByGrade(4.5, 5.0)));
        gradeList.add(createGrade("四星", tourismMapper.countByGrade(4.0, 4.4)));
        gradeList.add(createGrade("三星", tourismMapper.countByGrade(3.5, 3.9)));
        gradeList.add(createGrade("二星", tourismMapper.countByGrade(3.0, 3.4)));
        gradeList.add(createGrade("一星", tourismMapper.countByGrade(0.0, 2.9)));
        chartData.setGradeDistribution(gradeList);

        return chartData;
    }

    private ChartData.GradeDistribution createGrade(String name, int count) {
        ChartData.GradeDistribution grade = new ChartData.GradeDistribution();
        grade.setName(name);
        grade.setValue(count);
        return grade;
    }
}