-- 通知记录表
-- 用于记录所有通知的发送状态、用户接收状态等信息

DROP TABLE IF EXISTS `tongzhijilu`;
CREATE TABLE `tongzhijilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuyuebianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `yishengzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '医生账号',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `tongzhileixing` int(11) DEFAULT NULL COMMENT '通知类型（1-预约成功通知 2-就诊前一天提醒 3-就诊当天提醒 4-就诊前一小时提醒）',
  `tongzhineirong` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '通知内容',
  `jihuafasongshijian` datetime DEFAULT NULL COMMENT '计划发送时间',
  `shijifasongshijian` datetime DEFAULT NULL COMMENT '实际发送时间',
  `fasongzhuangtai` int(11) DEFAULT '0' COMMENT '发送状态（0-待发送 1-发送中 2-发送成功 3-发送失败）',
  `chongshicishu` int(11) DEFAULT '0' COMMENT '重试次数',
  `shibaiyuanyin` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '失败原因',
  `jieshouzhuangtai` int(11) DEFAULT '0' COMMENT '用户接收状态（0-未接收 1-已接收 2-已读）',
  `jieshoushijian` datetime DEFAULT NULL COMMENT '用户接收时间',
  `jiuzhenshijian` datetime DEFAULT NULL COMMENT '就诊时间',
  PRIMARY KEY (`id`),
  KEY `idx_yuyuebianhao` (`yuyuebianhao`),
  KEY `idx_zhanghao` (`zhanghao`),
  KEY `idx_fasongzhuangtai` (`fasongzhuangtai`),
  KEY `idx_jihuafasongshijian` (`jihuafasongshijian`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知记录';

-- 添加菜单权限（管理员后台）
-- 注意：以下INSERT语句需要根据实际的菜单表结构调整
-- 如果使用的是JSON格式存储菜单，请手动在菜单管理中添加

-- 如果是传统的菜单表结构，可以使用类似以下的语句：
-- INSERT INTO `menu` (`addtime`, `menujson`) VALUES 
-- (NOW(), '[...通知记录菜单配置...]');
