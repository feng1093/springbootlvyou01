package com.dao;

import com.entity.ChartData;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface TourismMapper {
    // 总景点数
    Long countTotal();

    // 平均评分
    Double avgRating();

    // 免费景点占比
    Double freeRate();

    // 按类型统计数量
    @MapKey("type")
    List<Map<String, Object>> countByType();

    // 按评分区间统计
    @MapKey("range")
    List<Map<String, Object>> countByScoreRange();

    // 按价格区间统计
    @MapKey("menpiao")
    List<Map<String, Object>> countByPriceRange();

    // 按季节推荐统计
    @MapKey("season")
    List<Map<String, Object>> countBySeason();

    // 按游玩时长统计
    @MapKey("duration")
    List<Map<String, Object>> countByDuration();

    // 评分与价格关系
    List<ChartData.ScorePriceRelation> getScorePriceRelations();

    // 按省份统计
    @MapKey("province")
    List<Map<String, Object>> countByProvince();

    // 按开放时间统计
    @MapKey("kaifangshijian")
    List<Map<String, Object>> countByOpeningHours();

    // 按小贴士统计
    @MapKey("tip")
    List<Map<String, Object>> countByTips();

    // 按类型统计平均价格
    @MapKey("type")
    List<Map<String, Object>> avgPriceByType();

    // 按评分等级统计
    int countByGrade(double min, double max);
}
