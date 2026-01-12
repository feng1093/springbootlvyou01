DROP TABLE IF EXISTS `news`; CREATE TABLE `news` (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,
`title`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '标题' ,
`introduction`  longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '简介' ,
`picture`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '系统公告图片' ,
`content`  longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '内容' ,
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='系统公告'
ROW_FORMAT=DYNAMIC
;DROP TABLE IF EXISTS `storeup`; CREATE TABLE `storeup` (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,
`userid`  bigint(20) NOT NULL COMMENT '用户id' ,
`refid`  bigint(20) NULL DEFAULT NULL COMMENT '收藏id' ,
`tablename`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名' ,
`name`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏名称' ,
`picture`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏图片' ,
`type`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '类型(1:收藏,21:赞,22:踩)' ,
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='收藏表'
AUTO_INCREMENT=1637562662544
ROW_FORMAT=DYNAMIC
;DROP TABLE IF EXISTS `forum`; CREATE TABLE `forum` (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,
`title`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '帖子标题' ,
`content`  longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '帖子内容' ,
`parentid`  bigint(20) NULL DEFAULT '0' COMMENT '父节点id' ,
`userid`  bigint(20) NOT NULL COMMENT '用户id' ,
`username`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名' ,
`isdone`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态' ,
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='论坛表'
AUTO_INCREMENT=1609987952877
ROW_FORMAT=DYNAMIC
;DROP TABLE IF EXISTS `config`;CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '轮播图名称',
  `value` varchar(100) DEFAULT NULL COMMENT '轮播图地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 COMMENT='轮播图';INSERT INTO `config` VALUES(null,'genImg/1758520199693.png','http://oss.fuqixuan.top/genImg/1758520199693.png'),(null,'genImg/1758520192809.png','http://oss.fuqixuan.top/genImg/1758520192809.png'),(null,'genImg/1758520196523.png','http://oss.fuqixuan.top/genImg/1758520196523.png'),(null,'genImg/1758520196073.png','http://oss.fuqixuan.top/genImg/1758520196073.png'),(null,'genImg/1758520201613.png','http://oss.fuqixuan.top/genImg/1758520201613.png'),(null,'genImg/1758520200936.png','http://oss.fuqixuan.top/genImg/1758520200936.png');DROP TABLE IF EXISTS `token`; CREATE TABLE `token` (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`userid`  bigint(20) NOT NULL COMMENT '用户id' ,
`username`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名' ,
`tablename`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名' ,
`role`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色' ,
`token`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间' ,
`expiratedtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间' ,
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='token表'
AUTO_INCREMENT=11
ROW_FORMAT=DYNAMIC
;
DROP TABLE IF EXISTS `users`; CREATE TABLE `users` (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`username`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名' ,
`password`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码' ,
`role`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '管理员' COMMENT '角色' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间' ,
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='用户表'
AUTO_INCREMENT=2
ROW_FORMAT=DYNAMIC
;
INSERT INTO `users` VALUES ('1', 'admin', 'admin', '管理员', '2025-03-20 10:41:27');DROP TABLE IF EXISTS `yonghu`; CREATE TABLE yonghu( id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',addtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,zhanghao  varchar(200) COMMENT '账号',mima  varchar(200) COMMENT '密码',shoujihao  varchar(200) COMMENT '手机号',nianling  varchar(200) COMMENT '年龄',shenfenzheng  varchar(200) COMMENT '身份证',yonghuxingbie  varchar(200) COMMENT '用户性别',touxiang  varchar(200) COMMENT '头像',PRIMARY KEY  (id))ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8mb4 COLLATE=utf8mb4_general_ci
COMMENT='用户';DROP TABLE IF EXISTS `Discussjingdian`; CREATE TABLE Discussjingdian (
`id`  bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键' ,
`addtime`  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,
`refid`  bigint(20) NOT NULL COMMENT '关联表id' ,
`userid`  bigint(20) NOT NULL COMMENT '用户id' ,
`nickname` varchar(200)   DEFAULT NULL COMMENT '用户名' ,
`content` longtext   COMMENT '评论内容' ,
`reply` longtext  COMMENT '回复内容',
PRIMARY KEY (`id`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='景点评论表'
;
DROP TABLE IF EXISTS `jingdian`; CREATE TABLE jingdian( id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',addtime  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,mingzi  varchar(200) COMMENT '名字',tupian  varchar(200) COMMENT '图片',fenleimingcheng  varchar(200) COMMENT '分类名称',jieshao  longtext COMMENT '介绍',xiangqing  longtext COMMENT '详情',dizhi  varchar(200) COMMENT '地址',kaifangshijian  varchar(200) COMMENT '开放时间',pingfen  varchar(200) COMMENT '评分',jianyiyouwanshijian  varchar(200) COMMENT '建议游玩时间',jianyijijie  varchar(200) COMMENT '建议季节',menpiao  varchar(200) COMMENT '门票',xiaotieshi  varchar(200) COMMENT '小贴士',PRIMARY KEY  (id))ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8mb4 COLLATE=utf8mb4_general_ci
COMMENT='景点';DROP TABLE IF EXISTS `fenlei`; CREATE TABLE fenlei( id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',addtime  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,fenleimingcheng  varchar(200) COMMENT '分类名称',tupian  varchar(200) COMMENT '图片',PRIMARY KEY  (id))ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8mb4 COLLATE=utf8mb4_general_ci
COMMENT='分类';DROP TABLE IF EXISTS `yuyuejilu`; CREATE TABLE yuyuejilu( id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',addtime  timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间' ,mingcheng  varchar(200) COMMENT '名称',yuyueshijian  varchar(200) COMMENT '预约时间',shijianduan  varchar(200) COMMENT '时间段', userid  bigint(20) COMMENT '用户id',PRIMARY KEY  (id))ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8mb4 COLLATE=utf8mb4_general_ci
COMMENT='预约记录';

INSERT INTO `news` (`addtime`, `title`, `introduction`, `picture`, `content`) VALUES 
('2025-09-22 09:15:23', '国庆节景区开放时间调整通知', '为迎接国庆假期，本景区将调整开放时间，请游客合理安排行程。', 'http://localhost:8080/springbootlvyou01/upload/公告_31.png', '尊敬的游客：为更好地服务广大游客，本景区在国庆期间（10月1日至10月7日）将延长开放时间，具体调整为早上7:30至晚上20:00。请提前预约购票，祝您游玩愉快！'),
('2025-09-22 14:30:45', '新景点"云海观景台"正式对外开放', '景区最新打造的云海观景台将于本周六正式对游客开放，欢迎前来体验。', 'http://localhost:8080/springbootlvyou01/upload/公告_22.png', '经过半年精心打造，位于山顶的云海观景台现已完工。该观景台采用全玻璃设计，可360度俯瞰整个山脉云海奇观，每日限流2000人，需提前预约。'),
('2025-09-22 11:05:18', '景区冬季维护闭园公告', '为确保游客安全，景区将于11月1日起进行冬季设施维护，暂停对外开放。', 'http://localhost:8080/springbootlvyou01/upload/公告_21.png', '因冬季雨雪天气影响，为保障游客安全和设施维护，本景区决定自2025年11月1日至2026年3月31日期间闭园进行全面维护，预计2026年4月1日重新开放。'),
('2025-09-22 16:40:32', '电子导游系统升级完成通知', '景区电子导游系统已完成全面升级，新增多语言服务和AR实景导航功能。', 'http://localhost:8080/springbootlvyou01/upload/公告_25.png', '本次升级后的电子导游系统支持中、英、日、韩四种语言，新增AR实景导航和历史场景重现功能，游客可在服务中心租借设备，押金200元。'),
('2025-09-22 10:20:57', '景区荣获"五星级旅游景区"称号', '本景区正式通过国家旅游局评审，荣获五星级旅游景区荣誉称号。', 'http://localhost:8080/springbootlvyou01/upload/公告_16.png', '经过专家组的严格评审，本景区在服务质量、环境质量、景观质量等方面均达到五星级标准，特此向广大游客报喜！我们将继续提升服务质量，为您提供更好的旅游体验。');
INSERT INTO `storeup` (`userid`, `refid`, `tablename`, `name`, `picture`, `type`) VALUES 
(1, 101, 'goods', 'Apple iPhone 15 Pro Max 256GB', '/upload/images/20250922/iphone15_pro_max.jpg', '1'),
(2, 205, 'news', '2025年人工智能发展趋势分析', '/upload/images/20250922/ai_trends.jpg', '1'),
(3, 302, 'video', 'Python数据分析实战教程', '/upload/images/20250922/python_tutorial.jpg', '21'),
(1, 156, 'book', '深入理解计算机系统', '/upload/images/20250922/computer_systems.jpg', '1'),
(4, 418, 'course', '2025年Web前端开发高级课程', '/upload/images/20250922/frontend_course.jpg', '22');
INSERT INTO `forum` (`addtime`, `title`, `content`, `parentid`, `userid`, `username`, `isdone`) VALUES
('2025-09-22 08:15:23', '请问北京有哪些值得推荐的旅游景点？', '计划下个月去北京旅游，想请教一下大家，除了故宫、长城这些知名景点外，还有哪些不太出名但很值得一去的地方？希望能得到一些本地人的建议，谢谢！', 0, 1, '旅行爱好者', '开放'),
('2025-09-22 10:30:45', '分享我在云南大理的旅行经历', '刚刚从大理回来，真的太美了！洱海边的骑行体验绝佳，苍山的云雾宛如仙境。推荐大家一定要去双廊古镇住几天，感受慢生活。下面分享一些照片和详细攻略...', 0, 2, '背包客小张', '已解决'),
('2025-09-22 11:45:12', 'RE:请问北京有哪些值得推荐的旅游景点？', '推荐你去颐和园后面的苏州街，人少景美，很有江南韵味。还有慕田峪长城比八达岭人少很多，体验更好。晚上可以去南锣鼓巷附近的小胡同转转，很有老北京味道。', 1, 3, '北京老炮儿', '开放'),
('2025-09-22 14:20:33', '求推荐适合带老人孩子去的海滨城市', '想带家里老人和5岁孩子去海边度假，希望找一个沙滩平缓、配套设施完善、医疗方便的城市。大家有什么推荐吗？最好是国内的目的地。', 0, 4, '家庭旅行者', '开放'),
('2025-09-22 16:55:47', 'RE:求推荐适合带老人孩子去的海滨城市', '强烈推荐青岛！沙滩很平缓，适合孩子玩水。医疗条件很好，有很多三甲医院。八大关景区树荫多，老人散步很舒服。海鲜也很新鲜，适合全家人的口味。', 4, 5, '海滨达人', '已解决');
INSERT INTO `config` (`name`, `value`) VALUES
('首页主推景点', 'http://localhost:8080/springbootlvyou01/upload/轮播图_12.png'),
('热门旅游目的地', 'http://localhost:8080/springbootlvyou01/upload/轮播图_19.png'),
('特价优惠活动', 'http://localhost:8080/springbootlvyou01/upload/轮播图_5.png'),
('精品旅游路线', 'http://localhost:8080/springbootlvyou01/upload/轮播图_16.png'),
('会员专属推荐', 'http://localhost:8080/springbootlvyou01/upload/轮播图_26.png');
INSERT INTO `token` (`userid`, `username`, `tablename`, `role`, `token`, `addtime`, `expiratedtime`) VALUES 
(1, '张伟', 'yonghu', '用户', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6IuW8oOS4iSIsImV4cCI6MTcyNzA0ODAwMH0', '2025-09-22 08:30:45', '2025-09-22 10:30:45'),
(2, '李娜', 'yonghu', '用户', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6IuadjumakCIsImV4cCI6MTcyNzA1MTYwMH0', '2025-09-22 09:15:22', '2025-09-22 11:15:22'),
(3, '王磊', 'yonghu', '管理员', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6IuS6rOS6rCIsImV4cCI6MTcyNzA1NTIwMH0', '2025-09-22 10:05:18', '2025-09-22 14:05:18'),
(4, '刘洋', 'yonghu', '用户', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6IuadjumakCIsImV4cCI6MTcyNzA1ODgwMH0', '2025-09-22 11:20:33', '2025-09-22 13:20:33'),
(5, '陈静', 'yonghu', '编辑', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6IumYsuW3nSIsImV4cCI6MTcyNzA2MjQwMH0', '2025-09-22 13:45:57', '2025-09-22 15:45:57');
INSERT INTO `users` (`username`, `password`, `role`, `addtime`) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '超级管理员', '2025-09-22 09:15:23'),
('zhangsan', '25d55ad283aa400af464c76d713c07ad', '运营专员', '2025-09-22 10:30:45'),
('lisi', 'e99a18c428cb38d5f260853678922e03', '内容编辑', '2025-09-22 11:45:12'),
('wangwu', '5f4dcc3b5aa765d61d8327deb882cf99', '数据分析师', '2025-09-22 14:20:38'),
('zhaoliu', '96e79218965eb72c92a549dd5a330112', '客服主管', '2025-09-22 16:55:07');
INSERT INTO yonghu (zhanghao, mima, shoujihao, nianling, shenfenzheng, yonghuxingbie, touxiang, addtime) VALUES 
('zhangsan', 'e10adc3949ba59abbe56e057f20f883e', '13800138000', '28', '110105199501012345', '男', 'http://localhost:8080/springbootlvyou01/upload/头像_20.png', '2025-09-22 10:15:30'),
('lisi', 'e10adc3949ba59abbe56e057f20f883e', '13900139000', '32', '110106199301015678', '男', 'http://localhost:8080/springbootlvyou01/upload/头像_19.png', '2025-09-22 11:20:25'),
('wangwu', 'e10adc3949ba59abbe56e057f20f883e', '13700137000', '25', '110107199801013579', '女', 'http://localhost:8080/springbootlvyou01/upload/头像_1.png', '2025-09-22 14:35:40'),
('zhaoliu', 'e10adc3949ba59abbe56e057f20f883e', '13600136000', '35', '110108198901014682', '女', 'http://localhost:8080/springbootlvyou01/upload/头像_6.png', '2025-09-22 16:45:15'),
('sunqi', 'e10adc3949ba59abbe56e057f20f883e', '13500135000', '29', '110109199601017893', '男', 'http://localhost:8080/springbootlvyou01/upload/头像_30.png', '2025-09-22 09:05:50');
INSERT INTO Discussjingdian (addtime, refid, userid, nickname, content, reply) VALUES 
('2025-09-22 08:15:23', 1, 101, '旅行爱好者小王', '这个景点非常漂亮，尤其是日出时的云海景观，让人流连忘返！', '感谢您的分享，我们也很喜欢这里的日出景观！'),
('2025-09-22 10:30:45', 1, 102, '摄影达人老李', '作为摄影师，我觉得这里的取景角度非常多，特别是山顶的观景台，拍出来的照片效果很棒！', '您的摄影作品给我们景点增色不少，欢迎常来创作！'),
('2025-09-22 12:45:12', 2, 103, '家庭游客张妈妈', '带孩子来玩得很开心，景区设施很完善，就是周末人稍微多了点。', '谢谢您的反馈，我们会考虑在周末增加更多服务人员来提升体验。'),
('2025-09-22 14:20:33', 3, 104, '户外探险者刘', '徒步路线设计得很合理，沿途的风景变化丰富，适合各个年龄段的游客。', '很高兴您喜欢我们的徒步路线，我们一直在努力优化游览体验。'),
('2025-09-22 16:55:08', 2, 105, '文化爱好者陈老师', '景点的历史文化内涵很丰富，导游讲解也很专业，学到了很多知识。', '谢谢您的认可，我们的导游团队都是经过专业培训的，希望能为游客提供更好的服务。');
INSERT INTO fenlei (fenleimingcheng, tupian) VALUES
('自然风光', 'http://localhost:8080/springbootlvyou01/upload/头像_20.png'),
('城市探索', 'http://localhost:8080/springbootlvyou01/upload/头像_19.png'),
('美食文化', 'http://localhost:8080/springbootlvyou01/upload/头像_1.png'),
('历史遗迹', 'http://localhost:8080/springbootlvyou01/upload/头像_6.png'),
('冒险活动', 'http://localhost:8080/springbootlvyou01/upload/头像_30.png');
