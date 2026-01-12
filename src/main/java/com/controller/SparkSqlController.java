package com.controller;

import com.service.SparkSqlService;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sparksql")
public class SparkSqlController {

    @Autowired
    private SparkSqlService sparkSqlService;

    /**
     * 景点访问量分析接口
     *
     * @return 分析结果
     */
    @RequestMapping("/scenic-visits")
    public R analyzeScenicVisits() {
        try {
            List<SparkSqlService.MockRow> results = sparkSqlService.analyzeScenicSpotVisits();
            // 将Row对象转换为可序列化的Map
            List<String> resultStrings = results.stream()
                    .map(row -> {
                        Object province = row.get(0);
                        Object spotCount = row.get(1);
                        Object totalVisits = row.get(2);
                        Object avgVisits = row.get(3);
                        return String.format("省份: %s, 景点数: %s, 总访问量: %s, 平均访问量: %.2f",
                                province != null ? province.toString() : "null",
                                spotCount != null ? spotCount.toString() : "null",
                                totalVisits != null ? totalVisits.toString() : "null",
                                avgVisits != null ? (Double) avgVisits : 0.0
                        );
                    })
                    .collect(Collectors.toList());

            return R.ok().put("data", resultStrings);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("景点访问量分析失败: " + e.getMessage());
        }
    }

    /**
     * 用户行为分析接口
     *
     * @return 分析结果
     */
    @RequestMapping("/user-behavior")
    public R analyzeUserBehavior() {
        try {
            List<SparkSqlService.MockRow> results = sparkSqlService.analyzeUserBehavior();
            // 将Row对象转换为可序列化的Map
            List<String> resultStrings = results.stream()
                    .map(row -> {
                        Object action = row.get(0);
                        Object count = row.get(1);
                        Object userCount = row.get(2);
                        return String.format("行为类型: %s, 行为次数: %s, 涉及用户数: %s",
                                action != null ? action.toString() : "null",
                                count != null ? count.toString() : "null",
                                userCount != null ? userCount.toString() : "null"
                        );
                    })
                    .collect(Collectors.toList());

            return R.ok().put("data", resultStrings);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("用户行为分析失败: " + e.getMessage());
        }
    }

    /**
     * 复杂数据分析接口
     *
     * @return 分析结果
     */
    @RequestMapping("/complex-analysis")
    public R complexAnalysis() {
        try {
            List<SparkSqlService.MockRow> results = sparkSqlService.complexAnalysis();
            // 将Row对象转换为可序列化的Map
            List<String> resultStrings = results.stream()
                    .map(row -> {
                        Object userId = row.get(0);
                        Object orderCount = row.get(1);
                        Object totalAmount = row.get(2);
                        Object avgAmount = row.get(3);
                        Object lastOrderDate = row.get(4);
                        return String.format("用户ID: %s, 订单数: %s, 总金额: %s, 平均金额: %.2f, 最后订单日期: %s",
                                userId != null ? userId.toString() : "null",
                                orderCount != null ? orderCount.toString() : "null",
                                totalAmount != null ? totalAmount.toString() : "null",
                                avgAmount != null ? (Double) avgAmount : 0.0,
                                lastOrderDate != null ? lastOrderDate.toString() : "null"
                        );
                    })
                    .collect(Collectors.toList());

            return R.ok().put("data", resultStrings);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("复杂数据分析失败: " + e.getMessage());
        }
    }
}