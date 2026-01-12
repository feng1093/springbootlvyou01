package com.controller;

import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import com.entity.UserEntity;
import com.utils.ValidatorUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
 import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.entity.DiscussjingdianEntity;
import com.entity.view.DiscussjingdianView;
import com.service.DiscussjingdianService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.CommonUtil;
/**
 * 景点评论Controller
 *后端接口
 */
@RestController
@RequestMapping("/discussjingdian")
public class DiscussjingdianController {

    @Autowired
    private DiscussjingdianService discussjingdianService;



    
    
            /**
         * 后端列表
         */
                    @RequestMapping("/page")
        public R page(@RequestParam Map<String, Object> params, DiscussjingdianEntity discussjingdian, HttpServletRequest request) {
                                    EntityWrapper<DiscussjingdianEntity> ew = new EntityWrapper<DiscussjingdianEntity>();
            PageUtils page = discussjingdianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjingdian), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
         * 前端列表
         */
                            @RequestMapping("/list")
        public R list(@RequestParam Map<String, Object> params, DiscussjingdianEntity discussjingdian, HttpServletRequest request) {

         

                                    EntityWrapper<DiscussjingdianEntity> ew = new EntityWrapper<DiscussjingdianEntity>();
            PageUtils page = discussjingdianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjingdian), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
             * 列表
             */
                    @RequestMapping("/lists")
        public R list( DiscussjingdianEntity discussjingdian) {
            EntityWrapper<DiscussjingdianEntity> ew = new EntityWrapper<DiscussjingdianEntity>();
            ew.allEq(MPUtil.allEQMapPre( discussjingdian, "discussjingdian"));
            return R.ok().put("data", discussjingdianService.selectListView(ew));
        }

        /**
         * 查询
         */
                    @RequestMapping("/query")
        public R query(DiscussjingdianEntity discussjingdian) {
            EntityWrapper< DiscussjingdianEntity> ew = new EntityWrapper< DiscussjingdianEntity>();
            ew.allEq(MPUtil.allEQMapPre( discussjingdian, "Discussjingdian"));
                DiscussjingdianView discussjingdianView = discussjingdianService.selectView(ew);
            return R.ok("景点评论").put("data", discussjingdianView);
        }

        /**
             * 后端详情
             */
                                @RequestMapping("/info/{id}")
        public R info(@PathVariable("id") Long id) {
                DiscussjingdianEntity discussjingdian = discussjingdianService.selectById(id);
            return R.ok().put("data", discussjingdian);
        }

        /**
            * 前端详情
            */
                                @RequestMapping("/detail/{id}")
        public R detail(@PathVariable("id") Long id) {
                DiscussjingdianEntity discussjingdian = discussjingdianService.selectById(id);
                        return R.ok().put("data", discussjingdian);
        }

        /**
        * 后端保存
        */
                    @RequestMapping("/save")
        public R save(@RequestBody DiscussjingdianEntity discussjingdian, HttpServletRequest request) {
            
        
            discussjingdian.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(address);
                            discussjingdianService.insert(discussjingdian);
            return R.ok();
        }

        /**
            * 前端保存
            */
                    @RequestMapping("/add")
        public R add(@RequestBody DiscussjingdianEntity discussjingdian, HttpServletRequest request) {
                                discussjingdian.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(yiyuanjianjie);

                discussjingdianService.insert(discussjingdian);
            return R.ok();
        }

        /**
          * 修改
          */
                    @RequestMapping("/update")
        public R update(@RequestBody DiscussjingdianEntity discussjingdian, HttpServletRequest request) {
            //ValidatorUtils.validateEntity(zaixianbaoming);
                discussjingdianService.updateById(discussjingdian);//全部更新
            return R.ok();
        }

        /**
             * 删除
             */
                    @RequestMapping("/delete")
        public R delete(@RequestBody Long[] ids) {
                discussjingdianService.deleteBatchIds(Arrays.asList(ids));
            return R.ok();
        }
    

    
    





    
}
