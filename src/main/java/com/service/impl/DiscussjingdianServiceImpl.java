package com.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussjingdianDao;
import com.entity.DiscussjingdianEntity;
import com.service.DiscussjingdianService;
import com.entity.vo.DiscussjingdianVO;
import com.entity.view.DiscussjingdianView;

@Service("discussjingdianService")
public class DiscussjingdianServiceImpl extends ServiceImpl<DiscussjingdianDao, DiscussjingdianEntity> implements DiscussjingdianService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjingdianEntity> page = this.selectPage(
                new Query<DiscussjingdianEntity>(params).getPage(),
                new EntityWrapper<DiscussjingdianEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjingdianEntity> wrapper) {
        Page<DiscussjingdianView> page = new Query<DiscussjingdianView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }

    @Override
    public List<DiscussjingdianVO> selectListVO(Wrapper<DiscussjingdianEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public DiscussjingdianVO selectVO(Wrapper<DiscussjingdianEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<DiscussjingdianView> selectListView(Wrapper<DiscussjingdianEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public DiscussjingdianView selectView(Wrapper<DiscussjingdianEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }

}
