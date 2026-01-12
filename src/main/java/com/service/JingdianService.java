package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JingdianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JingdianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JingdianView;


/**
 * 景点
 */
public interface JingdianService extends IService<JingdianEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<JingdianVO> selectListVO(Wrapper<JingdianEntity> wrapper);

    JingdianVO selectVO(@Param("ew") Wrapper<JingdianEntity> wrapper);

    List<JingdianView> selectListView(Wrapper<JingdianEntity> wrapper);

    JingdianView selectView(@Param("ew") Wrapper<JingdianEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params,Wrapper<JingdianEntity> wrapper);


    Map<String, Double> recommend(Long userId, Integer num);
}

