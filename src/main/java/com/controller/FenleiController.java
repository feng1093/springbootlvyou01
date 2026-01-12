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
import com.entity.FenleiEntity;
import com.entity.view.FenleiView;
import com.service.FenleiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.CommonUtil;
/**
 * 分类Controller
 *后端接口
 */
@RestController
@RequestMapping("/fenlei")
public class FenleiController {

    @Autowired
    private FenleiService fenleiService;



    
    
            /**
         * 后端列表
         */
                    @RequestMapping("/page")
        public R page(@RequestParam Map<String, Object> params, FenleiEntity fenlei, HttpServletRequest request) {
                                    EntityWrapper<FenleiEntity> ew = new EntityWrapper<FenleiEntity>();
            PageUtils page = fenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fenlei), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
         * 前端列表
         */
                @IgnoreAuth
                            @RequestMapping("/list")
        public R list(@RequestParam Map<String, Object> params, FenleiEntity fenlei, HttpServletRequest request) {

         

                                    EntityWrapper<FenleiEntity> ew = new EntityWrapper<FenleiEntity>();
            PageUtils page = fenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fenlei), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
             * 列表
             */
                    @RequestMapping("/lists")
        public R list( FenleiEntity fenlei) {
            EntityWrapper<FenleiEntity> ew = new EntityWrapper<FenleiEntity>();
            ew.allEq(MPUtil.allEQMapPre( fenlei, "fenlei"));
            return R.ok().put("data", fenleiService.selectListView(ew));
        }

        /**
         * 查询
         */
                    @RequestMapping("/query")
        public R query(FenleiEntity fenlei) {
            EntityWrapper< FenleiEntity> ew = new EntityWrapper< FenleiEntity>();
            ew.allEq(MPUtil.allEQMapPre( fenlei, "Fenlei"));
                FenleiView fenleiView = fenleiService.selectView(ew);
            return R.ok("分类").put("data", fenleiView);
        }

        /**
             * 后端详情
             */
                        @IgnoreAuth
                                @RequestMapping("/info/{id}")
        public R info(@PathVariable("id") Long id) {
                FenleiEntity fenlei = fenleiService.selectById(id);
            return R.ok().put("data", fenlei);
        }

        /**
            * 前端详情
            */
                        @IgnoreAuth
                                @RequestMapping("/detail/{id}")
        public R detail(@PathVariable("id") Long id) {
                FenleiEntity fenlei = fenleiService.selectById(id);
                        return R.ok().put("data", fenlei);
        }

        /**
        * 后端保存
        */
                    @RequestMapping("/save")
        public R save(@RequestBody FenleiEntity fenlei, HttpServletRequest request) {
            
        
            fenlei.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(address);
                            fenleiService.insert(fenlei);
            return R.ok();
        }

        /**
            * 前端保存
            */
                    @RequestMapping("/add")
        public R add(@RequestBody FenleiEntity fenlei, HttpServletRequest request) {
                                fenlei.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(yiyuanjianjie);

                fenleiService.insert(fenlei);
            return R.ok();
        }

        /**
          * 修改
          */
                    @RequestMapping("/update")
        public R update(@RequestBody FenleiEntity fenlei, HttpServletRequest request) {
            //ValidatorUtils.validateEntity(zaixianbaoming);
                fenleiService.updateById(fenlei);//全部更新
            return R.ok();
        }

        /**
             * 删除
             */
                    @RequestMapping("/delete")
        public R delete(@RequestBody Long[] ids) {
                fenleiService.deleteBatchIds(Arrays.asList(ids));
            return R.ok();
        }
    

    
    





    
}
