package com.entity.vo;

import com.entity.YuyuejiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import java.sql.Timestamp;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;


/**
 * 预约记录
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
public class YuyuejiluVO  implements Serializable {
    private static final long serialVersionUID = 1L;
                        /** 主键 */
                    private Long id;

                                /** 创建时间 */
                                                                                                private Timestamp addtime;

                                /** 名称 */
                                                                                                private String mingcheng;

                                /** 预约时间 */
                                                                                                private String yuyueshijian;

                                /** 时间段 */
                                                                                                private String shijianduan;

                                /** 用户id */
                                                                                                private Long userid;

                                                                public void setId(Long id)
            {
                this.id = id;
            }

            public Long getId()
            {
                return id;
            }
                                                        public void setAddtime(Timestamp addtime)
            {
                this.addtime = addtime;
            }

            public Timestamp getAddtime()
            {
                return addtime;
            }
                                                        public void setMingcheng(String mingcheng)
            {
                this.mingcheng = mingcheng;
            }

            public String getMingcheng()
            {
                return mingcheng;
            }
                                                        public void setYuyueshijian(String yuyueshijian)
            {
                this.yuyueshijian = yuyueshijian;
            }

            public String getYuyueshijian()
            {
                return yuyueshijian;
            }
                                                        public void setShijianduan(String shijianduan)
            {
                this.shijianduan = shijianduan;
            }

            public String getShijianduan()
            {
                return shijianduan;
            }
                                                        public void setUserid(Long userid)
            {
                this.userid = userid;
            }

            public Long getUserid()
            {
                return userid;
            }
            
    }
