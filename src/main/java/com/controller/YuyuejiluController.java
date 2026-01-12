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
import com.entity.YuyuejiluEntity;
import com.entity.view.YuyuejiluView;
import com.service.YuyuejiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.CommonUtil;
/**
 * 预约记录Controller
 *后端接口
 */
@RestController
@RequestMapping("/yuyuejilu")
public class YuyuejiluController {

    @Autowired
    private YuyuejiluService yuyuejiluService;



    
    
            /**
         * 后端列表
         */
                    @RequestMapping("/page")
        public R page(@RequestParam Map<String, Object> params, YuyuejiluEntity yuyuejilu, HttpServletRequest request) {
                            if (!request.getSession().getAttribute("role").toString().equals("管理员")) {
                    yuyuejilu.setUserid((Long) request.getSession().getAttribute("userId"));
                }
                                    EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();
            PageUtils page = yuyuejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuejilu), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
         * 前端列表
         */
                            @RequestMapping("/list")
        public R list(@RequestParam Map<String, Object> params, YuyuejiluEntity yuyuejilu, HttpServletRequest request) {

         

                                    EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();
            PageUtils page = yuyuejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuejilu), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
             * 列表
             */
                    @RequestMapping("/lists")
        public R list( YuyuejiluEntity yuyuejilu) {
            EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();
            ew.allEq(MPUtil.allEQMapPre( yuyuejilu, "yuyuejilu"));
            return R.ok().put("data", yuyuejiluService.selectListView(ew));
        }

        /**
         * 查询
         */
                    @RequestMapping("/query")
        public R query(YuyuejiluEntity yuyuejilu) {
            EntityWrapper< YuyuejiluEntity> ew = new EntityWrapper< YuyuejiluEntity>();
            ew.allEq(MPUtil.allEQMapPre( yuyuejilu, "Yuyuejilu"));
                YuyuejiluView yuyuejiluView = yuyuejiluService.selectView(ew);
            return R.ok("预约记录").put("data", yuyuejiluView);
        }

        /**
             * 后端详情
             */
                                @RequestMapping("/info/{id}")
        public R info(@PathVariable("id") Long id) {
                YuyuejiluEntity yuyuejilu = yuyuejiluService.selectById(id);
            return R.ok().put("data", yuyuejilu);
        }

        /**
            * 前端详情
            */
                                @RequestMapping("/detail/{id}")
        public R detail(@PathVariable("id") Long id) {
                YuyuejiluEntity yuyuejilu = yuyuejiluService.selectById(id);
                        return R.ok().put("data", yuyuejilu);
        }

        /**
        * 后端保存
        */
                    @RequestMapping("/save")
        public R save(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request) {
            
        
            yuyuejilu.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(address);
                            yuyuejilu.setUserid((Long) request.getSession().getAttribute("userId"));
                            yuyuejiluService.insert(yuyuejilu);
            return R.ok();
        }

        /**
            * 前端保存
            */
                    @RequestMapping("/add")
        public R add(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request) {
                    
            yuyuejilu.setUserid((Long) request.getSession().getAttribute("userId"));

                        yuyuejilu.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(yiyuanjianjie);

                yuyuejiluService.insert(yuyuejilu);
            return R.ok();
        }

        /**
          * 修改
          */
                    @RequestMapping("/update")
        public R update(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request) {
            //ValidatorUtils.validateEntity(zaixianbaoming);
                yuyuejiluService.updateById(yuyuejilu);//全部更新
            return R.ok();
        }

        /**
             * 删除
             */
                    @RequestMapping("/delete")
        public R delete(@RequestBody Long[] ids) {
                yuyuejiluService.deleteBatchIds(Arrays.asList(ids));
            return R.ok();
        }
    

    
    





    
}
