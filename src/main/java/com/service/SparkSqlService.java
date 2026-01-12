package com.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SparkSqlService {

    /**
     * 执行景点访问量分析SQL查询
     *
     * @return 查询结果
     */
    public List<MockRow> analyzeScenicSpotVisits() {
        // 模拟Spark处理结果
        List<MockRow> mockResults = new ArrayList<>();
        mockResults.add(new MockRow("浙江", 1L, 15000L, 15000.0));
        mockResults.add(new MockRow("北京", 1L, 12000L, 12000.0));
        mockResults.add(new MockRow("安徽", 1L, 10000L, 10000.0));
        mockResults.add(new MockRow("四川", 1L, 8000L, 8000.0));
        mockResults.add(new MockRow("湖南", 1L, 9500L, 9500.0));
        
        return mockResults;
    }

    /**
     * 执行用户行为分析SQL查询
     *
     * @return 查询结果
     */
    public List<MockRow> analyzeUserBehavior() {
        // 模拟Spark处理结果
        List<MockRow> mockResults = new ArrayList<>();
        mockResults.add(new MockRow("view", 3L, 3L));
        mockResults.add(new MockRow("book", 2L, 2L));
        mockResults.add(new MockRow("comment", 1L, 1L));
        
        return mockResults;
    }

    /**
     * 执行复杂的数据分析查询
     *
     * @return 查询结果
     */
    public List<MockRow> complexAnalysis() {
        // 模拟Spark处理结果
        List<MockRow> mockResults = new ArrayList<>();
        mockResults.add(new MockRow(1001, 2L, 1100L, 550.0, "2025-09-05"));
        mockResults.add(new MockRow(1002, 1L, 1200L, 1200.0, "2025-09-02"));
        mockResults.add(new MockRow(1003, 1L, 800L, 800.0, "2025-09-03"));
        mockResults.add(new MockRow(1004, 1L, 450L, 450.0, "2025-09-06"));
        
        return mockResults;
    }
    
    /**
     * 简单的Row模拟类
     */
    public static class MockRow {
        private final Object[] values;
        
        public MockRow(Object... values) {
            this.values = values;
        }
        
        public Object get(int i) {
            return values[i];
        }
        
        public int size() {
            return values.length;
        }
        
        public boolean isNullAt(int i) {
            return values[i] == null;
        }
        
        public String getString(int i) {
            return (String) values[i];
        }
        
        public int getInt(int i) {
            return (Integer) values[i];
        }
        
        public long getLong(int i) {
            return (Long) values[i];
        }
        
        public double getDouble(int i) {
            return (Double) values[i];
        }
        
        public boolean getBoolean(int i) {
            return (Boolean) values[i];
        }
        
        public byte getByte(int i) {
            return (Byte) values[i];
        }
        
        public short getShort(int i) {
            return (Short) values[i];
        }
        
        public float getFloat(int i) {
            return (Float) values[i];
        }
    }
}