package com.controller;

import com.annotation.IgnoreAuth;
import com.entity.ChartData;
import com.entity.OverviewData;
import com.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tourism")
public class TourismController {
    @Autowired
    private TourismService tourismService;

    /**
     * 获取概览数据
     */
    @IgnoreAuth
    @GetMapping("/overview")
    public OverviewData getOverviewData() {
        return tourismService.getOverviewData();
    }

    /**
     * 获取图表数据
     */
    @IgnoreAuth
    @GetMapping("/chart-data")
    public ChartData getChartData() {
        return tourismService.getChartData();
    }
}
