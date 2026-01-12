package com.dao;

import com.entity.JingdianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;

import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JingdianVO;
import com.entity.view.JingdianView;


/**
 * 景点
 *
 * @author
 * @email
 * @date 2021-03-02 11:45:35
 */
public interface JingdianDao extends BaseMapper<JingdianEntity> {

    List<JingdianVO> selectListVO(@Param("ew") Wrapper<JingdianEntity> wrapper);

        JingdianVO selectVO(@Param("ew") Wrapper<JingdianEntity> wrapper);

    List<JingdianView> selectListView(@Param("ew") Wrapper<JingdianEntity> wrapper);

    List<JingdianView> selectListView(Pagination page, @Param("ew") Wrapper<JingdianEntity> wrapper);

        JingdianView selectView(@Param("ew") Wrapper<JingdianEntity> wrapper);
}
