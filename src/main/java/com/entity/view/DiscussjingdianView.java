package com.entity.view;

import com.entity.DiscussjingdianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;


/**
 * 景点评论
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author
 * @email
 * @date 2021-01-07 10:40:53
 */
@TableName("discussjingdian")
public class DiscussjingdianView  extends DiscussjingdianEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public DiscussjingdianView(){
    }

    public DiscussjingdianView(DiscussjingdianEntity discussjingdianEntity){
        try {
            BeanUtils.copyProperties(this, discussjingdianEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
