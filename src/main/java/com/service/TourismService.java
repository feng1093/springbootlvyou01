package com.service;

import com.entity.ChartData;
import com.entity.OverviewData;

import java.util.List;
import java.util.Map;

public interface TourismService {
    /**
     * 获取概览数据
     */
    OverviewData getOverviewData();

    /**
     * 获取图表数据
     */
    ChartData getChartData();

}
