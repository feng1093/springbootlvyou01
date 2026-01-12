package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 景点
 * 数据库通用操作实体类（普通增删改查）
 */
@TableName("jingdian")
public class JingdianEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public JingdianEntity() {

    }

    public JingdianEntity(T t) {
        try {
            BeanUtils.copyProperties(this, t);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
 /** 主键 */
    private Long id;

 /** 创建时间 */
@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
@DateTimeFormat
    private Timestamp addtime;

 /** 名字 */
    private String mingzi;

 /** 图片 */
    private String tupian;

 /** 分类名称 */
    private String fenleimingcheng;

 /** 介绍 */
    private String jieshao;

 /** 详情 */
    private String xiangqing;

 /** 地址 */
    private String dizhi;

 /** 开放时间 */
    private String kaifangshijian;

 /** 评分 */
    private String pingfen;

 /** 建议游玩时间 */
    private String jianyiyouwanshijian;

 /** 建议季节 */
    private String jianyijijie;

 /** 门票 */
    private String menpiao;

 /** 小贴士 */
    private String xiaotieshi;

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
    public void setMingzi(String mingzi)
    {
        this.mingzi = mingzi;
    }
    public String getMingzi()
    {
        return mingzi;
    }
    public void setTupian(String tupian)
    {
        this.tupian = tupian;
    }
    public String getTupian()
    {
        return tupian;
    }
    public void setFenleimingcheng(String fenleimingcheng)
    {
        this.fenleimingcheng = fenleimingcheng;
    }
    public String getFenleimingcheng()
    {
        return fenleimingcheng;
    }
    public void setJieshao(String jieshao)
    {
        this.jieshao = jieshao;
    }
    public String getJieshao()
    {
        return jieshao;
    }
    public void setXiangqing(String xiangqing)
    {
        this.xiangqing = xiangqing;
    }
    public String getXiangqing()
    {
        return xiangqing;
    }
    public void setDizhi(String dizhi)
    {
        this.dizhi = dizhi;
    }
    public String getDizhi()
    {
        return dizhi;
    }
    public void setKaifangshijian(String kaifangshijian)
    {
        this.kaifangshijian = kaifangshijian;
    }
    public String getKaifangshijian()
    {
        return kaifangshijian;
    }
    public void setPingfen(String pingfen)
    {
        this.pingfen = pingfen;
    }
    public String getPingfen()
    {
        return pingfen;
    }
    public void setJianyiyouwanshijian(String jianyiyouwanshijian)
    {
        this.jianyiyouwanshijian = jianyiyouwanshijian;
    }
    public String getJianyiyouwanshijian()
    {
        return jianyiyouwanshijian;
    }
    public void setJianyijijie(String jianyijijie)
    {
        this.jianyijijie = jianyijijie;
    }
    public String getJianyijijie()
    {
        return jianyijijie;
    }
    public void setMenpiao(String menpiao)
    {
        this.menpiao = menpiao;
    }
    public String getMenpiao()
    {
        return menpiao;
    }
    public void setXiaotieshi(String xiaotieshi)
    {
        this.xiaotieshi = xiaotieshi;
    }
    public String getXiaotieshi()
    {
        return xiaotieshi;
    }

}
