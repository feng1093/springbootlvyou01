package com.entity.vo;

import com.entity.YonghuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import java.sql.Timestamp;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;


/**
 * 用户
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
public class YonghuVO  implements Serializable {
    private static final long serialVersionUID = 1L;
                        /** 主键 */
                    private Long id;

                                /** 创建时间 */
                                                                                                private Timestamp addtime;

                                /** 账号 */
                                                                                                private String zhanghao;

                                /** 密码 */
                                                                                                private String mima;

                                /** 手机号 */
                                                                                                private String shoujihao;

                                /** 年龄 */
                                                                                                private String nianling;

                                /** 身份证 */
                                                                                                private String shenfenzheng;

                                /** 用户性别 */
                                                                                                private String yonghuxingbie;

                                /** 头像 */
                                                                                                private String touxiang;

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
                                                        public void setZhanghao(String zhanghao)
            {
                this.zhanghao = zhanghao;
            }

            public String getZhanghao()
            {
                return zhanghao;
            }
                                                        public void setMima(String mima)
            {
                this.mima = mima;
            }

            public String getMima()
            {
                return mima;
            }
                                                        public void setShoujihao(String shoujihao)
            {
                this.shoujihao = shoujihao;
            }

            public String getShoujihao()
            {
                return shoujihao;
            }
                                                        public void setNianling(String nianling)
            {
                this.nianling = nianling;
            }

            public String getNianling()
            {
                return nianling;
            }
                                                        public void setShenfenzheng(String shenfenzheng)
            {
                this.shenfenzheng = shenfenzheng;
            }

            public String getShenfenzheng()
            {
                return shenfenzheng;
            }
                                                        public void setYonghuxingbie(String yonghuxingbie)
            {
                this.yonghuxingbie = yonghuxingbie;
            }

            public String getYonghuxingbie()
            {
                return yonghuxingbie;
            }
                                                        public void setTouxiang(String touxiang)
            {
                this.touxiang = touxiang;
            }

            public String getTouxiang()
            {
                return touxiang;
            }
            
    }
