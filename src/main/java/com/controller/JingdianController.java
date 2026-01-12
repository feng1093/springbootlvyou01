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
import com.entity.JingdianEntity;
import com.entity.view.JingdianView;
import com.service.JingdianService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.CommonUtil;
/**
 * 景点Controller
 *后端接口
 */
@RestController
@RequestMapping("/jingdian")
public class JingdianController {

    @Autowired
    private JingdianService jingdianService;



    
    
            /**
         * 后端列表
         */
                    @RequestMapping("/page")
        public R page(@RequestParam Map<String, Object> params, JingdianEntity jingdian, HttpServletRequest request) {
                                    EntityWrapper<JingdianEntity> ew = new EntityWrapper<JingdianEntity>();
            PageUtils page = jingdianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdian), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
         * 前端列表
         */
                @IgnoreAuth
                            @RequestMapping("/list")
        public R list(@RequestParam Map<String, Object> params, JingdianEntity jingdian, HttpServletRequest request) {

         

                                    EntityWrapper<JingdianEntity> ew = new EntityWrapper<JingdianEntity>();
            PageUtils page = jingdianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdian), params), params));
            request.setAttribute("data", page);
            return R.ok().put("data", page);
        }

        /**
             * 列表
             */
                    @RequestMapping("/lists")
        public R list( JingdianEntity jingdian) {
            EntityWrapper<JingdianEntity> ew = new EntityWrapper<JingdianEntity>();
            ew.allEq(MPUtil.allEQMapPre( jingdian, "jingdian"));
            return R.ok().put("data", jingdianService.selectListView(ew));
        }

        /**
         * 查询
         */
                    @RequestMapping("/query")
        public R query(JingdianEntity jingdian) {
            EntityWrapper< JingdianEntity> ew = new EntityWrapper< JingdianEntity>();
            ew.allEq(MPUtil.allEQMapPre( jingdian, "Jingdian"));
                JingdianView jingdianView = jingdianService.selectView(ew);
            return R.ok("景点").put("data", jingdianView);
        }

        /**
             * 后端详情
             */
                        @IgnoreAuth
                                @RequestMapping("/info/{id}")
        public R info(@PathVariable("id") Long id) {
                JingdianEntity jingdian = jingdianService.selectById(id);
            return R.ok().put("data", jingdian);
        }

        /**
            * 前端详情
            */
                        @IgnoreAuth
                                @RequestMapping("/detail/{id}")
        public R detail(@PathVariable("id") Long id) {
                JingdianEntity jingdian = jingdianService.selectById(id);
                        return R.ok().put("data", jingdian);
        }

        /**
        * 后端保存
        */
                    @RequestMapping("/save")
        public R save(@RequestBody JingdianEntity jingdian, HttpServletRequest request) {
            
        
            jingdian.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(address);
                            jingdianService.insert(jingdian);
            return R.ok();
        }

        /**
            * 前端保存
            */
                    @RequestMapping("/add")
        public R add(@RequestBody JingdianEntity jingdian, HttpServletRequest request) {
                                jingdian.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
            //ValidatorUtils.validateEntity(yiyuanjianjie);

                jingdianService.insert(jingdian);
            return R.ok();
        }

        /**
          * 修改
          */
                    @RequestMapping("/update")
        public R update(@RequestBody JingdianEntity jingdian, HttpServletRequest request) {
            //ValidatorUtils.validateEntity(zaixianbaoming);
                jingdianService.updateById(jingdian);//全部更新
            return R.ok();
        }

        /**
             * 删除
             */
                    @RequestMapping("/delete")
        public R delete(@RequestBody Long[] ids) {
                jingdianService.deleteBatchIds(Arrays.asList(ids));
            return R.ok();
        }
    

            /**
         * 推荐
         * @param userId
         * @param num
         * @return
         */
        @PostMapping("/recommendList")
        public R recommendList(@RequestParam("userId") Long userId, @RequestParam("num") Integer num) {
            Map<String, Double> map = jingdianService.recommend(userId, num);
            List<Map.Entry<String, Double>> entryList = new ArrayList<>(map.entrySet());
            // 使用Collections.sort()对List进行排序
            Collections.sort(entryList, (entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));
            // 提取排序后的键
            List<Long> sortedKeys = new ArrayList<>();
            for (Map.Entry<String, Double> entry : entryList) {
                if(entry.getValue() > 0) {
                    sortedKeys.add(Long.valueOf(entry.getKey()));
                }
            }
            if(sortedKeys.size() > 0) {
                return R.ok().put("data", jingdianService.selectBatchIds(sortedKeys));
            }
            return R.ok().put("data", null);
        }
    
    





    
}
