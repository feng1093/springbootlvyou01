package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussjingdianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussjingdianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussjingdianView;


/**
 * 景点评论
 */
public interface DiscussjingdianService extends IService<DiscussjingdianEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<DiscussjingdianVO> selectListVO(Wrapper<DiscussjingdianEntity> wrapper);

    DiscussjingdianVO selectVO(@Param("ew") Wrapper<DiscussjingdianEntity> wrapper);

    List<DiscussjingdianView> selectListView(Wrapper<DiscussjingdianEntity> wrapper);

    DiscussjingdianView selectView(@Param("ew") Wrapper<DiscussjingdianEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussjingdianEntity> wrapper);


}

