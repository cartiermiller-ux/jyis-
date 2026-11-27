-- MySQL dump 10.13  Distrib 5.7.26, for Win64 (x86_64)
--
-- Host: localhost    Database: ymkuzhan_com
-- ------------------------------------------------------
-- Server version	5.7.26

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `avatar` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `enable` int(11) DEFAULT NULL,
  `last_login_ip` varchar(255) DEFAULT NULL,
  `last_login_time` datetime DEFAULT NULL,
  `mobile_phone` varchar(255) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `qq` varchar(255) DEFAULT NULL,
  `real_name` varchar(255) DEFAULT NULL,
  `role_id` bigint(20) NOT NULL,
  `status` int(11) DEFAULT NULL,
  `username` varchar(255) NOT NULL,
  `department_id` bigint(20) DEFAULT NULL,
  `permission` varchar(1000) DEFAULT NULL,
  `token` varchar(255) DEFAULT NULL,
  `google_key` varchar(100) DEFAULT NULL,
  `remark` varchar(80) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `UK_gfn44sntic2k93auag97juyij` (`username`) USING BTREE,
  KEY `FKibjnyhe6m46qfkc6vgbir1ucq` (`department_id`) USING BTREE,
  CONSTRAINT `admin_ibfk_1` FOREIGN KEY (`department_id`) REFERENCES `department` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES (1,'','admin',0,NULL,'2024-10-10 22:07:10','18888888888','E10ADC3949BA59ABBE56E057F20F883E','000000','Admin',1,0,'admin',1,NULL,'U4YyU6K2ZxyCqm6qxejvvKusD3h9fMPP','','拥有最高权限','2023-01-01 03:04:47');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin_access_log`
--

DROP TABLE IF EXISTS `admin_access_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin_access_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `access_ip` varchar(255) DEFAULT NULL,
  `access_method` varchar(255) DEFAULT NULL,
  `access_time` datetime DEFAULT NULL,
  `admin_id` bigint(20) DEFAULT NULL,
  `module` int(11) DEFAULT NULL,
  `operation` varchar(255) DEFAULT NULL,
  `uri` varchar(255) DEFAULT NULL,
  `account` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_access_log`
--

LOCK TABLES `admin_access_log` WRITE;
/*!40000 ALTER TABLE `admin_access_log` DISABLE KEYS */;
INSERT INTO `admin_access_log` VALUES (1,'127.0.0.1','POST','2026-09-14 08:39:00',NULL,NULL,'分页查找会员列表','/member/memberPage',NULL),(2,'127.0.0.1','POST','2026-09-14 08:39:17',NULL,NULL,'','/member/member-application/page-query',NULL),(3,'127.0.0.1','POST','2026-09-14 08:39:19',NULL,NULL,'','/fundWalletPage',NULL),(4,'127.0.0.1','POST','2026-09-14 08:39:25',NULL,NULL,'','/message/page',NULL),(5,'127.0.0.1','POST','2026-09-14 08:39:26',NULL,NULL,'','/memberLoginLog/page',NULL),(6,'127.0.0.1','POST','2026-09-14 08:39:35',NULL,NULL,'分页查找操作日志','/system/op-log/page-query',NULL);
/*!40000 ALTER TABLE `admin_access_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin_permission`
--

DROP TABLE IF EXISTS `admin_permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin_permission` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `parent_id` bigint(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=208 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_permission`
--

LOCK TABLES `admin_permission` WRITE;
/*!40000 ALTER TABLE `admin_permission` DISABLE KEYS */;
INSERT INTO `admin_permission` VALUES (2,'角色管理','system:role:all',8,0,'角色管理'),(3,'用户管理','system:employee:page-query',8,0,'用户管理'),(4,'部门管理','system:department:all',8,0,'部门管理'),(5,'理财产品','newfinancial:product:page-query',7,0,'站点管理'),(6,'菜单管理','system:role:permission:all',8,0,'菜单管理'),(7,'理财模块','system:department:all',0,20,'系统日志'),(8,'系统管理','system-------',0,13,'系统管理'),(9,'广告管理','cms:system-advertise:page-query',18,0,'广告管理'),(10,'帮助管理','cms:system-help:page-query',18,0,'帮助管理'),(11,'会员管理','member--------',0,1,'会员管理'),(12,'会员管理','member:page-query',11,0,'会员管理'),(13,'实名管理','member:member-application:page-query',11,0,'实名管理'),(14,'会员监控','member--------',11,0,'会员监控'),(18,'内容管理','cms-------',0,10,'内容管理'),(19,'交易明细','finance:member-transaction:page-query',93,0,'交易记录'),(20,'提现管理','finance:withdraw-record:page-query',93,0,'提现管理'),(23,'币种管理','system:coin:page-query',8,0,'币币币种管理'),(26,'公告管理','cms:notice',18,0,'公告管理'),(27,'创建修改角色','system:role:merge',8,0,'创建修改角色'),(28,'更改角色权限','system:role:permission:update',8,0,'更改角色权限'),(29,'角色拥有权限','system:role:permission',8,0,'角色拥有权限'),(30,'全部权限树','system:role:permission:all',8,0,'全部权限树'),(31,'创建更改后台用户','system:employee:merge',8,0,'创建更改后台用户'),(32,'后台用户详情','system:employee:detail',8,0,'后台用户详情'),(33,'站点信息修改','system:website-information:alter',8,0,'站点信息修改'),(34,'系统日志详情','system:access-log:detail',8,0,'系统日志详情'),(35,'创建系统广告','cms:system-advertise:create',18,0,'创建系统广告'),(36,'所有系统广告','cms:system-advertise:all',18,0,'所有系统广告'),(37,'系统广告详情','cms:system-advertise:detail',18,0,'系统广告详情'),(38,'更新系统广告','cms:system-advertise:update',18,0,'更新系统广告'),(39,'删除系统广告','cms:system-advertise:deletes',18,0,'删除系统广告'),(40,'导出广告excel','cms:system-advertise:out-excel',18,0,'导出广告excel'),(41,'创建系统帮助','cms:system-help:create',18,0,'创建系统帮助'),(42,'系统帮助详情','cms:system-help:detail',18,0,'系统帮助详情'),(43,'更新系统帮助','cms:system-help:update',18,0,'更新系统帮助'),(44,'删除系统帮助','cms:system-help:deletes',18,0,'删除系统帮助'),(45,'导出系统帮助excel','cms:system-help:out-excel',18,0,'导出系统帮助excel'),(46,'会员详情','member:detail',11,0,'会员详情'),(47,'会员删除','member:delete',11,0,'会员删除'),(48,'会员更新','member:update',11,0,'会员更新'),(49,'认证商家审核','member:audit-business',66,0,'认证商家审核'),(50,'导出会员excel','member:out-excel',11,0,'导出会员excel'),(51,'实名信息详情','member:member-application:detail',11,0,'实名信息详情'),(52,'实名审核通过','member:member-application:pass',11,0,'实名审核通过'),(53,'实名审核不通过','member:member-application:no-pass',11,0,'实名审核不通过'),(54,'交易记录详情','finance:member-transaction:detail',93,0,'交易记录详情'),(55,'导出交易记录excel','finance:member-transaction:out-excel',93,0,'导出交易记录excel'),(56,'提现记录详情','finance:withdraw-record:detail',93,0,'提现记录详情'),(57,'提现记录一键审核通过','finance:withdraw-record:audit-pass',93,0,'提现记录一键审核通过'),(58,'提现记录一键审核不通过','finance:withdraw-record:audit-no-pass',93,0,'提现记录一键审核不通过'),(59,'批量打款','finance:withdraw-record:remittance',93,0,'批量打款'),(60,'币币管理','exchange-------',0,3,'币币管理父菜单'),(61,'币币交易订单详情','exchange:exchange-order:detail',60,0,'币币交易订单详情'),(62,'订单管理','exchange:exchange-order:page-query',60,0,'币币交易订单'),(63,'导出币币交易订单excel','exchange:exchange-order:out-excel',60,0,'导出币币交易订单excel'),(64,'币种管理','exchange:exchange-coin:page-query',60,0,'币种管理'),(65,'币币交易对详情','exchange:exchange-coin:detail',60,0,'币币交易对详情'),(66,'OTC管理','otc-------',0,5,'法币OTC'),(67,'后台广告详情','otc:advertise:detail',66,0,'后台广告详情'),(68,'关闭后台广告','otc:advertise:turnoff',66,0,'关闭后台广告'),(69,'后台广告状态修改','otc:advertise:alter-status',66,0,'后台广告状态修改'),(70,'后台广告','otc:advertise:page-query',66,0,'后台广告'),(71,'后台广告导出excel','otc:advertise:out-excel',66,0,'后台广告导出excel'),(72,'后台申诉','otc:appeal:page-query',66,0,'后台申诉'),(73,'申诉详情','otc:appeal:detail',66,0,'申诉详情'),(74,'申诉处理','otc:appeal:audit',66,0,'申诉处理'),(75,'法币交易订单详情','otc:order:detail',66,0,'法币交易订单详情'),(76,'法币交易订单状态修改','otc:order:alert-status',66,0,'法币交易订单状态修改'),(77,'订单管理','otc:order:page-query',66,0,'法币交易订单'),(78,'导出法币交易订单excel','otc:order:out-excel',66,0,'导出法币交易订单excel'),(79,'创建otc币种','otc:otc-coin:create',66,0,'创建otc币种'),(80,'otc币种详情','otc:otc-coin:detail',66,0,'otc币种详情'),(81,'otc币种更新','otc:otc-coin:update',66,0,'otc币种更新'),(82,'otc币种交易率修改','otc:otc-coin:alter-jy-rate',66,0,'otc币种交易率修改'),(83,'币种管理','otc:otc-coin:page-query',66,0,'法币币种管理'),(84,'导出otc币种excel','otc:otc-coin:out-excel',66,0,'导出otc币种excel'),(85,'创建后台货币','system:coin:create',8,0,'创建后台货币'),(86,'部门详情','system:department:detail',8,0,'部门详情'),(87,'查询新增用户曲线','system:statistics:member-statistics',8,0,'查询新增用户曲线'),(88,'委托量曲线','system:statistics:delegation-statistics',8,0,'委托量曲线'),(89,'法币交易订单量曲线','system:statistics:order-statistics',8,0,'法币交易订单量曲线'),(90,'otc_order统计','system:statistics:dashboard',8,0,'otc_order统计'),(91,'余额管理','member:member-wallet:balance',11,0,'余额管理'),(92,'充值管理','finance:member-transaction:page-query:recharge',93,0,'充值管理'),(93,'财务管理','finance-------',0,7,'财务管理'),(94,'提币审核','finance:member-transaction:page-query:check',93,0,'提现客服审核'),(95,'手续费管理','finance:member-transaction:page-query:fee',93,0,'手续费管理'),(96,'创建公告','system:announcement:create',8,0,'创建公告'),(97,'分页查询公告','system:announcement:page-query',8,0,'分页查询公告'),(98,'删除公告','system:announcement:deletes',8,0,'删除公告'),(99,'公告详情','system:announcement:detail',8,0,'公告详情'),(100,'更新公告','system:announcement:update',8,0,'更新公告'),(101,'关闭公告','system:announcement:turn-off',8,0,'关闭公告'),(102,'打开公告','system:announcement:turn-on',8,0,'打开公告'),(103,'币币设置','exchange:set',60,0,'币币设置'),(104,'放币处理','otc:appeal:release-coin',66,0,'放币处理'),(105,'取消订单','otc:appeal:cancel-order',66,0,'取消订单'),(106,'创建修改部门','system:department:merge',8,0,'创建修改部门'),(107,'删除exchangeCoin','exchange:exchange-coin:deletes',60,0,'删除exchangeCoin'),(108,'删除otcCoin','otc:otc-coin:deletes',66,0,'删除otcCoin'),(109,'删除部门','system:department:deletes',8,0,'删除部门'),(110,'增加/修改权限','system:permission:merge',8,0,'增加权限'),(111,'权限管理','system:permission:page-query',8,0,'分页查询权限'),(112,'权限详情','system:permission:details',8,0,'权限详情'),(113,'权限删除','system:permission:deletes',8,0,'权限删除'),(114,'添加交易流水号','finance:withdraw-record:add-transaction-number',93,0,'财务提现转账成功添加流水号'),(115,'人工充值','member:member-wallet:recharge',11,0,'人工充值'),(116,'首页订单数','otc:order:get-order-num',66,0,'首页订单数'),(117,'投票管理','system:vote:merge',8,0,'新增/修改投票'),(118,'分页查询','system:vote:page-query',8,0,'分页查询'),(119,'admin更改密码','system:employee:update-password',8,0,'admin更改密码'),(120,'系统公告置顶','cms:system-help:top',18,0,'系统公告置顶'),(121,'系统广告置顶','cms:system-advertise:top',18,0,'系统广告置顶'),(122,'公告置顶','system:announcement:top',8,0,'公告置顶'),(123,'转账地址','system:transfer-address:page-query',8,0,'转账地址管理    拍币网独有'),(124,'新增/修改转账地址','system:transfer-address:merge',8,0,'新增/修改转账地址  拍币网独有'),(125,'转账地址详情','system:transfer-address:detail',8,0,'转账地址详情  拍币网独有'),(126,'批量删除转账地址','system:transfer-address:deletes',8,0,'批量删除转账地址   拍币网独有'),(128,'分红管理','system:dividend:page-query',8,0,'分红管理分页查询'),(129,'开始分红','system:dividend:start',8,0,'开始分红'),(130,'分红手续费','system:dividend:fee-query',8,0,'分红手续费'),(131,'充币记录','finance:member-deposit:page-query',93,0,'区块链钱包充币记录'),(132,'人工转账','system:coin:transfer',60,0,'热钱包转账至冷钱包'),(133,'转入明细','system:coin:hot-transfer-record:page-query',8,0,'热钱包转入冷钱包记录'),(134,'实名认证配置修改','system:member-application-config:merge',8,0,'实名认证配置修改'),(135,'实名认证配置详情','system:member-application-config:detail',8,0,'实名认证配置详情'),(136,'禁用/解禁发布广告','member:alter-publish-advertisement-status',11,0,'禁用/解禁发布广告 1表示正常'),(137,'禁用/解禁会员账号','member:alter-status',11,0,'禁用/解禁会员账号 0表示正常'),(138,'推荐会员','promotion:member:page-query',143,0,'推荐会员分页'),(139,'删除用户','system:employee:deletes',8,0,'批量删除用户'),(140,'充值管理','legal-wallet-recharge',66,0,'充值管理分页'),(141,'提币管理','legal-wallet-withdraw',66,0,'提币管理查询分页'),(142,'是否禁止交易','member:alter-transaction-status',11,0,'是否禁止交易  1表示正常'),(143,'推荐返佣','promotion-------',0,11,'推荐返佣'),(144,'新增/修改推荐返佣配置','promotion:reward:merge',143,0,'新增/修改推荐返佣配置'),(145,'重置会员钱包地址','member:member-wallet:reset-address',11,0,'重置会员钱包地址'),(146,'佣金参数','promotion:reward:page-query',143,0,'佣金参数'),(147,'系统信息维护','system:data-dictionary',8,0,'系统信息管理'),(148,'数据字典添加','system:data-dictionary:create',8,0,'数据字典添加'),(149,'数据字典修改','system:data-dictionary:update',8,0,'数据字典修改'),(150,'限时购订单列表','activity:order:page-query',162,0,'限时购订单列表'),(151,'添加版本信息','system:app-revision:create',8,0,'添加版本信息'),(152,'更新版本信息','system:app-revision:update',8,0,'更新版本信息'),(153,'版本信息详情','system:app-revision:details',8,0,'版本信息详情'),(154,'推荐会员导出','promotion:member:out-excel',143,0,'推荐会员导出'),(155,'推荐会员明细','promotion:member:details',143,0,'推荐会员明细'),(156,'测试权限','测试名称',18,0,'描述'),(158,'取消委托','exchange:exchange-order:cancel',18,0,'取消委托订单'),(159,'法币交易明细','finance:otc:order:page-query',93,0,'法币交易明细'),(160,'提币明细','finance:withdraw-record:page-query:success',93,0,'提币明细'),(161,'保证金管理','business-auth:manager',93,0,'保证金管理'),(162,'限时购管理','activity-------',0,9,'活动管理'),(164,'签到新增','activity:sign:post',162,0,'签到新增'),(165,'签到修改','activity:sign:put',162,0,'签到修改'),(167,'签到管理','activity:sign:page-query',162,0,'签到分页'),(168,'签到详情','activity:sign:id:get',162,0,'签到详情'),(169,'签到提前关闭','activity:sign:id:early-closing',162,0,'签到提前关闭'),(170,'签到记录','activity:member-sign-record:page-query',162,0,'签到记录'),(171,'财务统计','finance:statistics:turnover',93,0,'成交量/成交额统计'),(172,'手续费合计','finance:statistics:fee',93,0,'手续费合计'),(173,'锁定钱包','member:member-wallet:lock-wallet',11,0,'锁定钱包'),(174,'解锁钱包','member:member-wallet:unlock-wallet',11,0,'解锁钱包'),(176,'角色删除','system:role:deletes',8,0,'角色删除'),(177,'保证金管理','business:auth:deposit',0,12,'保证金管理'),(178,'查询保证金策略','business:auth:deposit:page',177,0,'查询保证金策略'),(179,'创建保证金策略','business:auth:deposit:create',177,0,'创建保证金策略'),(180,'修改保证金策略','business:auth:deposit:update',177,0,'修改保证金策略'),(181,'退保审核','business:cancel-apply:check',66,0,'退保审核'),(182,'退保管理','business:cancel-apply:page-query',66,0,'退保申请记录'),(183,'退保用户详情','business:cancel-apply:detail',66,0,'退保用户详情'),(184,'认证商家','business-auth:apply:page-query',66,0,'认证商家'),(185,'佣金参数详情','promotion:reward:detail',143,0,'佣金参数详情'),(186,'认证商家详情','business-auth:apply:detail',66,0,'认证商家详情'),(187,'币种详情','system:coin:detail',8,0,'系统管理下币种详情'),(188,'添加交易对','exchange:exchange-coin:merge',60,0,'添加交易对'),(189,'修改交易对','exchange:exchange-coin:alter-rate',60,0,'修改交易对'),(190,'更新后台货币','system:coin:update',8,0,'系统管理下更新后台货币'),(191,'添加用户钱包记录','system:coin:newwallet',8,0,'系统管理下添加用户钱包记录'),(192,'启动交易引擎','exchange:exchange-coin:start-trader',60,0,'启动交易引擎'),(193,'停止交易引擎','exchange:exchange-coin:stop-trader',60,0,'停止交易引擎'),(194,'撤销某交易对委托','exchange:exchange-coin:cancel-all-order',60,0,'撤销某交易对所有委托单'),(195,'查看交易对盘面','exchange:exchange-coin:exchange-overview',60,0,'查看交易对盘面'),(196,'活动列表','activity:activity:page-query',162,0,'活动列表'),(197,'添加活动','activity:activity:add',162,0,'添加活动'),(198,'修改活动','activity:activity:modify',162,0,'修改活动'),(199,'活动详情','activity:activity:detail',162,0,'查看活动详情'),(200,'理财管理','newfinancial:product:page-query',0,0,'理财管理'),(201,'活动参与详情','activity:activity:orderlist',162,0,'活动参与详情列表'),(202,'派发活动币','activity:activity:distribute',162,0,''),(203,'CTC管理','ctc---------',0,6,'法币C2C'),(204,'订单列表','ctc:order:page-query',203,0,'用户买入卖出列表'),(205,'订单详情','ctc:order:order-detail',203,0,'订单详情'),(206,'标记付款','ctc:order:pay-order',203,0,'标记付款'),(207,'完成放币','ctc:order:complete-order',203,0,'完成放币');
/*!40000 ALTER TABLE `admin_permission` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin_role`
--

DROP TABLE IF EXISTS `admin_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `role` varchar(255) NOT NULL,
  `update_time` datetime DEFAULT NULL,
  `update_by` varchar(100) DEFAULT '0',
  `permission` text,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=67 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_role`
--

LOCK TABLES `admin_role` WRITE;
/*!40000 ALTER TABLE `admin_role` DISABLE KEYS */;
INSERT INTO `admin_role` VALUES (1,'系统管理员','超级管理员','2023-01-10 03:31:17','root','4000,4001,4002,4003,4004,4005'),(61,'外部','客服','2023-01-10 03:31:21','root','8000,8001,8002,8003,8004,8005,8006,8007,8008,8009,8010,8011,8012,8013,8014,8015,9000,9001,9002,9003,9004,9005'),(64,'','演示0','2023-01-10 03:31:24','root','1005,1006,1105,1006,2900,1006,5001,5002,5003'),(65,'运营总监','test','2023-01-10 03:31:27','root','1002,1003,1004,1005,1006,1105,1006,2900,1006,3000,3001,3002,3003,3004,3005,4000,4001,4002,4003,4004,4005,5000,5001,5002,5003,5004,5005,6000,6001,6002,6003,6004,6005,7000,7001,7002,7003,7004,7005,8000,8001,8002,8003,8004,8005,8006,8007,8008,8009,8010,8011,8012,8013,8014,8015,9000,9001,9002,9003,9004,9005'),(66,NULL,'AA',NULL,NULL,NULL);
/*!40000 ALTER TABLE `admin_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin_role_permission`
--

DROP TABLE IF EXISTS `admin_role_permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin_role_permission` (
  `role_id` bigint(20) NOT NULL,
  `rule_id` bigint(20) NOT NULL,
  UNIQUE KEY `UKplesprlvm1sob8nl9yc5rgh3m` (`role_id`,`rule_id`) USING BTREE,
  KEY `FK52rddd3qje4p49iubt08gplb5` (`role_id`) USING BTREE,
  KEY `FKqf3fhgl5mjqqb0jeupx7yafh0` (`rule_id`) USING BTREE,
  CONSTRAINT `admin_role_permission_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `admin_role` (`id`),
  CONSTRAINT `admin_role_permission_ibfk_2` FOREIGN KEY (`rule_id`) REFERENCES `admin_permission` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_role_permission`
--

LOCK TABLES `admin_role_permission` WRITE;
/*!40000 ALTER TABLE `admin_role_permission` DISABLE KEYS */;
INSERT INTO `admin_role_permission` VALUES (1,8),(1,11),(1,12),(1,13),(1,66),(1,90),(1,116),(1,150),(1,162),(1,164),(1,165),(1,167),(1,168),(1,169),(1,170),(1,196),(1,197),(1,198),(1,199),(1,201),(1,202),(1,214),(1,215),(1,216),(1,217),(1,218),(1,254),(1,257),(1,258),(1,259),(1,262),(1,263),(1,268),(1,269),(1,270),(1,271),(1,278),(61,8),(61,9),(61,10),(61,11),(61,12),(61,13),(61,14),(61,18),(61,26),(61,35),(61,36),(61,37),(61,38),(61,39),(61,40),(61,41),(61,42),(61,43),(61,44),(61,45),(61,46),(61,47),(61,51),(61,52),(61,53),(61,66),(61,90),(61,116),(61,120),(61,121),(61,137),(61,142),(61,156),(61,158),(61,262),(64,7),(64,8),(64,9),(64,10),(64,11),(64,12),(64,13),(64,14),(64,18),(64,19),(64,20),(64,23),(64,26),(64,32),(64,33),(64,34),(64,35),(64,36),(64,37),(64,38),(64,40),(64,41),(64,42),(64,43),(64,45),(64,46),(64,48),(64,49),(64,50),(64,51),(64,52),(64,53),(64,54),(64,55),(64,56),(64,57),(64,58),(64,59),(64,60),(64,61),(64,62),(64,63),(64,64),(64,65),(64,66),(64,67),(64,68),(64,69),(64,70),(64,71),(64,72),(64,73),(64,74),(64,75),(64,76),(64,77),(64,78),(64,79),(64,80),(64,81),(64,82),(64,83),(64,84),(64,85),(64,87),(64,88),(64,89),(64,90),(64,91),(64,92),(64,93),(64,94),(64,95),(64,96),(64,97),(64,99),(64,100),(64,101),(64,102),(64,103),(64,104),(64,105),(64,106),(64,108),(64,112),(64,114),(64,115),(64,116),(64,117),(64,118),(64,119),(64,120),(64,121),(64,122),(64,123),(64,124),(64,125),(64,126),(64,128),(64,129),(64,130),(64,131),(64,132),(64,133),(64,134),(64,135),(64,136),(64,137),(64,138),(64,140),(64,141),(64,142),(64,143),(64,144),(64,145),(64,146),(64,147),(64,148),(64,149),(64,150),(64,151),(64,152),(64,153),(64,154),(64,155),(64,156),(64,158),(64,159),(64,160),(64,161),(64,162),(64,164),(64,165),(64,167),(64,168),(64,169),(64,170),(64,171),(64,172),(64,173),(64,174),(64,177),(64,178),(64,179),(64,180),(64,181),(64,182),(64,183),(64,184),(64,185),(64,186),(64,187),(64,188),(64,189),(64,190),(64,191),(64,192),(64,193),(64,194),(64,195),(64,196),(64,197),(64,198),(64,199),(64,200),(64,201),(64,202),(64,203),(64,204),(64,205),(64,206),(64,207),(64,208),(64,209),(64,210),(64,211),(64,212),(64,213),(64,214),(64,215),(64,216),(64,217),(64,218),(64,219),(64,220),(64,221),(64,222),(64,223),(64,224),(64,225),(64,226),(64,227),(64,228),(64,229),(64,230),(64,231),(64,232),(64,233),(64,234),(64,235),(64,236),(64,237),(64,238),(64,239),(64,240),(64,241),(64,242),(64,243),(64,244),(64,245),(64,246),(64,247),(64,248),(64,249),(64,250),(64,251),(64,252),(64,253),(64,254),(64,255),(64,262),(65,2),(65,3),(65,4),(65,5),(65,6),(65,7),(65,8),(65,9),(65,10),(65,18),(65,19),(65,20),(65,23),(65,26),(65,27),(65,28),(65,29),(65,30),(65,31),(65,32),(65,33),(65,34),(65,35),(65,36),(65,37),(65,38),(65,39),(65,40),(65,41),(65,42),(65,43),(65,44),(65,45),(65,49),(65,54),(65,55),(65,56),(65,57),(65,58),(65,59),(65,60),(65,61),(65,62),(65,63),(65,64),(65,65),(65,66),(65,67),(65,68),(65,69),(65,70),(65,71),(65,72),(65,73),(65,74),(65,75),(65,76),(65,77),(65,78),(65,79),(65,80),(65,81),(65,82),(65,83),(65,84),(65,85),(65,86),(65,87),(65,88),(65,89),(65,90),(65,92),(65,93),(65,94),(65,95),(65,96),(65,97),(65,98),(65,99),(65,100),(65,101),(65,102),(65,103),(65,104),(65,105),(65,106),(65,107),(65,108),(65,109),(65,110),(65,111),(65,112),(65,113),(65,114),(65,116),(65,117),(65,118),(65,119),(65,120),(65,121),(65,122),(65,123),(65,124),(65,125),(65,126),(65,128),(65,129),(65,130),(65,131),(65,132),(65,133),(65,134),(65,135),(65,138),(65,139),(65,140),(65,141),(65,143),(65,144),(65,146),(65,147),(65,148),(65,149),(65,150),(65,151),(65,152),(65,153),(65,154),(65,155),(65,156),(65,158),(65,159),(65,160),(65,161),(65,162),(65,164),(65,165),(65,167),(65,168),(65,169),(65,170),(65,171),(65,172),(65,176),(65,177),(65,178),(65,179),(65,180),(65,181),(65,182),(65,183),(65,184),(65,185),(65,186),(65,187),(65,188),(65,189),(65,190),(65,191),(65,192),(65,193),(65,194),(65,195),(65,196),(65,197),(65,198),(65,199),(65,201),(65,202),(65,203),(65,204),(65,205),(65,206),(65,207),(65,208),(65,209),(65,210),(65,211),(65,212),(65,213),(65,214),(65,215),(65,216),(65,217),(65,218),(65,219),(65,220),(65,221),(65,222),(65,223),(65,224),(65,225),(65,226),(65,227),(65,228),(65,229),(65,230),(65,231),(65,232),(65,233),(65,234),(65,235),(65,236),(65,237),(65,238),(65,239),(65,240),(65,241),(65,242),(65,243),(65,244),(65,245),(65,246),(65,247),(65,248),(65,249),(65,250),(65,251),(65,252),(65,254),(65,255),(65,256),(65,257),(65,258),(65,259),(65,262),(65,263),(65,264);
/*!40000 ALTER TABLE `admin_role_permission` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `announcement`
--

DROP TABLE IF EXISTS `announcement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `announcement` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `content` text,
  `create_time` datetime DEFAULT NULL,
  `img_url` varchar(255) DEFAULT NULL,
  `is_show` bit(1) DEFAULT b'1',
  `is_top` varchar(255) DEFAULT NULL,
  `sort` int(11) DEFAULT '1',
  `title` varchar(600) NOT NULL,
  `lang` varchar(255) DEFAULT NULL,
  `announcement_classification` int(11) NOT NULL,
  `admin_id` int(11) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `username` varchar(60) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `update_by` int(11) DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  `create_by` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1135 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='公告表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `announcement`
--

LOCK TABLES `announcement` WRITE;
/*!40000 ALTER TABLE `announcement` DISABLE KEYS */;
INSERT INTO `announcement` VALUES (1115,'<p style=\"text-indent: 2em;\"><u>一、如何下载RCEcoin App？</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>方法一：官网扫码下载RCEcoin App</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>点击RCEcoin官网右上角下载图标，用手机浏览器扫描出现的二维码，点击【本地下载】—【普通下载】或者【下载】，然后根据提示完成下载、安装。</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>方法二：通过链接下载RCEcoin App</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>你也可以任意选择以下链接复制到浏览器中打开，然后完成下载、安装。</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>http://www.RCEcoin.com</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>注：</u></p><p style=\"text-indent: 2em;\"><u>• 如果遇到下载链接打不开，可以更换一下浏览器和切换网络后尝试。</u></p><p style=\"text-indent: 2em;\"><u>• 如果官方链接出现无法使用的情况，可以联系官方客服获取新的下载链接。</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>二、下载后无法安装怎么办？</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>一些安卓手机在完成App 安装包下载之后，可能会出现 “安全风险”、“病毒风险” 等提示而无法完成安装，您可以参照以下方法完成安装。</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>1、华为手机安卓版</u></p><p style=\"text-indent: 2em;\"><u>点允许继续安装，不要移入管控，按照提示步骤完成安装。</u></p><p style=\"text-indent: 2em;\"><u>2、小米手机</u></p><p style=\"text-indent: 2em;\"><u>在安装页面，点击右上角设置—开启【安全守护】，然后完成安装。</u></p><p style=\"text-indent: 2em;\"><u>3、OPPO 手机</u></p><p style=\"text-indent: 2em;\"><u>在 OPPO 手机管家【支付保护】，关闭所有软件的保护，然后完成安装</u></p><p style=\"text-indent: 2em;\"><u>4、电信网络</u></p><p style=\"text-indent: 2em;\"><u>电信网络下，您可以打开飞行模式，用 WiFi 完成下载安装RCEcoin App。</u></p><p style=\"text-indent: 2em;\"><br></p><p style=\"text-indent: 2em;\"><u>5、其他方法</u></p><p style=\"text-indent: 2em;\"><u>其他品牌 / 类型的安卓手机，可以尝试以下方法安装RCEcoin App。</u></p><p style=\"text-indent: 2em;\"><u>• 关闭网络、蓝牙，使用夸克浏览器或手机自带的浏览器下载安装，在设置那里把病毒改成 360 等；</u></p><p style=\"text-indent: 2em;\"><u>• 设置—【应用和通知】—【权限管理】—【安全和隐私】—【应用锁】—【信任此应用】—再登录，就不再出现 “风险” 提示。</u></p><p style=\"text-indent: 2em;\"><u>• 下载好了RCEcoin App 安装包，把数据流量都关掉再安装。</u></p>','2025-03-30 22:14:38',NULL,_binary '',NULL,1,'Android版APP下载安装&教程','zh',2,NULL,NULL,NULL,'2025-03-03 08:58:03',1,'2025-03-30 22:14:38',1),(1117,'<p>Rhino Comprehensive Exchange安全稳定运营数字资产交易所两年有余，管理资产规模超过20亿美金，服务上百万用户，专业分布式架构和防DDOS攻击系统， 90%以上数字资产存储多重签名冷钱包，作为全球领先的数字金融服务商，Rhino Comprehensive Exchange一直秉承为用户提供安全可信赖的服务理念，以“诚信+务实”作为团队的行为准则，高效的风控校验系统和人机多项风控，大幅提高系统的安全性、稳定性与扩展性，最大限度保护用户的资产安全。</p>','2025-03-30 22:06:18','',_binary '',NULL,1,'资产存放在RCE是否安全','zh',1,NULL,NULL,NULL,'2025-03-30 19:07:26',1,'2025-03-30 22:06:18',1),(1118,'<p>检查电脑是否中了病毒或者木马的步骤：</p><p><br></p><p>1.浏览器隐身窗口模式登录Rhino Comprehensive Exchange，为检查充值/提现地址是否正确做准备。</p><p><br></p><p>Chrome(Ctrl+Shift+N)打开新的隐身窗</p><p>2.将一个正确的提现地址记录在记事本，然后试着将该地址粘贴到地址栏，检查地址栏显示的地址和记事本上的地址是否相同。</p><p><br></p><p>3.下载Rhino Comprehensive ExchangeAPP,对比APP的充值/提现地址是否与Web端的地址是否一致。如果经检查发现地址不同，则说明您的电脑很可能是中了病毒或者木马。</p><p><br></p><p>有如下建议：</p><p><br></p><p>安装杀毒软件，定期查杀木马病毒；</p><p>更新系统补丁；</p><p>不要点击来路不明的文件；</p><p>绑定谷歌身份验证器，具体方法点击这里；</p><p>请使用专业的密码管理工具比如1 password；</p><p>遇到账号异常情况请及时反馈到客服，客服会针对您的问题给予相应的解决办法；</p><p>浏览器尽量使用Chrome(谷歌浏览器)，并升级到最高版本；</p><p>卸载插件或者未知的第三方软件；</p><p>极端情况下，可能要格式化硬盘重装操作系统；</p><p>寻求计算机安全专家的支持服务。</p>','2025-03-30 22:07:46','',_binary '',NULL,1,'防病毒木马指南','zh',1,NULL,NULL,NULL,'2025-03-30 22:07:46',NULL,NULL,1),(1119,'<p>密码</p><p>密码最好设置得复杂且唯一，长度至少8位，密码建议包含大写小写字母、数字或特殊符号，且无明显规律，最好不要包含您的姓名、邮箱名、您的生日、手机等易被他人获取的信息，例如：lihong、123456、qwerty 、rebii123、abc123等都是不建议使用的密码，例如：W@ng32#4ef 或 iehie8#We12 或 Uith!3Le4.Oa 等都是建议使用的密码格式，您也可以通过周期性地更换密码（每三个月更换一次）来增强账户的安全性，每次更换的密码最好完全不一样，建议您使用密码管理器1 Password或者Last Pass来记录和管理密码。</p><p><br></p><p>另外，绝对不要向他人泄露您的密码，Rhino Comprehensive Exchange平台客服也绝对不会向您索要密码。</p><p><br></p><p>双重身份验证</p><p><br></p><p>建议您绑定谷歌身份验证器，谷歌身份验证器，即Google Authenticator，是谷歌推出的一款动态口令工具，您需要用手机，扫描Rhino Comprehensive Exchange提供的条形码或者输入密钥。添加完成后身份验证器上每过十几秒就会生成一个有效的6位的验证码，绑定成功后，每次登录Rhino Comprehensive Exchange都需要输入谷歌身份验证器上显示的6位验证码。</p><p><br></p><p>点击这里查看谷歌身份验证器的设置和使用方法。</p><p><br></p><p>注意钓鱼</p><p><br></p><p>留心伪冒成Rhino Comprehensive Exchange发来的邮件，尽量不要点击邮件里面链接或者附件，登录Rhino Comprehensive Exchange账户前务必确认链接是Rhino Comprehensive Exchange官方网址：rce.com绝对不会向您索要您的密码、短信或邮箱验证码，以及谷歌验证码。</p>','2025-03-30 22:09:55','',_binary '',NULL,1,'如何加强账户安全？','zh',1,NULL,NULL,NULL,'2025-03-30 22:09:55',NULL,NULL,1),(1120,'<p>不同银行/支付机构有他们的风控系统，有时会提供信息供您参考，请您按照提示仔细判断。</p>','2025-03-30 22:10:36','',_binary '',NULL,1,'转账时，提示对方账户有风险','zh',1,NULL,NULL,NULL,'2025-03-30 22:10:36',NULL,NULL,1),(1121,'<p>如未在支付历史记录中找到好友转入的资金，通过以下步骤，即可追踪资金。</p><p>请注意，Rhino Comprehensive Exchange支付资金会入账到个人现货钱包。请先查看现货钱包，确认是否已入账。</p><p><br></p><p>1.要求付款方提供付款详情截图</p><p>付款方点击[支付] - [转账记录]-[付款记录]，即可找到交易详情。</p><p><br></p><p>2.查看付款详情</p><p><br></p><p>如付款详情里的支付状态为“成功”，而个人资金钱包中仍找不到该笔资金，请核实收款方地址是否与个人提供的信息相符。</p><p><br></p><p>免责声明：</p><p>使用Rhino Comprehensive Exchange支付及其相关服务的风险由您自行承担。我们仅承担处理加密货币交易责任。除非法律另有规定，否则所有款项一经完成即为最终付款。Rhino Comprehensive Exchange平台既无权利，也无义务解决支付完成后的任何纠纷。除非法律或Rhino Comprehensive Exchange支付使用条款另有要求，否则Rhino Comprehensive Exchange或商户不会对您因付款或使用Rhino Comprehensive Exchange支付而造成的损失负责。</p>','2025-03-30 22:11:55','',_binary '',NULL,1,'为什么我尚未收到来自RCE支付的数字货币','zh',1,NULL,NULL,NULL,'2025-03-30 22:11:55',NULL,NULL,1),(1122,'<p>（一）修改登录密码</p><p>1.网页端：</p><p>①进入RCEcoin网页，右上角点击登录，再选择“忘记密码”。</p><p>②输入需要找回密码的账户，点击下一步进行验证；</p><p>③获取验证码并填写，点击确定；</p><p>④填写新密码、确认密码，点击提交；</p><p>⑤提示修改成功；</p><p>⑥登录账户状态下 — 选择账户安全，找到登陆密码，点击修改；</p><p>⑦需输入旧密码，以及需要设置的新密码和确认新密码，点击确认修改即可；</p><p>（二）修改资金密码</p><p>注意：如果忘记当前资金密码需要重置资金密码时必须要在网页端操作。</p><p>1.网页端：</p><p>①网页端修改资金密码：登录账户—选择账号中心-密码管理；</p><p>②需输入旧密码，以及需要设置的新密码和确认新密码，点击确认修改即可；</p><p>2.手机APP版（记住原资金密码情况下）</p><p>①手机版修改资金密码：登录账户—点击个人头像</p><p>②点击“安全中心”，选择资金密码；</p><p>③按步骤输入修改信息，修改好点击确定即可；</p>','2025-03-30 22:15:41','',_binary '',NULL,1,'如何修改登录密码/资金密码','zh',2,NULL,NULL,NULL,'2025-03-30 22:15:41',NULL,NULL,1),(1123,'<p>&lt;h3&gt;搜索功能说明&lt;/h3&gt;&lt;p&gt;1. 点击顶部搜索框&lt;/p&gt;&lt;p&gt;2. 输入关键词&lt;/p&gt;&lt;p&gt;3. 查看搜索结果&lt;/p&gt;</p>','2025-03-30 22:16:36','',_binary '',NULL,1,'如何使用搜索功能?','zh',2,NULL,NULL,NULL,'2025-03-30 22:16:36',NULL,NULL,1),(1124,'<p>在广告列表中选择商家的广告时，请注意商家支持的支付方式与您的收款方式是否匹配，否则交易可能无法正常进行。</p>','2025-03-30 22:17:15','',_binary '',NULL,1,'如何选择和我匹配的支付方式','zh',5,NULL,NULL,NULL,'2025-03-30 22:17:15',NULL,NULL,1),(1125,'<p>1.在现货＆杠杆交易中，买入收取的手续费是标的币，卖出收取的手续费是计价币。现货&杠杆的手续费=数量*费率去计算的，费率主要取决于订单的类型，以及交易者是挂单方（Maker） 还是吃单方（Taker）。</p><p><br></p><p>2.现货＆杠杆交易产生的手续费会清晰的显示在委托详情里，同时在成交明细可以查看该笔订单是Maker方还是Taker方，以及详细的手续费收取情况。</p><p><br></p><p>合约交易</p><p><br></p><p>1.在合约交易中，U本位合约手续费收取的是计价币，币本位合约收取的是标的币。同样的根据交易者的订单类型，以及交易者是挂单方（Maker） 还是吃单方（Taker）和该交易者对应的VIP等级去计算手续费。</p><p><br></p><p>2.合约手续费的计算根据公式：手续费=合约订单价值*手续费率，合约订单价值=合约数量（张）*面值*价格。</p><p><br></p><p>3.同时用户可以通过福利中心或者活动去获取合约手续费抵扣券。抵扣卷分为两种，一种是按比例抵扣，一种是按额度抵扣。按比例抵扣则实收手续费=（合约订单价值*手续费率）*（1-手续费抵扣比例）；按额度抵扣，则实收手续费=合约订单价值*手续费率-抵扣手续费面额。</p><p><br></p><p>4.合约交易产生的手续费会显示在委托详情里，在成交明细中则可以查看该笔订单是Maker方还是Taker方，以及详细的手续费收取&抵扣情况。</p>','2025-03-30 22:18:15','',_binary '',NULL,1,'RCE手续费率介绍','zh',10,NULL,NULL,NULL,'2025-03-30 22:18:15',NULL,NULL,1),(1126,'<p>提币：是指把您在Rhino Comprehensive Exchange平台上持有的数字货币从其所在地址拿出来，放到别的地址。您可以将数字货币提现到其他钱包或交易所（提币需提供提币地址）。</p><p><br></p><p>访问Rhino Comprehensive Exchange官网：http://wwwrceexchange.co</p><p><br></p><p>1.登录成功后，鼠标移到“资产”图标处。</p><p>2.点击“提币地址”进入提币界面，提币地址右上角有一个“地址管理”可进行填写您的提币地址进行填写。</p><p>注：地址备注可填写，便于自己查询记录。</p><p><br></p><p>温馨提示</p><p><br></p><p>请勿向上述地址提币任何非BTC资产，否则资产将不可找回。</p><p>您提币至上述地址后，需要整个网络节点的确认，为快速到账，您可以向网络支付少量手续费。到账时间一般为10分钟-60分钟。</p><p>最小提币金额：0.0001，小于最小金额的提币将不会上账（具体币种最小提现以提现资产提示为准）。</p><p>您的提币地址不会经常改变，可以重复提币；如有更改，我们会尽量通过网站公告或邮件通知您。</p><p>请务必确认电脑及浏览器安全，防止信息被篡改或泄露。</p>','2025-03-30 22:19:45','',_binary '',NULL,1,'如何提币','zh',5,NULL,NULL,NULL,'2025-03-30 22:19:45',NULL,NULL,1),(1127,'<p>您可以通过以下方式联系客服：</p><p>邮箱：<a href=\"https://rceexchange.co\" target=\"_blank\">rceexchange</a>@gmail.com. </p><p>电报:@WYX9991</p><p>官方群:<a href=\"https://t.me/Rusk_AMemecoin\" target=\"_blank\">https://t.me/Rusk_AMemecoin</a> </p><p><br></p>','2025-03-30 22:24:14','',_binary '',NULL,1,'如何联系客服?','zh',1,NULL,NULL,NULL,'2025-03-30 22:24:14',NULL,NULL,1),(1128,'<p>一、法币交易买入资产：</p><p><br></p><p>1.注册账户</p><p><br></p><p>如您已有账号，点击“登录”, 可跳至第3开始参考。</p><p>如您没有账号，点击“注册”。</p><p>2.在注册页面，请依次填写昵称、账号，然后设置登录密码，再点“下一步”。</p><p>3.点击右上角“登录”， 输入注册账号、登录密码，点击“确认”后验证登陆。</p><p>4.点击“买币”，进入法币交易市场。</p><p>5.选择你想要的币种（以购买USDT为例），考虑价格、支付方式选择广告，点击“购买”。</p><p>6.输入想购买的数量/金额，选择适合自己的交易方式，点击“立即购买”。</p><p>7.在订单详情页，确认付款金额（总价）。</p><p>在有效时限内，支付当前所选交易方式，付款后请点击“我已完成转账” 确认使用的付款方式，点击“确认已付款”。8.卖方放币后，交易成功。您可以点击“查看资产”，查看OTC账户刚购买的数字资产，并将数字资产划转至币币交易账户。</p><p>8.卖方放币后，交易成功。您可以点击“查看资产”，查看OTC账户刚购买的数字资产，并将数字资产划转至币币交易账户。</p><p>注:</p><p><br></p><p>①．点击“已支付”15分钟后，如果您还没有收到币，可以联系平台客服进行申诉。</p><p>②．法币交易目前只提供GAVC、USDT资产的买卖，如您需要交易其他数字资产，请去币币交易区进行交易。</p><p><br></p><p>二、法币交易卖出资产：</p><p><br></p><p>1.登录账户，点击“法币交易”进入法币交易市场。选择你想要出售的币种（以出售USDT为例），考虑价格、支付方式选择广告，点击“出售USDT”。</p><p>2.输入想出售的数量/金额，选择适合自己的交易方式，点击“下单”。</p><p>3.在订单详情页，确认收款金额（总价）。</p><p><br></p><p>在20分钟时限内，等待商家付款，确认收款后点击“确认收款并放放行”给商家。</p><p>4.法币订单状态显示已完成。</p>','2025-03-30 22:25:24','',_binary '',NULL,1,'如何在法币交易市场，快速购买出售数字资产？','zh',6,NULL,NULL,NULL,'2025-03-30 22:25:24',NULL,NULL,1),(1129,'<ol><li>Rhino Comprehensive Exchange（“RCE”、“我们”或“我们”）致力于保护客户的隐私，我们以最严肃的态度承担我们的数据保护责任。<br><br>本隐私声明描述了RCE如何通过本隐私声明中引用的RCE网站和应用程序收集和处理您的个人数据。RCE是指由RCE网站（域名包括但不限于https://www.RCEcoin.com/）、移动应用程序、客户端、小程序和其他为提供RCEcoin服务而开发的应用程序组成的生态系统，并包括独立运营的平台、生态系统内的网站和客户端。<br>本隐私声明适用于我们在RCEcoin平台、网站和部门进行的所有个人数据处理活动。<br>如果您是我们服务的客户或用户，本隐私声明与任何业务条款和其他合同文件一起适用，包括但不限于我们可能与您达成的任何协议。<br>如果您不是我们服务的相关利益相关者、客户或用户，但正在使用我们的网站，则本隐私声明也与我们的 Cookie 声明一起适用于您。<br>因此，本声明应与我们的 Cookie 声明一起阅读，后者提供了有关我们在网站上使用 Cookie 的更多详细信息。<br>1.Rhino Comprehensive Exchange与您的关系<br>RCEcoin 充当您个人数据的控制者，并决定如何及为何使用相关之个人数据，Rhino Comprehensive Exchange实体为您个人数据的主要控制者。 本隐私政策不适用于我们作为其他控制者（包括我们的客户）的数据处理者或服务提供商的情况。<br>2.Rhino Comprehensive Exchange收集和处理哪些个人数据？<br>个人数据是可识别个人身份或与可识别个人相关的数据。这包括您向我们提供的信息、自动收集的有关您的信息以及我们从第三方获得的信息。<br>您向我们提供的信息。要开设帐户并访问我们的服务，我们会要求您向我们提供一些有关您自己的信息。这些信息要么是法律要求的（例如，为了验证您的身份并遵守“了解您的客户”义务），要么是提供所请求的服务所必需的（例如，您需要提供您的电子邮件地址才能开设您的帐户），或与某些特定目的相关，如下文更详细描述。在某些情况下，如果我们添加服务和功能，您可能会被要求向我们提供其他信息。<br><br>未能提供所需数据意味着Rhino Comprehensive Exchange将无法为您提供我们的服务。<br></li></ol>','2025-03-30 22:28:45','',_binary '',NULL,1,'隐私政策','zh',13,NULL,NULL,NULL,'2025-03-30 22:28:45',NULL,NULL,1),(1130,'<p><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\">本条款构成您（</span><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\"><strong>“您”、“您的</strong></span><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\">”）与Rhino Comprehensive Exchange（</span><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\"><strong>“RCE”、“我们”、“我们的”</strong></span><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\">）之间具有法律约束力的协议。您在使用平台提供、通过平台提供或以其他方式向您提供的Rhino Comprehensive Exchange服务时适用本条款。Rhino Comprehensive Exchange服务可能由Rhino Comprehensive Exchange提供，也可能按照本条款、任何产品条款或任何附加条款的规定由任何Xhbcoin联盟伙伴提供。<br>您注册Rhino Comprehensive Exchange账户、访问RCE平台和/或使用Xhbcoin服务即表明，您同意您已经阅读、理解并接受本条款及其中提及的任何附加文件或条款。您承认并同意您将受本条款不时更新及修订后版本约束并遵守其规定。<br>如果您未完全理解并接受本条款，请勿注册Rhino Comprehensive Exchange账户，也不要访问或使用平台或任何Rhino Comprehensive Exchange服务。</span></p><p><span style=\"color: rgb(38, 38, 38); background-color: rgb(255, 255, 255);\"><strong>风险提示<br><br>数字资产的价值和任何其他资产一样可能会大幅波动，购买、出售、持有或投资数字资产存在遭受重大经济损失的风险。因此，请基于自身财务状况考虑是否适合交易或持有数字资产。<br>关于使用Rhino Comprehensive Exchange服务的相关风险，欲知更多请参见《风险提示》（可能不时更新）。请仔细阅读《风险提示》，但《风险提示》并未详尽列出可能出现的所有风险，也未说明该等风险对您个人的影响。<br>决定使用Rhino Comprehensive Exchange服务前，请务必充分了解可能遇到的风险。</strong></span></p><p><br></p><p style=\"text-align: start; line-height: 1.5;\">Rhino Comprehensive Exchange不是您的经纪商、中间机构、代理商或顾问，并且Rhino Comprehensive Exchange与您使用Rhino Comprehensive Exchange服务开展的任何交易或其他活动之间不存在信托关系，也不负任何义务。Rhino Comprehensive Exchange不提供任何类型的投资或咨询建议。Rhino Comprehensive Exchange向您提供的任何通信或信息，均不旨在提供任何建议且不应理解为提供任何建议。<br></p><p style=\"text-align: left; line-height: 1.5;\">您应自行根据个人投资目标、财务状况和风险承受能力，判断任何投资、投资策略或相关交易是否合适，并自行承担任何相关损失或责任。Rhino Comprehensive Exchange未建议您购买、赚取、出售或持有任何数字资产。您决定购买、出售或持有任何数字资产前，应进行尽职调查并咨询财务顾问。Rhino Comprehensive Exchange对您根据我们提供的信息而做出的购买、赚取、出售或持有数字资产的决定，包括您因该等决定而遭受的任何损失，不承担任何责任。</p>','2025-03-30 22:32:52','',_binary '',NULL,1,'用户协议','zh',13,NULL,NULL,NULL,'2025-03-30 22:32:52',NULL,NULL,1),(1131,'<p>资产中单币种平均成本及今日盈亏是指，资产-现货资产中，单币种下的平均成本及今日盈亏数据，目前是以功能上线后，当前的市场价格作为指标进行换算。</p><p><br></p><p>平均成本是如何计算的？</p><p>现货账户中该币种增加时(现货买入/链上充值/ 三方充值)的市场价格，</p><p><br></p><p>计算方法:（市场价格*增加数量+手续费)/买入总量，</p><p>计算频率：随着所包含产品线的币种数量增加而重新计算</p><p>上线后，上线前资产币种数据以币种的当前价格进行平均成本计算</p><p><br></p><p><br></p><p>今日盈亏是如何计算的？</p><p>今日盈亏=当前币种资产-0点的币种资产-当天的币种净充值和币种净划入。</p><p>计算频次：随着所包含产品线的币种数量增加而重新计算，同时根据交易市场的币种价格实时变动，在计算过程中与总资产今日盈亏数额会有小幅偏差</p><p>上线后，上线前资产币种数据，会以规则使用当前币种资产-0点的币种资产-当天的币种净充值和币种净划入后，根据币种的当前价格实时变动</p><p><br></p><p>如何查看平均成本及今日盈亏？</p><p>1.登陆您的账户，进入资金页面，在现货账户内，币种列表查看，点击后今日币种详情也可查看。</p><p>2.在币种详情中查看规则，点击平均成本或今日盈亏即可查看</p><p><br></p><p>3.如需更改计算的法币类型，请进入设置中更改法币类型。</p><p>如何查看单币种的今日盈亏分析？</p><p>进入单币种详情，通过今日盈亏数据，点击可进入查看单币种今日盈亏分析数据</p><p>请注意：我们所提供的平均成本数据仅供参考。 无法保证绝对准确。 如果您需要精确的损益信息，我们建议您使用历史订单计算。 感谢您的理解。</p>','2025-03-30 22:37:20','',_binary '',NULL,1,'如何查看资产现货单币种平均成本及今日盈亏？','zh',6,NULL,NULL,NULL,'2025-03-30 22:37:20',NULL,NULL,1),(1132,'<p>Rhino Comprehensive Exchange提供不同的订单委托类型，供您在现货交易中使用。通过它们，您可以设置交易策略并实现高效交易。让我们一起了解现货交易中常见的委托类型。</p><p>什么是市价单？</p><p>市价单使您可以立即以当前最佳市价下达资产的买入或卖出订单。</p><p>您可以选择【数量】或【成交额】，下达买入或卖出市价单。例如，若您想买入一定数量的BTC，则可以直接输入数量。但若您想以一定金额买入BTC，例如10,000 USDT，您可以使用【成交额】下达买入订单。</p><p><br></p><p>什么是限价单？</p><p><br></p><p>限价单是按特定限价在订单簿中挂出的订单。它不会像市价单那样立即执行。相反，只有当市场价格达到您的限价（或更理想）时，限价单才会被执行。因此，您可以使用限价单以较低的价格买入资产，或以高于市场现价的价格卖出。</p><p><br></p><p>例如，您以60,000美元的价格下达1BTC的买入限价单，当前BTC价格为50,000。您的限价单将立即以50,000美元的价格成交，因其比您设置的价格（60,000美元）更理想。</p><p>同样，若您以40,000美元的价格下达1BTC的卖出限价单，且当前BTC价格为50,000美元。订单将立即以50,000美元的价格成交，因其比40,000美元更理想。</p><p>什么是高级限价？</p><p>高级限价委托相对于普通限价委托增加了可选择的三种生效机制：“只做Maker（Post only）”、“全部成交或立即取消（Fill Or Kill）”、“立即成交并取消剩余（Immediate Or Cancel）”，而普通限价单的生效机制默认是“一直有效（Good till Canceled）”。</p><p>只做Maker（Post only）</p><p>默认是“只做Maker（Post only）”，不会立刻在市场成交，保证用户始终为Maker，如果委托会立即与市场中的已有委托成交，那么该委托会被取消。</p><p>全部成交或立即取消（Fill Or Kill）</p><p>如果用户将委托单设置为“全部成交或立即取消（Fill Or Kill）”，该委托只会立即全部成交，否则将被取消。</p><p>立即成交并取消剩余（Immediate Or Cancel）</p><p>如果用户将委托单设置为“立即成交并取消剩余（Immediate Or Cancel）”，该委托的任何未被立即成交的部分将被立即取消。</p><p>场景 1</p><p>用户希望享受Maker手续费，可以选择高级限价委托，生效机制设置为“只做Maker（Post only）”。如果用户买入价格为60,000 USDT，此时不会和委托队列中的委托成交，用户是Maker，则下单成功。如果用户买入价格为60,630 USDT，会立即与委托队列中的卖1成交，用户是Taker，则该委托会被立即取消。</p><p>场景 2</p><p>如果用户选择生效机制为“全部成交或立即取消（Fill or Kill）”，买入价格为60,628.7 USDT，买入数量为3 BTC。此时卖单总数量为2.584 BTC（1.375+ 1.209），买单与所有符合条件的卖单成交后还有0.416 BTC（3 - 2.584）未成交，则该委托会全部取消；如果用户买入数量小于等于2.584 BTC，则该委托会全部成交。</p><p>场景 3</p><p>如果用户选择生效机制为“立即成交并取消剩余（Immediate or Cancel）”，买入价格为60,628.7 USDT，买入数量为3 BTC。此时卖单总数量为2.584 BTC（1.375+ 1.209），买单与所有符合条件的卖单成交后还有0.416 BTC（3 - 2.584）未成交，则该委托会成交2.584 BTC，剩余0.416 BTC未成交会立即取消。</p><p>什么是计划委托？</p><p>计划委托，指的是预先设置触发条件及其委托价格和数量，当市场最新成交价格达到触发条件时，系统将按提前设置好的委托价和数量进行下单。</p><p>【功能特点】</p><p>计划委托支持“限价单”和“最优N档单”2种。计划委托订单触发前，不会冻结对应的资产；计划委托订单触发后（按照提前设置好的价格和数量下单买入或卖出时），则会冻结订单对应的资产。计划委托不一定触发。受价格限制、账户余额、交易对下架、网络异常或系统升级等因素影响，计划委托有可能触发失败。计划委托触发后不一定成交。受到市场行情影响。当市场行情波动较大，价格急剧上涨或下跌时，计划委托触发后的限价单或市价不一定会成交。计划委托触发成功的限价单同普通限价单，按用户提前设置的委托价进行下单。该订单无法保证成交，完全取决于当时的市场行情。计划委托触发成功的市价单同普通市价单，按用户提前设置的买入或卖出数量，以当前的市场价格买入或卖出。该订单无法保证成交，完全取决于当时的市场行情。</p><p>什么是跟踪委托单？</p><p>跟踪委托单与计划委托单十分相似，但跟踪委托单的触发价格在市场走势有利时，会保持仓位状态；反之则将平仓。借助现货跟踪委托单，您能够以偏离市场价格的特定百分比下达预设订单。当价格变化有利时，跟踪委托单会保持未平仓交易状态，且只要价格朝着有利方向变化，即可继续盈利以锁定利润。跟踪委托单不会朝反方向移动。当价格以指定百分比朝相反方向变化时，跟踪委托单将触发并下限价市价单。当交易没有朝着有利方向发展时，跟踪委托单可帮助您最大限度地减少损失、保护收益。</p>','2025-03-30 22:40:45','',_binary '',NULL,1,'现货交易委托类型','zh',6,NULL,NULL,NULL,'2025-03-30 22:40:45',NULL,NULL,1),(1133,'<p><strong>ICO代币的底层基础是区块链，在项目创建代币的时候可以选择已有的成熟区块链协议标准，或者重新开发一套底层协议。</strong></p><p><br></p><p><strong>以“以太坊协议”举例，市场上大部分的代币是采用以太坊提供的“ERC-20”协议开发的，建立在以太坊的公有链之上。</strong></p><p><br></p><p><strong>“ERC-20”协议提供了一套统一的代码标准，包括底层账户间充提划转等底层技术代码，这使得采用“ERC-20”标准开发的代币都能立即兼容以太坊公链，使得不同应用（ICO代币的应用场景）之间的沟通更加高效。</strong></p><p><br></p><p><br></p><p><strong>基于这种特性，使用同一种底层协议的代币可以使用统一的充币地址。</strong></p><p><br></p><p><strong>使用统一充币地址可以方便账户中不同币种的统一管理。</strong></p><p><br></p><p><strong>举个例子：公有链就像是手机操作系统，比如IOS（比特币协议）或者是安卓（ETH-ERC20协议）。</strong></p><p><br></p><p><strong>这个操作系统里可以建很多的应用（微信，淘宝，支付宝等）（就像是不同的ICO代币），所有的应用都可以绑定一张银行卡，这样程序会拥有统一的账户；当然也可以在不同的应用下绑定你名下不同的银行卡。</strong></p><p><br></p><p><br></p><p><strong>您可以通过下面的网址，了解每个币种所使用的区块链协议。</strong></p><p><br></p><p><strong>token使用协议平台查询：https://coinmarketcap.com/tokens/</strong></p><p><br></p><p><strong>【platform】下的信息，代表该币种所使用的平台，每个不同的平台对应不同平台的协议标准。</strong></p>','2025-03-30 22:42:30','',_binary '',NULL,1,'为什么有些币种充币地址相同？','zh',5,NULL,NULL,NULL,'2025-03-30 22:42:30',NULL,NULL,1),(1134,'<p>由于杠杆交易通过杠杆放大了您的利益和收益，Rhino Comprehensive Exchange通过风险率来评估您杠杆账户的风险。</p><p><br></p><p>1. 全仓风险率</p><p><br></p><p>1.1 参与杠杆借贷的用户以其Rhino Comprehensive Exchange全仓账户中的净资产作为可抵押资产，其它账户中的数字资产不计入全仓杠杆交易中的可抵押资产。</p><p><br></p><p>1.2 全仓杠杆账户的风险率=资产总值/（借款总值+未还总利息）</p><p>其中，资产总值=该全仓账户内全部资产的总价值；</p><p>借款总值=该全仓账户中全部已借入但未进行归还的全部借款数字资产的总价值；</p><p>未还总利息=每笔借贷数字资产*截止计算时的借贷时长*小时利率-已归还利息。</p><p>1.3 风险率与操作</p><p>三倍杠杆</p><p>当风险率&gt;2时，用户可进行交易、借贷，账户中超出2倍负债估值的部分可划转至其它账户；</p><p>当1.5&lt;风险率≤2，用户可进行交易和借贷，但不能将资产划转至其它账户；</p><p>当1.3&lt;风险率≤1.5，用户只能进行交易，不能借贷和将资产划转至其它账户；</p><p>当1.1&lt;风险率≤1.3，将触发追加保证金通知，系统会给用户发送邮件、短信和站内信推送，并建议用户追加保证金以避免强平的风险。首次通知后，每24小时推送通知。</p><p>当杠杆账户风险率≤1.1时，系统会执行强制平仓流程，将强制交易卖出杠杆账户资产来进行还款。同时会通过发送邮件、短信和站内信推送告知用户。</p><p>2. 逐仓风险率</p><p>2.1 参与杠杆借贷的用户以其Rhino Comprehensive Exchange逐仓账户中的净资产作为可抵押资产，其它账户中的数字资产不计入逐仓杠杆交易中的可抵押资产。</p><p>2.2 逐仓杠杆账户的风险率=该逐仓账户下资产总值/（借款总值+未还总利息）</p><p>借款总值=该逐仓账户中全部已借入但未进行归还的全部借款数字资产的总价值；\\</p><p>未还总利息=每笔借贷数字资产*截止计算时的借贷时长*小时利率-已归还利息。</p><p>2.3 风险率与操作</p><p>逐仓杠杆共有3x 、5x和 10x ，当借款达到对应档位的区间时，则该账户目前处于该档位，初始保证金率为账户在当前杠杆档位时全额借款后的初始保证金，</p><p>补充保证金警示线：当风险率小于等于该警示线值时，则通过发送邮件、短信和站内信推送告知用户；</p><p>强平线：当风险率小于等于</p><p>该强平线时，强制执行强平抛售资产，以先利息后借款的顺序偿还借款至下一等级，如风险率依旧小于等于下一等级强平线，则继续执行强平操作，直至风险率大于强平线。</p><p>3. 强平清算费用</p><p>杠杆用户发生资产强平时，Rhino Comprehensive Exchange会收取一定比例的清算费用作为杠杆保险基金会，当用户发生穿仓时作为穿仓补偿金将用户借款还清。</p><p>注：强平档位对应清算费率=（强平时用户所在档位强平风险率-1）*8% （收取上限不超过强平后用户剩余资产）</p><p>例：用户5倍杠杆BTC/USDT档位3发生强平减仓至档位2，则强平清算费率=（1.165-1）*8%=1.32%。</p>','2025-03-30 22:46:36','',_binary '',NULL,1,'RCE杠杆风险率及强平规则','zh',6,NULL,NULL,NULL,'2025-03-30 22:46:36',NULL,NULL,1);
/*!40000 ALTER TABLE `announcement` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `app_config`
--

DROP TABLE IF EXISTS `app_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `app_config` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `value` varchar(255) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `create_by` int(11) DEFAULT '0',
  `remark` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=101 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `app_config`
--

LOCK TABLES `app_config` WRITE;
/*!40000 ALTER TABLE `app_config` DISABLE KEYS */;
INSERT INTO `app_config` VALUES (1,'online_cs','https://www.ymkuzhan.com','2023-01-20 22:46:48',1,'在线客服','在设置值里面填写在线客服网址'),(2,'wh_fee_rate','0.01','2023-01-20 22:49:07',1,'违红金费率','按100%比来设置'),(3,'withdraw_fee','0.01','2023-01-09 22:54:04',1,'提币手续费','平台提币手续费'),(4,'google_auth_code','1','2023-01-20 22:50:50',1,'谷歌后台登录验证','谷歌验证开关 (0=关闭，1=开启)'),(5,'option_tran_fee','0.01','2023-01-20 22:52:21',1,'秒合约交易手续费','秒合约交易手续费'),(6,'withdraw_min','10','2023-01-20 22:53:06',1,'USDT提币最少数量','单位:USDT或者等价的USDT'),(7,'profit_fen','0.1','2025-01-20 22:54:40',1,'合约跟单利润分成比例','合约跟单利润分成比例'),(8,'open_swap_order_fee','0.02','2023-01-20 22:55:54',1,'合约开仓手续费','合约开仓手续费'),(9,'c2c_merchant_margin','5000','2025-02-08 22:56:52',1,'申请C2C商家保证金','申请C2C商家保证金(USDT)'),(10,'platform_can_login','1','2023-01-20 22:58:15',1,'平台登录','登录(0=禁止登录 1=开启登录)'),(11,'mn_initial_money','1000','2023-01-20 22:59:53',1,'模式账户初始金额','设置模拟账户初始金额'),(12,'mining_reward_agent','1','2023-01-20 23:01:03',1,'挖矿代理分佣','(0=关闭，1=开启)'),(13,'option_reward_agent','1','2023-01-20 23:01:26',1,'期权代理分佣','(0=关闭，1=开启)'),(14,'close_swap_order_fee','0.01','2024-08-15 16:22:51',1,'合约平仓手续费','合约平仓手续费'),(15,'copy_trade_min_amount','200','2024-11-16 22:30:52',1,'用户跟单最低投资金额(USDT)',NULL),(16,'apply_trade_balance','500','2025-01-29 19:37:26',0,'申请交易员资金资产余额必须达到这个金额','申请交易员资金资产余额必须达到这个金额'),(61,'withdraw_min','0.1','2025-01-20 22:53:06',1,'ETH提币最少数量','单位:ETH'),(71,'withdraw_min','0.01','2025-01-20 22:53:06',1,'BTC提币最少数量','单位:BTC'),(72,'spot_open_fee','0.01','2025-03-20 09:52:13',1,'现货开仓手续费','现货开仓手续费'),(100,'app_version','103','2025-04-20 18:00:36',1,'APP当前版本','APP当前版本');
/*!40000 ALTER TABLE `app_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bankcard`
--

DROP TABLE IF EXISTS `bankcard`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `bankcard` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL DEFAULT '0',
  `bank_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `bank_account` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `real_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `alipay_account` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `alipay_collect` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `wechat_nickname` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `wechat_account` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `wechat_collect` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `whatsapp` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `create_time` int(11) DEFAULT '0',
  `line_account` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `email` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '????',
  `swift` varchar(80) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `legal` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '法币名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bankcard`
--

LOCK TABLES `bankcard` WRITE;
/*!40000 ALTER TABLE `bankcard` DISABLE KEYS */;
INSERT INTO `bankcard` VALUES (1,7,'深圳银行','6225258882222','黄鼠狼','123645',NULL,'黄忠','145588',NULL,NULL,0,'',NULL,'广东深圳',NULL,NULL),(2,17,'汇丰银行','817271717111','李世民','1300000000',NULL,'wx195001891','wx195001891',NULL,NULL,0,'',NULL,'中国香港',NULL,NULL),(3,33,'招商银行','62222291911','余则成','18888888',NULL,'test','18888888',NULL,NULL,0,'',NULL,'广东深圳',NULL,NULL);
/*!40000 ALTER TABLE `bankcard` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `banner`
--

DROP TABLE IF EXISTS `banner`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `banner` (
  `serial_number` varchar(255) NOT NULL,
  `author` varchar(255) DEFAULT NULL,
  `content` text,
  `create_time` datetime DEFAULT NULL,
  `end_time` varchar(255) NOT NULL,
  `link_url` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `sort` int(11) NOT NULL,
  `start_time` varchar(255) NOT NULL,
  `status` int(11) NOT NULL,
  `sys_advertise_location` int(11) NOT NULL,
  `url` varchar(255) DEFAULT NULL,
  `lang` varchar(255) NOT NULL,
  PRIMARY KEY (`serial_number`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `banner`
--

LOCK TABLES `banner` WRITE;
/*!40000 ALTER TABLE `banner` DISABLE KEYS */;
INSERT INTO `banner` VALUES ('48C18549F54F4BB18B6282E6D3633043',NULL,NULL,'2023-01-12 04:02:56','2021-03-31 00:00:00','','1','',1,'2021-03-09 00:00:00',0,0,'https://api.myshop2025.shop/banner/a.png','zh'),('51F2776A27094148A07FD01E3B5207F1',NULL,NULL,'2023-01-07 03:34:00','2023-05-05 00:00:00','http://m.baidu.com','2023Dapp上线测试了','12223',3,'2023-01-06 00:00:00',0,0,'https://api.myshop2025.shop/banner/b.png','zh'),('6133E970447B40688F9F304B13B3DF4C',NULL,NULL,'2023-01-12 04:03:00','2021-03-31 00:00:00','1','1','1',2,'2021-03-09 00:00:00',0,0,'https://api.myshop2025.shop/banner/c.png','zh');
/*!40000 ALTER TABLE `banner` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_advertisement`
--

DROP TABLE IF EXISTS `c2c_advertisement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_advertisement` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `merchant_id` int(11) NOT NULL DEFAULT '0' COMMENT '商家表ID',
  `currency_id` int(11) NOT NULL DEFAULT '0' COMMENT '币种ID',
  `type` enum('buy','sell') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'sell',
  `price` decimal(20,2) NOT NULL COMMENT '价格',
  `total_amount` decimal(20,2) NOT NULL COMMENT '出售总数量',
  `surplus_amount` decimal(20,2) NOT NULL COMMENT '剩余数量',
  `max_amount` decimal(20,2) DEFAULT NULL COMMENT '最大购买数量',
  `min_amount` decimal(20,2) NOT NULL COMMENT '最少购买数量',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布日期',
  `merchant_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商户名称',
  `currency_name` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '币种名称',
  `payment_currency` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'CNY   USD   EUR等',
  `deal_time` int(10) DEFAULT NULL COMMENT '付款窗口期:一般20分钟',
  `uid` int(11) DEFAULT NULL COMMENT '商家用户表ID',
  `direction` int(2) DEFAULT '1' COMMENT '1:出售   2:购买',
  `pay_alipay` smallint(1) DEFAULT '0',
  `pay_wechat` smallint(1) DEFAULT '0',
  `pay_bank` smallint(1) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `legal_deal_send_seller_id_index` (`merchant_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='c2c信息发布表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_advertisement`
--

LOCK TABLES `c2c_advertisement` WRITE;
/*!40000 ALTER TABLE `c2c_advertisement` DISABLE KEYS */;
INSERT INTO `c2c_advertisement` VALUES (1,1,23,'sell',8.00,25555.00,25555.00,5000.00,10.00,'2025-04-20 09:04:48','香港玩家','USDT','CNY',20,7,2,0,0,1),(2,1,23,'sell',7.28,50000.00,50000.00,5000.00,5.00,'2025-04-20 09:08:59','香港玩家','USDT','CNY',20,7,1,0,0,1);
/*!40000 ALTER TABLE `c2c_advertisement` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_appeal`
--

DROP TABLE IF EXISTS `c2c_appeal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_appeal` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `img` varchar(255) DEFAULT NULL,
  `content` varchar(500) DEFAULT NULL,
  `uid` int(11) DEFAULT NULL,
  `account` varchar(100) DEFAULT NULL,
  `create_date` date DEFAULT NULL,
  `order_id` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_appeal`
--

LOCK TABLES `c2c_appeal` WRITE;
/*!40000 ALTER TABLE `c2c_appeal` DISABLE KEYS */;
/*!40000 ALTER TABLE `c2c_appeal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_currency`
--

DROP TABLE IF EXISTS `c2c_currency`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_currency` (
  `id` int(11) NOT NULL,
  `currency` varchar(30) DEFAULT NULL,
  `status` smallint(6) DEFAULT '1',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_currency`
--

LOCK TABLES `c2c_currency` WRITE;
/*!40000 ALTER TABLE `c2c_currency` DISABLE KEYS */;
/*!40000 ALTER TABLE `c2c_currency` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_merchant`
--

DROP TABLE IF EXISTS `c2c_merchant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_merchant` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL COMMENT '商家名称',
  `logo` varchar(255) DEFAULT NULL COMMENT '商家头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  `all_trade_amount` varchar(255) DEFAULT NULL COMMENT '总成交量',
  `all_trade_rate` decimal(8,2) DEFAULT NULL COMMENT '成交率',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
  `bond` decimal(10,2) DEFAULT NULL COMMENT '保证金',
  `uid` int(11) DEFAULT '0',
  `mobile` varchar(30) DEFAULT NULL,
  `bank_name` varchar(80) DEFAULT NULL,
  `true_name` varchar(30) DEFAULT NULL COMMENT '商家姓名',
  `ali_account` varchar(100) DEFAULT NULL,
  `wechat_account` varchar(100) DEFAULT NULL,
  `account` varchar(40) DEFAULT NULL COMMENT '商家在用户表账号',
  `join_date` datetime DEFAULT NULL,
  `block_date` datetime DEFAULT NULL,
  `bank_account` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_merchant`
--

LOCK TABLES `c2c_merchant` WRITE;
/*!40000 ALTER TABLE `c2c_merchant` DISABLE KEYS */;
INSERT INTO `c2c_merchant` VALUES (1,'香港玩家','https://rceexchange.co/upload/2025-04-20/1745138951424.jpg',1,NULL,NULL,'2025-04-20 08:49:59',5000.00,7,'1388888888','汇丰银行','黄鼠狼','488699','123','test','2025-04-20 16:52:11',NULL,'62587444');
/*!40000 ALTER TABLE `c2c_merchant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_msg`
--

DROP TABLE IF EXISTS `c2c_msg`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_msg` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `from_uid` int(11) DEFAULT NULL,
  `to_uid` int(11) DEFAULT NULL,
  `content` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_msg`
--

LOCK TABLES `c2c_msg` WRITE;
/*!40000 ALTER TABLE `c2c_msg` DISABLE KEYS */;
/*!40000 ALTER TABLE `c2c_msg` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `c2c_order`
--

DROP TABLE IF EXISTS `c2c_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `c2c_order` (
  `id` int(1) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL COMMENT '用户id',
  `merchant_id` int(11) DEFAULT NULL COMMENT '商家id',
  `create_date` timestamp NULL DEFAULT NULL COMMENT '日期',
  `amount` decimal(10,2) DEFAULT NULL COMMENT '交易量',
  `legal_currency` varchar(50) DEFAULT NULL COMMENT '法币',
  `status` int(5) DEFAULT '0' COMMENT '0:刚下单 1:已经付款   7:已经取消  8:已经确认收款',
  `advertisement_id` int(11) DEFAULT '0' COMMENT '广告id',
  `direction` int(3) DEFAULT '2',
  `price` decimal(10,2) DEFAULT NULL,
  `cny` decimal(10,2) DEFAULT NULL,
  `pay_time` datetime DEFAULT NULL,
  `confirm_receive_time` datetime DEFAULT NULL,
  `currency_name` varchar(30) DEFAULT NULL,
  `merchant_uid` int(11) DEFAULT '0',
  `order_no` varchar(50) DEFAULT NULL COMMENT '订单号',
  `pay_bank` smallint(1) DEFAULT '0',
  `pay_alipay` smallint(1) DEFAULT '0',
  `pay_wechat` smallint(1) DEFAULT '0',
  `account` varchar(50) DEFAULT NULL COMMENT '用户账号',
  `merchant` varchar(50) DEFAULT NULL COMMENT '商家名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `c2c_order`
--

LOCK TABLES `c2c_order` WRITE;
/*!40000 ALTER TABLE `c2c_order` DISABLE KEYS */;
INSERT INTO `c2c_order` VALUES (1,16,1,'2025-04-28 17:42:17',0.00,'CNY',0,0,1,7.28,0.00,NULL,NULL,'USDT',7,'C174586213727775',1,0,0,NULL,'香港玩家'),(2,14,1,'2026-09-14 00:34:10',137.36,'CNY',1,0,1,7.28,1000.00,'2026-09-14 08:35:04',NULL,'USDT',7,'C178934604951268',1,0,0,NULL,'香港玩家');
/*!40000 ALTER TABLE `c2c_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `coin`
--

DROP TABLE IF EXISTS `coin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `coin` (
  `id` int(11) DEFAULT NULL,
  `unit` varchar(255) NOT NULL,
  `logo` varchar(150) DEFAULT NULL,
  `name_cn` varchar(255) NOT NULL,
  `can_auto_withdraw` int(11) DEFAULT NULL,
  `can_recharge` int(11) DEFAULT NULL,
  `can_transfer` int(11) DEFAULT NULL,
  `can_withdraw` int(11) DEFAULT NULL,
  `cny_rate` double NOT NULL,
  `enable_rpc` int(11) DEFAULT NULL,
  `is_platform_coin` int(11) DEFAULT NULL,
  `max_tx_fee` double NOT NULL,
  `max_withdraw_amount` decimal(18,8) DEFAULT NULL COMMENT '最大提币数量',
  `min_tx_fee` double NOT NULL,
  `min_withdraw_amount` decimal(18,8) DEFAULT NULL COMMENT '最小提币数量',
  `sort` int(11) NOT NULL,
  `status` int(11) DEFAULT NULL,
  `usd_rate` double NOT NULL,
  `withdraw_threshold` decimal(18,8) DEFAULT NULL COMMENT '提现阈值',
  `has_legal` bit(1) NOT NULL DEFAULT b'0',
  `cold_wallet_address` varchar(255) DEFAULT NULL,
  `miner_fee` decimal(18,8) DEFAULT NULL COMMENT '矿工费',
  `withdraw_scale` int(11) DEFAULT '4' COMMENT '提币精度',
  `information` varchar(255) DEFAULT NULL,
  `infolink` varchar(255) DEFAULT NULL,
  `account_type` int(11) DEFAULT '0' COMMENT '币种账户类型',
  `deposit_address` varchar(255) DEFAULT NULL,
  `min_recharge_amount` decimal(18,8) DEFAULT NULL COMMENT '最小充值数量',
  `category` int(11) DEFAULT '0',
  `price` decimal(20,2) DEFAULT NULL,
  `changes` decimal(4,2) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  PRIMARY KEY (`name`) USING BTREE,
  KEY `unit` (`unit`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `coin`
--

LOCK TABLES `coin` WRITE;
/*!40000 ALTER TABLE `coin` DISABLE KEYS */;
INSERT INTO `coin` VALUES (68,'APT','/coin/apt.png','APT',0,1,1,1,0,0,0,5,100000.00000000,0.15,30.00000000,8,0,0,1.00000000,_binary '\0',NULL,NULL,0,'Ripple(瑞波)是世界上第一个开放的支付网络，通过这个支付网络可以转账任意一种货币，简便易行快捷，交易确认在几秒以内完成，交易费用几乎是零，没有所谓的跨行异地以及跨国支付费用。Ripple开放式支付系统是一个虚拟货币网络、未来的电子支付平台。','https://www.51mex.io/helpdetail?cate=3&id=12&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',1,NULL,1.00000000,0,NULL,NULL,'APT'),(88,'ATOM','/coin/atom.png','ATOM',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'ATOM'),(32,'BTC','/coin/new_icon_btc_64.png','比特权',0,0,1,0,0,0,0,10,100000.00000000,0.1,10.00000000,20,0,0,0.00000000,_binary '\0',NULL,NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'BItball'),(33,'EOS','/coin/new_icon_eos_64.png','比特币',0,1,1,1,0,1,0,0.01,5.00000000,0.001,0.00200000,3,1,0,0.10000000,_binary '\0','',0.00002000,4,'比特币（BitCoin）的概念最初由中本聪在2008年提出，根据中本聪的思路设计发布的开源软件以及建构其上的P2P网络。比特币是一种P2P形式的数字货币。点对点的传输意味着一个去中心化的支付系统。','https://www.51mex.io/helpdetail?cate=3&id=10&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,'',0.10000000,0,NULL,NULL,'Bitcoin'),(35,'ETH','/coin/new_icon_eth_64.png','ETH',0,1,1,1,0,1,0,0.01,1000.00000000,0.001,0.10000000,5,0,0,0.01000000,_binary '\0',NULL,NULL,0,'比特币现金（BitcoinCash）与比特币相同，是一种基于去中心化，采用点对点网络与共识主动性，开放源代码，以区块链作为底层技术的加密货货币。','https://www.51mex.io/helpdetail?cate=3&id=14&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'BitcoinCash'),(36,'XRP','/coin/new_icon_xrp_64.png','XRP',0,1,1,1,0,1,0,0.0008,1000.00000000,0.0005,0.20000000,6,0,0,0.00010000,_binary '\0',NULL,NULL,0,'BSV（Bitcoin Satoshi Vision）是遵循中本聪白皮书原始设计和协议稳定的比特币，实现原定的大规模链上扩容愿景，旨在成为全球通用的点对点电子现金与价值数据传输网络。','https://www.51mex.io/helpdetail?cate=3&id=42&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'BitcoinSV'),(75,'BLZ','/coin/blz.png','BLZ',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'BLZ'),(67,'BNB','/coin/1839.png','BNB',0,1,1,1,0,1,0,0.005,1000.00000000,0.001,0.20000000,10,0,0,0.00001000,_binary '\0',NULL,NULL,0,'莱特币 (Litecoin, LTC) 是受比特币(BitCoin, BTC) 的启发而推出的改进版数字货币，由一名曾任职于谷歌的程序员设计并编程实现 , 2011年11月9日发布运行。莱特币与比特币在技术上具有相同的实现原理，但莱特币的创造和转让基于一种开源的加密协议，不受到任何中央机构的管理。','https://www.51mex.io/helpdetail?cate=3&id=13&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.00010000,0,NULL,NULL,'BNB'),(37,'BCH','/coin/bch-64x64.png','BCH',0,1,1,1,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0','',NULL,0,'CBT','CBT',1,'safafsafdsaeqwefwqfadfasfsaf',NULL,0,NULL,NULL,'CBT'),(90,'CVC','/coin/CVC.png','CVC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'CVC'),(53,'DAM','/coin/dam.png','DAM',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'LTC','',0,'',5.00000000,0,NULL,NULL,'DAM'),(50,'DASH','/upload/20221024/67ea62ff416f467e4022b4e87f3fd590.png','DASH',0,1,1,1,0,1,0,0.0008,1000.00000000,0.0005,0.20000000,6,0,0,0.00010000,_binary '\0',NULL,NULL,0,'BSV（Bitcoin Satoshi Vision）是遵循中本聪白皮书原始设计和协议稳定的比特币，实现原定的大规模链上扩容愿景，旨在成为全球通用的点对点电子现金与价值数据传输网络。','https://www.51mex.io/helpdetail?cate=3&id=42&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'DASH'),(38,'DOGE','/coin/new_icon_doge_64.png','LTC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'LTC','',0,'',5.00000000,0,NULL,NULL,'DOGE'),(39,'ETC','/coin/new_icon_etc_64.png','ETC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'DTB'),(40,'FIL','/coin/new_icon_fil_64.png','FIL',0,1,1,1,0,0,0,1,10000.00000000,0.1,20.00000000,7,0,0,0.00100000,_binary '\0',NULL,NULL,0,'EOS是区块链奇才BM（Daniel Larimer）领导开发的类似操作系统的区块链架构平台，旨在实现分布式应用的性能扩展。EOS 提供帐户，身份验证，数据库，异步通信以及在数以百计的CPU或群集上的程序调度。','https://www.51mex.io/helpdetail?cate=3&id=15&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',1,NULL,0.10000000,0,NULL,NULL,'EOS'),(42,'SHIB','/coin/shib.png','SHIB',0,1,1,1,0,1,0,0.2,1000.00000000,0.01,0.10000000,4,0,0,0.01000000,_binary '\0',NULL,NULL,0,'Ethereum（以太坊）是一个平台和一种编程语言，使开发人员能够建立和发布下一代分布式应用。 Ethereum可以用来编程，分散，担保和交易任何事物：投票，域名，金融交易所，众筹，公司管理， 合同和大部分的协议，知识产权，还有得益于硬件集成的智能资产。','https://www.51mex.io/helpdetail?cate=3&id=11&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'Ethereum'),(44,'MASS','/coin/mass.png','MASS',0,1,1,1,0,0,0,10,10000.00000000,4,10.00000000,2,0,0,1.00000000,_binary '\0','',NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'EUSDT'),(80,'ICP','/coin/icp.png','ICP',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'ICP'),(87,'IMX','/coin/imx.png','IMX',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'IMX'),(77,'IOTA','/coin/IOTA.png','IOTA',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'IOTA'),(65,'LDO','/coin/ldo.png','LDO',0,1,1,1,0,1,0,0.2,1000.00000000,0.01,0.10000000,4,0,0,0.01000000,_binary '\0',NULL,NULL,0,'Ethereum（以太坊）是一个平台和一种编程语言，使开发人员能够建立和发布下一代分布式应用。 Ethereum可以用来编程，分散，担保和交易任何事物：投票，域名，金融交易所，众筹，公司管理， 合同和大部分的协议，知识产权，还有得益于硬件集成的智能资产。','https://www.51mex.io/helpdetail?cate=3&id=11&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'LDO'),(72,'LET','/coin/let.png','LET',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'LET'),(43,'SUN','/coin/sun.png','SUN',0,1,1,1,0,1,0,0.005,1000.00000000,0.001,0.20000000,10,0,0,0.00001000,_binary '\0',NULL,NULL,0,'莱特币 (Litecoin, LTC) 是受比特币(BitCoin, BTC) 的启发而推出的改进版数字货币，由一名曾任职于谷歌的程序员设计并编程实现 , 2011年11月9日发布运行。莱特币与比特币在技术上具有相同的实现原理，但莱特币的创造和转让基于一种开源的加密协议，不受到任何中央机构的管理。','https://www.51mex.io/helpdetail?cate=3&id=13&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.00010000,0,NULL,NULL,'Litecoin'),(48,'MASK','/coin/mask.png','MASK',0,1,1,1,0,1,0,0.01,5.00000000,0.001,0.00200000,3,1,0,0.10000000,_binary '\0','',0.00002000,4,'比特币（BitCoin）的概念最初由中本聪在2008年提出，根据中本聪的思路设计发布的开源软件以及建构其上的P2P网络。比特币是一种P2P形式的数字货币。点对点的传输意味着一个去中心化的支付系统。','https://www.51mex.io/helpdetail?cate=3&id=10&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,'',0.10000000,0,NULL,NULL,'MASK'),(79,'ORDI','/coin/aud.png','MATIC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'MATIC'),(85,'NEAR','/coin/near.png','NEAR',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'NEAR'),(84,'NZD',NULL,'NZD',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'NZD'),(45,'DOT','/coin/new_icon_dot_64.png','DOT',0,1,1,1,0,0,0,5,100000.00000000,0.15,30.00000000,8,0,0,1.00000000,_binary '\0',NULL,NULL,0,'Ripple(瑞波)是世界上第一个开放的支付网络，通过这个支付网络可以转账任意一种货币，简便易行快捷，交易确认在几秒以内完成，交易费用几乎是零，没有所谓的跨行异地以及跨国支付费用。Ripple开放式支付系统是一个虚拟货币网络、未来的电子支付平台。','https://www.51mex.io/helpdetail?cate=3&id=12&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',1,NULL,1.00000000,0,NULL,NULL,'Ripple'),(52,'SIC','/coin/sic.png','SIC',0,1,1,1,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0','',NULL,0,'SIC','SIC',1,'safafsafdsaeqwefwqfadfasfsaf',NULL,0,NULL,NULL,'SIC'),(66,'SOL','/coin/new_icon_sol_64.png','SOL',0,1,1,1,0,0,0,10,10000.00000000,4,10.00000000,2,0,0,1.00000000,_binary '\0','',NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'SOL'),(46,'ADA','/coin/new_icon_ada_64.png','ADA',0,0,1,0,0,0,0,0.05,100.00000000,0.01,1.00000000,0,0,0,NULL,_binary '\0',NULL,NULL,0,'TEST','',1,'1111',100.00000000,0,NULL,NULL,'TEST'),(59,'TRX','/upload/20230409/aa63411665bfc39e4e57f124364a65d0.png','TRX',0,1,1,1,0,0,0,1,10000.00000000,0.1,20.00000000,7,0,0,0.00100000,_binary '\0',NULL,NULL,0,'EOS是区块链奇才BM（Daniel Larimer）领导开发的类似操作系统的区块链架构平台，旨在实现分布式应用的性能扩展。EOS 提供帐户，身份验证，数据库，异步通信以及在数以百计的CPU或群集上的程序调度。','https://www.51mex.io/helpdetail?cate=3&id=15&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',1,NULL,0.10000000,0,NULL,NULL,'TRX'),(57,'USDC','/coin/usdc.png','USDC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'USDC'),(23,'USDT','','USDT',0,1,1,1,6.71,1,0,10,100000.00000000,4,10.00000000,1,0,1,1.00000000,_binary '\0','0xeEAc71040c749a3D632A8Fd7f966a1e98FA23323',NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'USDT'),(76,'WTC','/coin/wtc.png','WTC',0,0,1,0,0,0,0,0,NULL,0,NULL,0,0,0,NULL,_binary '\0',NULL,NULL,0,'','',1,'',10.00000000,0,NULL,NULL,'WTC'),(70,'XLM','/coin/xlm.png','XLM',0,1,1,1,6.71,1,0,10,100000.00000000,4,10.00000000,1,0,1,1.00000000,_binary '\0','0xeEAc71040c749a3D632A8Fd7f966a1e98FA23323',NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'XLM'),(69,'XMR','/coin/xmr.png','XMR',0,0,1,0,0,0,0,0.05,100.00000000,0.01,1.00000000,0,0,0,NULL,_binary '\0',NULL,NULL,0,'XMR','',1,'1111',100.00000000,0,NULL,NULL,'XMR'),(49,'XRT','/coin/xrt.png','XRT',0,1,1,1,0,1,0,0.01,1000.00000000,0.001,0.10000000,5,0,0,0.01000000,_binary '\0',NULL,NULL,0,'比特币现金（BitcoinCash）与比特币相同，是一种基于去中心化，采用点对点网络与共识主动性，开放源代码，以区块链作为底层技术的加密货货币。','https://www.51mex.io/helpdetail?cate=3&id=14&cateTitle=%E5%B8%81%E7%A7%8D%E8%B5%84%E6%96%99',0,NULL,0.01000000,0,NULL,NULL,'XRT'),(71,'YFI','/coin/YFI.png','YFI',0,0,1,0,0,0,0,10,100000.00000000,0.1,10.00000000,20,0,0,0.00000000,_binary '\0',NULL,NULL,0,'','',0,'',1.00000000,0,NULL,NULL,'YFI');
/*!40000 ALTER TABLE `coin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `collect_symbol`
--

DROP TABLE IF EXISTS `collect_symbol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `collect_symbol` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `add_time` varchar(255) DEFAULT NULL,
  `member_id` bigint(20) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `currency_id` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `collect_symbol`
--

LOCK TABLES `collect_symbol` WRITE;
/*!40000 ALTER TABLE `collect_symbol` DISABLE KEYS */;
INSERT INTO `collect_symbol` VALUES (1,'2025-04-18 23:38:55',3,'RUSK/USDT',0),(2,'2025-04-24 16:35:04',15,'RUSK/USDT',0),(4,'2025-04-26 15:24:18',16,'RUSK/USDT',0);
/*!40000 ALTER TABLE `collect_symbol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contract_coin`
--

DROP TABLE IF EXISTS `contract_coin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_coin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `base_coin_scale` int(11) NOT NULL,
  `base_symbol` varchar(255) DEFAULT NULL,
  `close_fee` decimal(18,8) DEFAULT '0.00010000' COMMENT '平仓手续费',
  `coin_scale` int(11) NOT NULL,
  `coin_symbol` varchar(255) DEFAULT NULL,
  `enable` int(11) DEFAULT '1' COMMENT '状态',
  `enable_market_buy` int(11) DEFAULT '1' COMMENT '是否启用市价开仓做多',
  `enable_market_sell` int(11) DEFAULT '1' COMMENT '是否启用市价开仓做空',
  `enable_open_buy` int(11) DEFAULT '1' COMMENT '是否允许开仓做多',
  `enable_open_sell` int(11) DEFAULT '1' COMMENT '是否允许开仓做空',
  `enable_trigger_entrust` int(11) DEFAULT '1' COMMENT '是否启用开仓计划委托',
  `exchangeable` int(11) DEFAULT '1' COMMENT '是否可交易',
  `fee_percent` decimal(18,8) DEFAULT '0.00100000' COMMENT '隔夜费率',
  `interval_hour` int(11) DEFAULT '1' COMMENT '点差类型',
  `leverage` varchar(255) DEFAULT NULL,
  `leverage_type` int(11) DEFAULT '1' COMMENT '点差类型',
  `maintenance_margin_rate` decimal(18,8) DEFAULT '0.00500000' COMMENT '维持保证金率',
  `maker_fee` decimal(18,8) DEFAULT '0.00010000' COMMENT '平多手续费',
  `max_share` decimal(18,8) DEFAULT '1000.00000000' COMMENT '最大手数',
  `min_share` decimal(18,8) DEFAULT '1.00000000' COMMENT '最小手数',
  `name` varchar(255) DEFAULT NULL,
  `open_fee` decimal(18,8) DEFAULT '0.00010000' COMMENT '开仓手续费',
  `share_number` decimal(18,8) DEFAULT NULL COMMENT '单位手数',
  `sort` int(11) NOT NULL,
  `spread` decimal(18,8) DEFAULT NULL COMMENT '点差',
  `spread_type` int(11) DEFAULT '1' COMMENT '点差类型',
  `symbol` varchar(255) DEFAULT NULL,
  `taker_fee` decimal(18,8) DEFAULT '0.00010000' COMMENT '平空手续费',
  `total_close_fee` decimal(26,8) DEFAULT NULL COMMENT '合约总平仓手续费',
  `total_loss` decimal(26,8) DEFAULT NULL COMMENT '合约平台亏损',
  `total_open_fee` decimal(26,8) DEFAULT NULL COMMENT '合约总开仓手续费',
  `total_profit` decimal(26,8) DEFAULT NULL COMMENT '合约平台盈利',
  `type` int(11) DEFAULT '0' COMMENT '合约类型',
  `visible` int(11) DEFAULT '1' COMMENT '前台可见状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1006 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contract_coin`
--

LOCK TABLES `contract_coin` WRITE;
/*!40000 ALTER TABLE `contract_coin` DISABLE KEYS */;
INSERT INTO `contract_coin` VALUES (1,4,'USDT',0.00010000,4,'BTC',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,99999999.00000000,1.00000000,'BTC/USDT',0.00010000,0.00100000,1,0.00000000,0,'BTC/USDT',0.00010000,18272.27000460,651473.01269973,18372.68107517,2987213.02211700,0,1),(2,4,'USDT',0.00010000,4,'ETH',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'ETH/USDT',0.00010000,100.00000000,1,0.00000000,0,'ETH/USDT',0.00010000,0.00000000,0.00000000,0.02000000,0.00000000,0,1),(3,4,'USDT',0.00010000,4,'LTC',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'LTC/USDT',0.00010000,100.00000000,1,0.00000000,0,'LTC/USDT',0.00010000,0.00000000,0.00000000,0.01000000,0.00000000,0,1),(5,2,'USDT',0.00010000,2,'FIL',1,1,1,1,1,1,1,0.02000000,1,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'FIL/USDT',0.00010000,100.00000000,1,0.00000000,0,'FIL/USDT',0.00010000,0.00000000,0.00000000,0.00000000,0.00000000,0,1),(6,2,'USDT',0.00010000,2,'TRUMP',1,1,1,1,1,1,1,0.02000000,1,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'TRUMP/USDT',0.00010000,100.00000000,1,0.00000000,0,'TRUMP/USDT',0.00010000,0.00000000,0.00000000,0.00000000,0.00000000,0,1),(888,4,'USDT',0.00010000,4,'USDT',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,99999999.00000000,1.00000000,'USDT',0.00010000,0.00100000,1,0.00000000,0,'USDT/USDT',0.00010000,18272.27000010,651473.01269973,18372.39001170,2987213.02211700,0,1),(1001,4,'USDT',0.00010000,4,'LSH',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,99999999.00000000,1.00000000,'LSH',0.00010000,0.00100000,1,0.00000000,0,'LSH/USDT',0.00010000,18272.27000460,651473.01269973,18372.68107517,2987213.02211700,0,0),(1002,4,'USDT',0.00010000,4,'TRX',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'TRX',0.00010000,100.00000000,1,0.00000000,0,'TRX/USDT',0.00010000,0.00000000,0.00000000,0.02000000,0.00000000,0,1),(1003,4,'USDT',0.00010000,4,'BNB',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'BNB/USDT',0.00010000,0.01000000,1,0.00000000,0,'BNB/USDT',0.00010000,0.00000000,0.00000000,0.01000000,0.00000000,0,1),(1004,2,'USDT',0.00000000,2,'ORDI',1,1,1,1,1,1,1,0.02000000,1,'100',2,0.00500000,0.00010000,1000.00000000,1.00000000,'ORDI/USDT',0.01000000,10.00000000,1,0.00000000,0,'ORDI/USDT',0.00010000,0.00000000,0.00000000,0.00000000,0.00000000,0,1),(1005,4,'USDT',0.00010000,4,'UNI',1,1,1,1,1,1,1,0.02000000,8,'100',2,0.00500000,0.00010000,99999999.00000000,1.00000000,'UNI/USDT',0.00010000,0.00100000,1,0.00000000,0,'UNI/USDT',0.00010000,18272.27000010,651473.01269973,18372.39001170,2987213.02211700,0,1);
/*!40000 ALTER TABLE `contract_coin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contract_option_order`
--

DROP TABLE IF EXISTS `contract_option_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_option_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `base_symbol` varchar(255) DEFAULT NULL,
  `bet_amount` decimal(18,8) DEFAULT NULL COMMENT '投注金额',
  `coin_symbol` varchar(255) DEFAULT NULL,
  `create_time` bigint(20) DEFAULT NULL,
  `direction` int(11) DEFAULT '1' COMMENT '方向',
  `fee` decimal(18,8) DEFAULT NULL COMMENT '手续费',
  `member_id` bigint(20) DEFAULT NULL,
  `option_id` bigint(20) DEFAULT NULL,
  `option_no` int(11) DEFAULT '0' COMMENT '合约序号',
  `result` int(11) DEFAULT '1' COMMENT '参与结果',
  `reward_amount` decimal(18,8) DEFAULT NULL COMMENT '胜利奖金',
  `status` int(11) DEFAULT '1' COMMENT '订单状态',
  `symbol` varchar(255) DEFAULT NULL,
  `win_fee` decimal(18,8) DEFAULT NULL COMMENT '抽水',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contract_option_order`
--

LOCK TABLES `contract_option_order` WRITE;
/*!40000 ALTER TABLE `contract_option_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `contract_option_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contract_order_entrust`
--

DROP TABLE IF EXISTS `contract_order_entrust`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_order_entrust` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `base_symbol` varchar(255) DEFAULT NULL,
  `close_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `coin_symbol` varchar(255) DEFAULT NULL,
  `contract_id` bigint(20) DEFAULT NULL,
  `contract_order_entrust_id` varchar(255) DEFAULT NULL,
  `create_time` bigint(20) DEFAULT NULL,
  `current_price` decimal(18,6) DEFAULT NULL COMMENT '当前价',
  `direction` int(11) DEFAULT '1' COMMENT '方向',
  `entrust_price` decimal(19,2) DEFAULT NULL,
  `entrust_type` int(11) DEFAULT '0' COMMENT '委托订单类型',
  `is_blast` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `is_from_spot` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `member_id` bigint(20) DEFAULT NULL,
  `open_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `patterns` int(11) DEFAULT '1' COMMENT '仓位模式',
  `principal_amount` decimal(18,8) DEFAULT NULL COMMENT '本金数量',
  `principal_unit` varchar(255) DEFAULT NULL,
  `profit_and_loss` decimal(18,2) DEFAULT NULL COMMENT '盈亏',
  `share_number` decimal(18,8) DEFAULT NULL COMMENT '合约面值',
  `status` int(11) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `traded_price` decimal(19,2) DEFAULT NULL,
  `traded_volume` decimal(18,6) DEFAULT NULL COMMENT '委托数量',
  `trigger_price` decimal(19,2) DEFAULT NULL,
  `triggering_time` bigint(20) DEFAULT NULL,
  `type` int(11) DEFAULT NULL COMMENT '0：市价 1：限价 2：计划委托',
  `volume` decimal(18,8) DEFAULT NULL COMMENT '委托数量',
  `is_agree` int(11) DEFAULT '0' COMMENT '是否同意协议',
  `is_reward` int(11) DEFAULT '0' COMMENT '是否已返佣',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `leverage` int(5) DEFAULT '1' COMMENT '杠杆倍数  ',
  `category` int(5) DEFAULT '0' COMMENT '0:虚拟币 1：股票 2：外汇 3：其他待定',
  `target_profit_price` decimal(10,2) DEFAULT NULL COMMENT '止盈价',
  `stop_loss_price` decimal(10,2) DEFAULT NULL COMMENT '止损价',
  `open_price` decimal(10,2) DEFAULT NULL COMMENT '开仓价',
  `close_price` decimal(10,2) DEFAULT NULL COMMENT '平仓价',
  `overnight_money` decimal(10,2) DEFAULT NULL COMMENT '过夜费',
  `close_status` int(1) DEFAULT '0' COMMENT '1：已经平仓   0：没有平仓',
  `orignal_symbol` varchar(20) DEFAULT NULL COMMENT '原始平台币',
  `trader_uid` int(11) DEFAULT '0' COMMENT '跟单交易员uid',
  `trader_order_type` int(5) DEFAULT '0' COMMENT '0:普通订单  1：交易员订单   2：其他跟随的订单',
  `account` varchar(50) DEFAULT NULL,
  `copy_id` int(11) DEFAULT '0' COMMENT '跟随哪个订单Id',
  `blast_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contract_order_entrust`
--

LOCK TABLES `contract_order_entrust` WRITE;
/*!40000 ALTER TABLE `contract_order_entrust` DISABLE KEYS */;
INSERT INTO `contract_order_entrust` VALUES (1,NULL,NULL,'BTC',1,'S174725055540268',1747250555407,103587.310000,0,0.00,0,1,0,17,0.40,1,20.00000000,'USDT',0.00,NULL,4,'BTC',0.00,0.000000,0.00,0,0,2000.00000000,0,0,'2025-05-14 19:22:35',100,0,0.00,NULL,103587.31,NULL,0.00,1,'',0,0,'472504519@qq.com',0,'2025-05-15 09:53:12'),(2,NULL,NULL,'BTC',1,'S175025056382074',1750250563823,104519.050000,0,0.00,0,0,0,33,0.00,1,0.13000000,'USDT',0.00,NULL,4,'BTC',0.00,40.000000,0.00,0,0,40.00000000,0,0,'2025-06-18 12:42:43',303,0,0.00,NULL,104519.05,NULL,0.00,1,'',0,0,'abc202201tatq@gmail.com',0,NULL);
/*!40000 ALTER TABLE `contract_order_entrust` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `copy_trader`
--

DROP TABLE IF EXISTS `copy_trader`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `copy_trader` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` int(2) DEFAULT '0',
  `uid` int(11) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `nickname` varchar(100) DEFAULT NULL,
  `earning_rate` decimal(4,2) DEFAULT NULL,
  `win_rate` decimal(4,2) DEFAULT NULL,
  `followers_count` int(10) DEFAULT '0',
  `join_time` bigint(20) DEFAULT '0',
  `coins` varchar(100) DEFAULT NULL,
  `follower_lever` int(4) DEFAULT '1',
  `tran_count` int(10) DEFAULT '0',
  `trader_category` smallint(1) DEFAULT '0',
  `remarks` varchar(80) DEFAULT NULL,
  `avatar` varchar(200) DEFAULT NULL,
  `introduction` varchar(400) DEFAULT NULL,
  `pledge` decimal(10,2) DEFAULT NULL,
  `account` varchar(80) DEFAULT NULL COMMENT '账号：一般就是email',
  `block_date` datetime DEFAULT NULL,
  `join_date` datetime DEFAULT NULL,
  `income` decimal(10,2) DEFAULT NULL,
  `total_rate` decimal(6,2) NOT NULL COMMENT '累计收益率',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `copy_trader`
--

LOCK TABLES `copy_trader` WRITE;
/*!40000 ALTER TABLE `copy_trader` DISABLE KEYS */;
/*!40000 ALTER TABLE `copy_trader` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `copy_trader_member`
--

DROP TABLE IF EXISTS `copy_trader_member`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `copy_trader_member` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `uid` int(11) DEFAULT '0' COMMENT '用户id',
  `trader_id` int(11) DEFAULT NULL COMMENT '交易员表id',
  `trader_uid` int(11) DEFAULT '0' COMMENT '交易员对应的uid',
  `create_date` datetime DEFAULT NULL COMMENT '申请跟单时间',
  `follower_category` int(3) DEFAULT '0' COMMENT '0：固定金额   1：固定比例',
  `all_invest_amount` decimal(10,2) DEFAULT NULL COMMENT '投资金额',
  `amount_per_order` decimal(10,2) DEFAULT NULL COMMENT '每单投资金额',
  `sl` decimal(10,2) DEFAULT NULL,
  `tp` decimal(10,2) DEFAULT NULL,
  `account` varchar(255) DEFAULT NULL COMMENT '用户账号',
  `category` int(3) DEFAULT '0' COMMENT '0:虚拟币 1：外汇 2：股票 3：其他待定',
  `status` smallint(3) DEFAULT '1' COMMENT '1：正常     7:取消',
  `balance` decimal(10,2) DEFAULT NULL COMMENT '默认all_invest_amount  每次跟单减去跟单金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `copy_trader_member`
--

LOCK TABLES `copy_trader_member` WRITE;
/*!40000 ALTER TABLE `copy_trader_member` DISABLE KEYS */;
INSERT INTO `copy_trader_member` VALUES (4,600856,3,600840,'2025-02-02 21:28:07',0,200.00,10.00,0.00,0.00,NULL,0,1,NULL);
/*!40000 ALTER TABLE `copy_trader_member` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `currency`
--

DROP TABLE IF EXISTS `currency`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `currency` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `clone_name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '克隆名称',
  `qrcode` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商家二维码',
  `address` varchar(1000) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商家地址',
  `get_address` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `sort` int(11) NOT NULL DEFAULT '0',
  `logo` varchar(3000) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `make_wallet` int(11) DEFAULT NULL,
  `create_time` int(11) NOT NULL DEFAULT '0',
  `status` tinyint(4) NOT NULL DEFAULT '0',
  `can_auto_withdraw` int(2) DEFAULT '0' COMMENT '区块高度',
  `can_withdraw` tinyint(4) DEFAULT '0' COMMENT '是否提现 1是 0 否',
  `can_recharge` tinyint(4) DEFAULT '0' COMMENT '是否充值 1是 0 否',
  `can_transfer` tinyint(4) DEFAULT '0' COMMENT '是否划转',
  `min_recharge_number` tinyint(4) DEFAULT '0' COMMENT '最小充币数量',
  `decimal_scale` decimal(20,4) DEFAULT NULL,
  `min_tx_fee` decimal(23,4) DEFAULT NULL COMMENT '最小提币数量',
  `max_tx_fee` decimal(22,4) DEFAULT NULL COMMENT '最大提币数量',
  `cny_rate` decimal(10,4) DEFAULT NULL COMMENT '费率',
  `is_lever` tinyint(4) NOT NULL DEFAULT '0' COMMENT '是否杠杆币 0否 1是',
  `is_legal` tinyint(4) NOT NULL DEFAULT '0' COMMENT '是否法币 0否 1是',
  `is_match` tinyint(4) NOT NULL DEFAULT '0' COMMENT '是否撮合交易 0否 1是',
  `show_legal` tinyint(4) NOT NULL DEFAULT '0' COMMENT '是否显示法币商家 0否 1是',
  `chain_fee` tinyint(4) DEFAULT '0' COMMENT '链上手续费',
  `type` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '基于哪个区块链',
  `black_limt` int(11) NOT NULL DEFAULT '0' COMMENT '币种黑名单限制数量',
  `infolink` text COLLATE utf8mb4_unicode_ci,
  `is_mining` tinyint(4) DEFAULT '0' COMMENT '是否交易挖矿',
  `enable_rpc` int(11) DEFAULT '0',
  `liberate_rate` decimal(20,4) DEFAULT NULL COMMENT '每次释放交易百分比',
  `day_liberate_rate` decimal(20,4) DEFAULT NULL COMMENT '每天最多释放总金额百分比',
  `deposit_address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `total_account` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `is_micro` tinyint(4) DEFAULT '0' COMMENT '是否秒合约币 0否 1是',
  `open_microtrade` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `price` decimal(20,6) DEFAULT NULL,
  `parent_id` int(11) DEFAULT NULL,
  `insurancable` tinyint(3) unsigned NOT NULL DEFAULT '0' COMMENT '是否可买保险',
  `micro_trade_fee` decimal(10,2) DEFAULT NULL COMMENT '微交易手续费%',
  `micro_min` decimal(20,8) DEFAULT NULL COMMENT '最小下单数量',
  `micro_max` decimal(20,8) DEFAULT NULL COMMENT '最大下单数量',
  `micro_holdtrade_max` int(11) NOT NULL DEFAULT '0' COMMENT '最大持仓笔数',
  `account_type` int(11) DEFAULT '0' COMMENT '显示划转',
  `isnew` smallint(1) DEFAULT '0',
  `is_earn` smallint(1) DEFAULT '0',
  `display_home` int(2) DEFAULT NULL COMMENT '1：显示在首页  0：不显示在首页',
  `spread` decimal(18,8) DEFAULT '1.00000000',
  `spread_type` int(2) DEFAULT NULL,
  `withdraw_scale` int(5) DEFAULT '2',
  `category` int(3) DEFAULT '0',
  `min_recharge_amount` decimal(18,8) DEFAULT NULL,
  `changes` decimal(10,2) DEFAULT NULL,
  `is_platform_coin` smallint(1) DEFAULT '0',
  `max_withdraw_amount` decimal(10,2) DEFAULT NULL,
  `min_withdraw_amount` decimal(10,2) DEFAULT NULL,
  `is_display` smallint(1) DEFAULT '1',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=980 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `currency`
--

LOCK TABLES `currency` WRITE;
/*!40000 ALTER TABLE `currency` DISABLE KEYS */;
INSERT INTO `currency` VALUES (1,'AGLD',NULL,NULL,NULL,'',10,'',NULL,0,0,0,0,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,1,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(23,'USDT','USDT',NULL,NULL,'',10000,'/coin/icon-USDT.png',0,0,1,0,1,1,0,0,18.0000,1.0000,9999999999.0000,0.1000,1,1,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'31','',1,NULL,1.000000,0,0,0.00,1.00000000,10000000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(32,'BTC','',NULL,NULL,'',1,'/coin/btc.png',0,1576243111,1,0,1,1,1,1,18.0000,0.0001,0.0000,1.0000,1,1,1,0,0,'btc',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,19491.220000,0,0,0.00,0.00000000,1000000.00000000,10,1,0,1,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(33,'EOS','',NULL,NULL,'',12,'/coin/new_icon_eos_64.png',0,1576243372,1,0,1,1,0,0,18.0000,100.0000,0.0000,1.0000,0,0,1,0,0,'btc',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,0.000000,0,1,0.00,0.00000000,1000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(35,'ETH','',NULL,NULL,'',2,'/coin/new_icon_eth_64.png',0,1577417066,1,0,1,1,1,1,18.0000,0.0100,0.0000,1.0000,1,1,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,0.000000,0,1,0.00,0.00000000,1000000.00000000,10,1,0,1,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(36,'LINK','',NULL,NULL,'',14,'/coin/new_icon_xrp_64.png',0,1577417237,1,0,1,1,0,0,18.0000,2.0000,0.0000,2.0000,0,0,1,0,0,'btc',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,0.399700,0,1,1.00,0.00000000,1000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(37,'BCH','',NULL,NULL,'',10,'/coin/bch-64x64.png',0,1577417377,1,0,1,1,0,0,18.0000,3.0000,0.0000,2.0000,0,0,1,0,0,'btc',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,113.040000,0,1,1.00,1.00000000,1000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(38,'LTC','',NULL,NULL,'',4,'/coin/ltc.png',0,1577417599,1,0,1,1,0,0,18.0000,1.0000,0.0000,1.0000,0,0,1,0,0,'btc',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,0.000000,0,1,0.00,0.00000000,1000000.00000000,10,0,0,1,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(39,'ETC','',NULL,NULL,'',11,'/coin/new_icon_etc_64.png',0,1601717374,1,0,1,1,0,0,18.0000,5.0000,10000.0000,2.0000,0,0,1,0,0,'eth',0,NULL,0,0,0.0000,0.0000,'',NULL,1,NULL,20.068900,0,1,0.00,0.00000000,1000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(40,'FIL','',NULL,NULL,'',7,'/coin/new_icon_fil_64.png',0,0,1,0,1,1,0,0,18.0000,1.0000,10000.0000,2.0000,1,0,1,0,1,'eostoken',0,NULL,0,0,0.0000,0.0000,'123123123','',1,NULL,0.000000,0,0,0.00,1.00000000,10000.00000000,1000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(42,'SHIB','',NULL,NULL,'',12,'/coin/shib.png',0,0,1,0,1,1,0,0,18.0000,1.0000,10000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'5','',1,NULL,0.000000,0,0,0.00,0.00000000,100000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(43,'SUN','',NULL,NULL,'',16,'/coin/sun.png',0,0,1,0,0,0,0,0,18.0000,1.0000,1000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'8','',1,NULL,0.000000,0,0,0.00,0.00000000,10000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(44,'MASS','',NULL,NULL,'',18,'/coin/mass.png',0,0,1,0,0,0,0,0,18.0000,1.0000,1000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'9','',1,NULL,0.000000,0,0,0.00,1.00000000,100000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(45,'DOT','',NULL,NULL,'',8,'/coin/new_icon_dot_64.png',0,0,1,0,1,1,0,0,18.0000,1.0000,100000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'15','',1,NULL,0.000000,0,0,0.00,1.00000000,10000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(46,'ADA','',NULL,NULL,'',5,'/coin/new_icon_ada_64.png',0,0,1,0,1,1,0,0,18.0000,1.0000,1000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'18','',1,NULL,0.000000,0,0,0.00,1.00000000,10000000.00000000,10000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(47,'DOGE','',NULL,NULL,'',8,'/coin/new_icon_doge_64.png',0,0,1,0,1,1,0,0,18.0000,1.0000,10000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'19','',1,NULL,0.000000,0,0,0.00,1.00000000,10000000.00000000,10000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(48,'MASK','',NULL,NULL,'',1877,'/coin/mask.png',0,0,1,0,1,1,0,0,18.0000,1.0000,100000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'20','',1,NULL,0.000000,0,0,0.00,1.00000000,100000000.00000000,10000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(49,'XRT','',NULL,NULL,'',2112,'/coin/xrt.png',0,0,1,0,0,0,0,0,18.0000,1.0000,1000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'22','',1,NULL,0.000000,0,0,0.00,1.00000000,10000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(50,'DASH','',NULL,NULL,'',19,'/coin/dash.png',0,0,1,0,1,1,0,0,18.0000,1.0000,100000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'24','',1,NULL,0.000000,0,0,0.00,1.00000000,100000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(52,'SIC','',NULL,NULL,'',2432,'/coin/sic.png',0,0,1,0,0,0,0,0,18.0000,1.0000,1000000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'28','',1,NULL,0.000000,0,0,0.00,1.00000000,100000000.00000000,100000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(53,'DAM','',NULL,NULL,'',290,'/coin/dam.png',0,0,1,0,0,0,0,0,18.0000,1.0000,100000000.0000,0.1000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'29','',1,NULL,0.000000,0,0,0.00,0.00000000,100000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(57,'USDC','',NULL,NULL,'',20,'/coin/usdc.png',0,0,1,0,0,0,1,0,18.0000,1.0000,100.0000,0.1000,1,1,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,1.000000,0,0,0.00,1.00000000,10.00000000,10000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(59,'TRX','',NULL,NULL,'',3,'/coin/trx.png',0,0,1,0,1,1,0,0,18.0000,1.0000,100000.0000,1.0000,0,1,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.055200,0,0,0.00,1.00000000,1000000.00000000,1,0,0,1,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(65,'LDO','',NULL,NULL,'',31,'/coin/ldo.png',0,0,1,0,0,0,0,0,19.0000,5.0000,40000000.0000,2.0000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'0xBBbbCA6A901c926F240b89EacB641d8Aec7AEafD','',1,NULL,0.247300,0,1,0.00,0.00000000,40000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(66,'SOL','',NULL,NULL,'',9,'/coin/new_icon_sol_64.png',0,0,1,0,1,1,0,0,4.0000,0.1000,10000000.0000,2.0000,1,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,14.640000,0,1,0.00,0.00000000,10000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(67,'BNB','',NULL,NULL,'',4,'/coin/1839.png',0,0,1,0,1,1,0,0,18.0000,1.0000,10000000.0000,1.0000,1,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'6','',1,NULL,0.000000,0,0,0.00,0.00000000,1000000.00000000,1000000,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(68,'APT','',NULL,NULL,'',13,'/coin/apt.png',0,0,1,0,1,1,0,0,18.0000,0.1000,100000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,40.176900,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(69,'XMR','',NULL,NULL,'',23,'/coin/xmr.png',0,0,1,0,0,0,0,0,18.0000,0.0100,1000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,122.600000,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(70,'XLM','',NULL,NULL,'',32,'/coin/xlm.png',0,0,1,0,0,0,0,0,18.0000,10.0000,10000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.089200,0,0,0.00,0.00000000,10000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(71,'YFI','',NULL,NULL,'',35,'/coin/YFI.png',0,0,1,0,0,0,0,0,18.0000,0.0010,10000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,6457.590000,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(72,'LET','',NULL,NULL,'',200,'/coin/let.png',0,0,1,0,0,0,0,0,6.0000,10000.0000,100000000000.0000,1.0000,0,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'0xfa3118b34522580c35ae27f6cf52da1dbb756288','',1,NULL,0.000690,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(73,'AVAX','',NULL,NULL,'',33,'/coin/avax.png',0,0,1,0,1,1,0,0,18.0000,2000.0000,10000000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.001100,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(75,'BLZ','',NULL,NULL,'',22,'/coin/blz.png',0,0,1,0,0,0,0,0,18.0000,20.0000,200000000.0000,2.0000,0,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'0x5732046A883704404F284Ce41FfADd5b007FD668','',1,NULL,0.061700,0,1,0.00,0.00000000,10000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(76,'WTC','',NULL,NULL,'',250,'/coin/wtc.png',0,0,1,0,0,0,0,0,18.0000,10.0000,100000000.0000,2.0000,0,0,1,0,0,'erc20',0,NULL,0,0,0.0000,0.0000,'0xb7cB1C96dB6B22b0D3d9536E0108d062BD488F74','',1,NULL,0.218500,0,1,0.00,0.00000000,10000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(77,'IOTA','',NULL,NULL,'',15,'/coin/IOTA.png',0,0,1,0,0,0,0,0,18.0000,10.0000,100000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.216300,0,1,0.00,0.00000000,100000000.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(79,'ORDI','',NULL,NULL,'',27,'/coin/ordi.png',0,0,1,0,0,0,0,0,18.0000,1.0000,1000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.675300,0,0,0.00,0.00000000,0.00000000,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(80,'ICP','',NULL,NULL,'',28,'/coin/icp.png',0,0,1,0,0,0,0,0,18.0000,1.0000,10000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,1.058460,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(81,'VND','',NULL,NULL,'',302,'/coin/EUR.png',0,0,1,0,0,0,0,0,18.0000,1.0000,10000000.0000,2.0000,0,1,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,1.041600,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(82,'THB','',NULL,NULL,'',303,'/coin/GBP.png',0,0,1,0,0,0,0,0,18.0000,1.0000,10000000.0000,2.0000,0,1,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,1.209200,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(84,'IDR','',NULL,NULL,'',305,'/coin/NZD.png',0,0,1,0,0,0,0,0,18.0000,10.0000,10000000.0000,2.0000,0,1,0,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,0.625000,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(85,'NEAR','',NULL,NULL,'',29,'/coin/near.png',0,0,1,0,0,0,0,0,18.0000,2.0000,10000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.726900,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(87,'IMX','',NULL,NULL,'',34,'/coin/imx.png',0,0,1,0,0,0,0,0,18.0000,20.0000,100000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.051730,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(88,'ATOM','',NULL,NULL,'',30,'/coin/atom.png',0,0,1,0,0,0,0,0,18.0000,20.0000,100000000.0000,2.0000,0,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.053790,0,0,0.00,0.00000000,0.00000000,0,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(90,'CVC','',NULL,NULL,'',26,'/coin/CVC.png',0,0,1,0,0,0,0,0,18.0000,20.0000,10000000.0000,2.0000,1,0,1,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',1,NULL,0.099400,0,1,0.00,0.00000000,100000000.00000000,10,0,0,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(92,'TUSD','',NULL,NULL,'',24,'/coin/tusd.png',0,0,1,0,0,0,0,0,18.0000,1.0000,0.0000,1.0000,1,0,1,0,0,'',0,NULL,0,0,NULL,NULL,'','',1,NULL,1.000000,0,0,0.00,1.00000000,100000.00000000,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(93,'HBAR','',NULL,NULL,'',25,'/coin/hbar.png',0,0,1,0,0,0,0,0,18.0000,1.0000,0.0000,1.0000,1,0,1,0,0,'',0,NULL,0,0,NULL,NULL,'','',1,NULL,1.000000,0,1,0.00,0.00000000,NULL,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(94,'HC','DENT',NULL,NULL,'',8,'/coin/rusk.jpg',1,0,1,0,1,1,0,0,18.0000,1.0000,1000000000.0000,1.0000,1,1,1,0,0,'btc',0,NULL,0,0,NULL,NULL,'','',1,NULL,1.000000,0,0,0.00,0.00100000,999999999999.00000000,1000,0,1,1,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(100,'TRUMP',NULL,NULL,NULL,'',6,'/coin/trump.png',1,0,1,0,1,1,0,0,0.0000,0.0000,999999.0000,0.0000,0,1,0,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,0.000000,0,0,0.00,0.00000000,0.00000000,0,0,0,0,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(101,'EUR',NULL,NULL,NULL,'',0,'',1,0,0,0,0,0,0,0,0.0000,0.0000,999999.0000,0.0000,0,1,0,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,0.000000,0,0,0.00,0.00000000,0.00000000,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(102,'GBP',NULL,NULL,NULL,'',0,'',1,0,1,0,0,0,0,0,0.0000,0.0000,999999.0000,0.0000,0,1,0,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,0.000000,0,0,0.00,0.00000000,0.00000000,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(888,'INR',NULL,NULL,NULL,'',0,'',1,0,1,0,0,0,0,0,0.0000,0.0000,999999.0000,0.0000,0,1,0,0,0,'',0,NULL,0,0,0.0000,0.0000,'','',0,NULL,0.000000,0,0,0.00,0.00000000,0.00000000,0,0,0,0,0,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,0),(889,'UNI','',NULL,NULL,'',3,'/coin/uni.png',-1,0,1,0,1,1,0,0,18.0000,10.0000,100000.0000,0.1000,1,1,1,0,0,'erc20',0,NULL,0,0,NULL,NULL,'','',0,NULL,1000000.000000,0,0,0.00,NULL,NULL,0,0,0,0,1,0.00000000,1,2,0,NULL,NULL,0,NULL,NULL,1),(902,'PEPE',NULL,NULL,NULL,'',200,'/coin/pepe.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(903,'CREAM',NULL,NULL,NULL,'',3,'',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(904,'NIL',NULL,NULL,NULL,'',37,'/coin/nil.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(905,'ALCX',NULL,NULL,NULL,'',39,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(906,'1000SATS',NULL,NULL,NULL,'',39,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(907,'DCR',NULL,NULL,NULL,'',40,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(908,'FUN',NULL,NULL,NULL,'',41,'',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(909,'DATA',NULL,NULL,NULL,'',42,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(911,'AAVE',NULL,NULL,NULL,'',44,'/coin/aave.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(912,'WLD',NULL,NULL,NULL,'',45,'/coin/wld.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(913,'TAO',NULL,NULL,NULL,'',46,'/coin/tao.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(914,'FDUSD',NULL,NULL,NULL,'',47,'/coin/fdusd.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(915,'POL',NULL,NULL,NULL,'',48,'/coin/pol.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(916,'VET',NULL,NULL,NULL,'',49,'/coin/vet.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(917,'ENA',NULL,NULL,NULL,'',50,'/coin/ena.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(918,'TIA',NULL,NULL,NULL,'',51,'/coin/tia.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(919,'RENDER',NULL,NULL,NULL,'',52,'/coin/render.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(920,'OP',NULL,NULL,NULL,'',53,'/coin/op.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(921,'ARB',NULL,NULL,NULL,'',54,'/coin/arb.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(922,'ATMO',NULL,NULL,NULL,'',55,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(923,'ALGO',NULL,NULL,NULL,'',56,'/coin/algo.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(924,'S',NULL,NULL,NULL,'',57,'/coin/s.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(925,'DEXE',NULL,NULL,NULL,'',58,'/coin/dexe.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(926,'ENS',NULL,NULL,NULL,'',59,'/coin/ens.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(927,'JUP',NULL,NULL,NULL,'',60,'/coin/jup.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(928,'FET',NULL,NULL,NULL,'',61,'/coin/fet.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(929,'BOINK',NULL,NULL,NULL,'',62,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(930,'BONK',NULL,NULL,NULL,'',62,'/coin/bonk.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(931,'MKR',NULL,NULL,NULL,'',101,'/coin/mkr.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(932,'CRV',NULL,NULL,NULL,'',102,'/coin/crv.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(933,'MOVE',NULL,NULL,NULL,'',103,'/coin/move.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(934,'BNSOL',NULL,NULL,NULL,'',104,'/coin/bnsol.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(935,'RAY',NULL,NULL,NULL,'',105,'/coin/ray.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(936,'STX',NULL,NULL,NULL,'',106,'/coin/stx.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(937,'INJ',NULL,NULL,NULL,'',107,'/coin/inj.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(938,'SEI',NULL,NULL,NULL,'',108,'/coin/sei.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(939,'THETA',NULL,NULL,NULL,'',109,'/coin/theta.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(940,'FORM',NULL,NULL,NULL,'',110,'/coin/form.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(941,'QNT',NULL,NULL,NULL,'',111,'/coin/qnt.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(942,'GALA',NULL,NULL,NULL,'',112,'/coin/gala.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(943,'SAND',NULL,NULL,NULL,'',113,'/coin/sand.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(944,'GRT',NULL,NULL,NULL,'',114,'/coin/grt.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(945,'AXS',NULL,NULL,NULL,'',115,'/coin/axs.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(946,'BERA',NULL,NULL,NULL,'',116,'/coin/bera.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(947,'NEO',NULL,NULL,NULL,'',117,'/coin/neo.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(948,'CAKE',NULL,NULL,NULL,'',118,'/coin/cake.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(949,'XTZ',NULL,NULL,NULL,'',119,'/coin/xtz.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(950,'NEXO',NULL,NULL,NULL,'',120,'/coin/nexo.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(951,'PYTH',NULL,NULL,NULL,'',121,'/coin/pyth.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(952,'PENDLE',NULL,NULL,NULL,'',122,'/coin/pendle.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(953,'JTO',NULL,NULL,NULL,'',123,'/coin/jto.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(954,'ZRO',NULL,NULL,NULL,'',124,'/coin/zro.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(955,'BTTC',NULL,NULL,NULL,'',125,'/coin/bttc.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(956,'FLOKI',NULL,NULL,NULL,'',126,'/coin/floki.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(957,'PAXG',NULL,NULL,NULL,'',127,'/coin/paxg.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(958,'KAIA',NULL,NULL,NULL,'',128,'/coin/kaia.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(959,'JASMY',NULL,NULL,NULL,'',129,'/coin/jasmy.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(960,'DYDX',NULL,NULL,NULL,'',130,'/coin/dydx.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(961,'WIF',NULL,NULL,NULL,'',131,'/coin/wif.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(962,'EGLD',NULL,NULL,NULL,'',132,'/coin/egld.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(963,'ZEC',NULL,NULL,NULL,'',133,'/coin/zec.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(964,'MANA',NULL,NULL,NULL,'',133,'/coin/mana.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(965,'FLOW',NULL,NULL,NULL,'',135,'/coin/flow.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(966,'KAVA',NULL,NULL,NULL,'',136,'/coin/kava.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(967,'NONIN',NULL,NULL,NULL,'',137,'',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(968,'STRK',NULL,NULL,NULL,'',139,'/coin/strk.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(969,'AR',NULL,NULL,NULL,'',140,'/coin/ar.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1),(970,'APE',NULL,NULL,NULL,'',141,'/coin/ape.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(971,'CFX',NULL,NULL,NULL,'',142,'/coin/cfx.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(972,'XEC',NULL,NULL,NULL,'',143,'/coin/xec.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(973,'PENGU',NULL,NULL,NULL,'',144,'/coin/pengu.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(974,'RUNE',NULL,NULL,NULL,'',145,'/coin/rune.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(975,'BEAMX',NULL,NULL,NULL,'',146,'/coin/beamx.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(976,'CHZ',NULL,NULL,NULL,'',147,'/coin/chz.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(977,'RSR',NULL,NULL,NULL,'',148,'/coin/rsr.png',NULL,0,0,0,0,0,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(978,'DENT',NULL,NULL,NULL,'',6,'',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,0,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,0),(979,'XRP',NULL,NULL,NULL,'',200,'/coin/xrp.png',NULL,0,0,0,1,1,0,0,NULL,NULL,NULL,NULL,0,0,0,0,0,'',0,NULL,0,0,NULL,NULL,'','',0,NULL,NULL,NULL,0,NULL,NULL,NULL,0,0,0,0,NULL,1.00000000,NULL,2,0,NULL,NULL,0,NULL,NULL,1);
/*!40000 ALTER TABLE `currency` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `deposit_coin`
--

DROP TABLE IF EXISTS `deposit_coin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `deposit_coin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `phone` varchar(50) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL COMMENT '????',
  `money` decimal(20,5) DEFAULT NULL COMMENT '????',
  `state` int(1) DEFAULT '1' COMMENT '?? 1??? 2.??? 3.???',
  `voucher` varchar(255) DEFAULT NULL COMMENT '??',
  `currency` int(11) DEFAULT NULL COMMENT '??',
  `twd` decimal(20,5) DEFAULT NULL COMMENT '????',
  `created_at` datetime DEFAULT NULL,
  `updated_at` varchar(255) DEFAULT NULL,
  `dianhui` smallint(1) DEFAULT '0',
  `cashtype` varchar(20) DEFAULT NULL,
  `truename` varchar(50) DEFAULT NULL,
  `usdt_type` varchar(50) DEFAULT NULL,
  `status` int(2) DEFAULT '0',
  `order_no` varchar(50) DEFAULT NULL,
  `lang` varchar(20) DEFAULT NULL,
  `audit_user` varchar(50) DEFAULT NULL COMMENT '审核人',
  `hash6` varchar(20) DEFAULT NULL,
  `beforeval` decimal(10,2) DEFAULT NULL COMMENT '账变前',
  `afterval` decimal(10,2) DEFAULT NULL COMMENT '账变后',
  `memo` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `deposit_coin`
--

LOCK TABLES `deposit_coin` WRITE;
/*!40000 ALTER TABLE `deposit_coin` DISABLE KEYS */;
INSERT INTO `deposit_coin` VALUES (1,7,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',100000.00000,1,'https://rceexchange.co/upload/2025-04-20/1745112338668.jpg',2,NULL,'2025-04-20 10:25:42','2025-04-20 09:26',0,'TRC20','abc202201tatq@gmail.com','USDT',1,'R174511234192219','hk',NULL,NULL,NULL,NULL,''),(2,17,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',2.00000,1,'https://ucoin.pro/upload/2025-04-23/1745416048863.png',2,NULL,'2025-04-23 22:47:34','2025-05-03 19:01',0,'TRC20','472504519@qq.com','USDT',1,'R174541605449578','zh',NULL,NULL,NULL,NULL,''),(3,16,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',2000000.00000,1,'https://rceexchange.co/upload/2025-04-25/1745591999935.jpg',2,NULL,'2025-04-25 23:40:03',NULL,0,'TRC20','3550642647@qq.com','USDT',0,'R174559200258673','zh',NULL,NULL,NULL,NULL,NULL),(4,16,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',2000000.00000,1,'https://rceexchange.co/upload/2025-04-25/1745591999935.jpg',2,NULL,'2025-04-25 23:40:04',NULL,0,'TRC20','3550642647@qq.com','USDT',0,'R174559200359212','zh',NULL,NULL,NULL,NULL,NULL),(5,19,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',1000.00000,1,'https://rceexchange.co/upload/2025-04-26/1745596683800.jpg',2,NULL,'2025-04-26 00:58:06','2025-04-25 23:59',0,'TRC20','707794473@qq.com','USDT',1,'R174559668636986','zh',NULL,NULL,NULL,NULL,''),(6,19,NULL,'0x0933ba1BF737312dbaaC140075b81f29287870Df',200000.00000,1,'https://rceexchange.co/upload/2025-04-26/1745596791071.jpg',14,NULL,'2025-04-26 00:59:52','2025-04-26 00:00',0,'BSC','707794473@qq.com','RUSK',1,'R174559679196129','zh',NULL,NULL,NULL,NULL,''),(7,15,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',1000.00000,1,'https://rceexchange.co/upload/2025-04-26/1745596808563.jpg',2,NULL,'2025-04-26 01:00:09','2025-04-26 00:01',0,'TRC20','1187466646@qq.com','USDT',1,'R174559680923045','zh',NULL,NULL,NULL,NULL,''),(8,17,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',10000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-09/1746721666421.png',2,NULL,'2025-05-09 01:27:51','2025-05-09 00:28',0,'TRC20','472504519@qq.com','USDT',1,'R174672167142278','zh',NULL,NULL,NULL,NULL,''),(9,24,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',10000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-21/1747803911451.jpg',2,NULL,'2025-05-21 14:05:13','2025-05-21 13:06',0,'TRC20','assos@126.com','USDT',1,'R174780391314218','zh',NULL,NULL,NULL,NULL,''),(10,24,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',5500000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-21/1747804037391.jpg',2,NULL,'2025-05-21 14:07:28','2025-05-21 13:10',0,'TRC20','assos@126.com','USDT',1,'R174780404764869','zh',NULL,NULL,NULL,NULL,''),(11,24,NULL,'0x0933ba1BF737312dbaaC140075b81f29287870Df',15500000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-21/1747804113500.jpg',14,NULL,'2025-05-21 14:09:48','2025-05-28 18:23',0,'BSC','assos@126.com','HC',-1,'R174780418823344','zh',NULL,NULL,NULL,NULL,''),(12,24,NULL,'0x017aA6D6785979099D9b8D0263a4D192D7DE2baa',1000000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-21/1747804362522.jpg',3,NULL,'2025-05-21 14:12:50','2025-05-21 13:13',0,'ERC20','assos@126.com','ETH',1,'R174780437037549','zh',NULL,NULL,NULL,NULL,''),(13,33,NULL,'TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',2000.00000,1,'https://wivvuw.juyouwo.com/upload/2025-05-24/1748075163479.jpg',2,NULL,'2025-05-24 17:26:06','2025-05-24 16:27',0,'TRC20','abc202201tatq@gmail.com','USDT',1,'R174807516590036','zh',NULL,NULL,NULL,NULL,'');
/*!40000 ALTER TABLE `deposit_coin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `deposit_legal`
--

DROP TABLE IF EXISTS `deposit_legal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `deposit_legal` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `coin` varchar(50) DEFAULT NULL,
  `bankcode` varchar(50) DEFAULT NULL,
  `bankaddress` varchar(255) DEFAULT NULL,
  `swift` varchar(50) DEFAULT NULL,
  `truename` varchar(50) DEFAULT NULL COMMENT '收款人',
  `bankaccount` varchar(100) DEFAULT NULL,
  `memo` varchar(255) DEFAULT NULL,
  `uid` int(10) DEFAULT NULL,
  `account` varchar(50) DEFAULT NULL COMMENT '客户账号(email)',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `amount` decimal(10,2) DEFAULT NULL,
  `img` varchar(255) DEFAULT NULL COMMENT '汇款截屏',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `deposit_legal`
--

LOCK TABLES `deposit_legal` WRITE;
/*!40000 ALTER TABLE `deposit_legal` DISABLE KEYS */;
/*!40000 ALTER TABLE `deposit_legal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exchange_coin`
--

DROP TABLE IF EXISTS `exchange_coin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `exchange_coin` (
  `symbol` varchar(255) DEFAULT NULL,
  `base_coin_scale` int(11) DEFAULT NULL,
  `base_symbol` varchar(255) DEFAULT NULL,
  `coin_scale` int(11) DEFAULT NULL,
  `coin_symbol` varchar(255) NOT NULL,
  `enable` int(11) NOT NULL,
  `fee` decimal(8,4) DEFAULT NULL COMMENT '交易手续费',
  `sort` int(11) NOT NULL,
  `enable_market_buy` int(11) DEFAULT '1' COMMENT '是否启用市价买',
  `enable_market_sell` int(11) DEFAULT '1' COMMENT '是否启用市价卖',
  `min_sell_price` decimal(18,8) DEFAULT NULL COMMENT '最低挂单卖价',
  `flag` int(11) DEFAULT '0' COMMENT '默认为0，1表示推荐',
  `max_trading_order` int(11) DEFAULT '0' COMMENT '最大允许同时交易的订单数，0表示不限制',
  `max_trading_time` int(11) DEFAULT '0' COMMENT '委托超时自动下架时间，单位为秒，0表示不过期',
  `instrument` varchar(20) DEFAULT NULL COMMENT '交易类型，B2C2特有',
  `min_turnover` decimal(18,8) DEFAULT NULL COMMENT '最小挂单成交额',
  `max_volume` decimal(18,8) DEFAULT NULL COMMENT '最大下单量',
  `min_volume` decimal(18,8) DEFAULT NULL COMMENT '最小下单量',
  `zone` int(11) DEFAULT '0',
  `clear_time` varchar(30) DEFAULT '1' COMMENT '清盘时间',
  `end_time` varchar(30) DEFAULT '1' COMMENT '结束时间',
  `publish_price` decimal(18,8) DEFAULT NULL COMMENT ' 分摊发行价格',
  `publish_type` int(11) DEFAULT '1' COMMENT '发行活动类型 1:无活动,2:抢购发行,3:分摊发行',
  `start_time` varchar(30) DEFAULT '1' COMMENT '开始时间',
  `exchangeable` int(11) DEFAULT '1' COMMENT ' 是否可交易',
  `publish_amount` decimal(18,8) DEFAULT NULL COMMENT ' 活动发行数量',
  `visible` int(11) DEFAULT '1' COMMENT ' 前台可见状态',
  `max_buy_price` decimal(18,8) DEFAULT NULL COMMENT '最高买单价',
  `robot_type` int(11) DEFAULT '0' COMMENT '机器人类型',
  `enable_buy` int(11) DEFAULT '1' COMMENT '是否允许买',
  `enable_sell` int(11) DEFAULT '1' COMMENT '是否允许卖',
  `logo` varchar(255) DEFAULT NULL,
  `price` decimal(20,8) DEFAULT NULL,
  `open` decimal(20,8) DEFAULT NULL,
  `chg` decimal(10,4) DEFAULT NULL,
  `close` decimal(20,8) DEFAULT NULL,
  `currency_id` int(11) DEFAULT '0',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `change1` decimal(20,8) DEFAULT NULL,
  `volume1` decimal(20,8) DEFAULT NULL,
  `id` int(10) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=107 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exchange_coin`
--

LOCK TABLES `exchange_coin` WRITE;
/*!40000 ALTER TABLE `exchange_coin` DISABLE KEYS */;
INSERT INTO `exchange_coin` VALUES ('ADA/USDT',8,'USDT',8,'ADA',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,1),('AAVE/USDT',8,'USDT',8,'AAVE',1,0.0010,4,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-14 15:26:31','2019-09-14 15:26:31',NULL,1,'2019-09-14 15:26:31',2,0.00000000,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,2),('BSV/USDT',8,'USDT',8,'BSV',2,0.0010,5,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-17 14:49:23','2019-09-17 14:49:23',NULL,1,'2019-09-17 14:49:23',2,0.00000000,2,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,3),('DASH/USDT',8,'USDT',8,'DASH',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,5),('DOGE/USDT',8,'USDT',8,'DOGE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-13 15:43:30','2021-05-13 15:43:30',NULL,1,'2021-05-13 15:43:30',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,6),('EOS/USDT',8,'USDT',8,'EOS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-18 15:14:25','2019-09-18 15:14:25',NULL,1,'2019-09-18 15:14:25',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.71870000,0.71720000,0.0021,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,7),('ETH/USDT',8,'USDT',8,'ETH',1,0.0010,2,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-11 13:45:01','2019-09-11 13:45:01',NULL,1,'2019-09-11 13:45:01',1,0.00000000,1,1000000000.00000000,0,1,1,'/coin/new_icon_eth_64.png',1831.88000000,1835.60000000,0.0000,NULL,35,'2025-03-04 09:28:45',NULL,NULL,8),('LTC/USDT',8,'USDT',8,'LTC',1,0.0010,6,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00010000,0,'2019-09-16 14:37:10','2019-09-16 14:37:10',NULL,1,'2019-09-16 14:37:10',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,82.43000000,82.86000000,0.0000,NULL,38,'2025-03-04 09:28:45',NULL,NULL,9),('ORDI/USDT',8,'USDT',8,'ORDI',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-14 12:21:16','2021-05-14 12:21:16',NULL,1,'2021-05-14 12:21:16',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,10),('TEST/USDT',8,'USDT',8,'USDT',1,0.0010,1000,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-03-25 14:08:45','2021-03-25 14:08:45',NULL,1,'2021-03-25 14:08:45',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,11),('TRUMP/USDT',8,'USDT',8,'TRUMP',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,9999999999.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,12),('TRX/USDT',8,'USDT',8,'TRX',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,13),('UNI/USDT',8,'USDT',8,'UNI',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-24 19:49:17','2021-05-24 19:49:17',NULL,1,'2021-05-24 19:49:17',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,14),('USDC/USDT',8,'USDT',8,'USDC',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,15),('NIL/USDT',8,'USDT',8,'NIL',1,0.0010,6,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,1.00000000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,16),('AVAX/USDT',8,'USDT',8,'AVAX',1,1.0000,12,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-22 12:03:22',NULL,NULL,17),('BCH/USDT',8,'USDT',6,'BCH',1,0.0010,920,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:13:39',NULL,NULL,18),('APT/USDT',8,'USDT',8,'APT',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:14:25',NULL,NULL,19),('WLD/USDT',8,'USDT',8,'WLD',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:15:19',NULL,NULL,20),('TAO/USDT',8,'USDT',8,'TAO',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:15:55',NULL,NULL,21),('FDUSD/USDT',8,'USDT',8,'FDUSD',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:16:49',NULL,NULL,22),('POL/USDT',8,'USDT',8,'POL',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:17:36',NULL,NULL,23),('VET/USDT',8,'USDT',8,'VET',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:19:10',NULL,NULL,24),('ENA/USDT',8,'USDT',8,'ENA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:19:54',NULL,NULL,25),('TIA/USDT',8,'USDT',8,'TIA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:20:35',NULL,NULL,26),('RENDER/USDT',8,'USDT',8,'RENDER',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:21:28',NULL,NULL,27),('OP/USDT',8,'USDT',8,'OP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:22:11',NULL,NULL,28),('ARB/USDT',8,'USDT',8,'ARB',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:22:46',NULL,NULL,29),('ALGO/USDT',8,'USDT',8,'ALGO',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:24:25',NULL,NULL,31),('S/USDT',8,'USDT',8,'S',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:24:56',NULL,NULL,32),('DEXE/USDT',8,'USDT',8,'DEXE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:29:44',NULL,NULL,33),('ENS/USDT',8,'USDT',8,'ENS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:30:25',NULL,NULL,34),('JUP/USDT',8,'USDT',8,'JUP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:31:10',NULL,NULL,35),('ICP/USDT',8,'USDT',8,'ICP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:31:49',NULL,NULL,36),('FET/USDT',8,'USDT',8,'FET',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:32:27',NULL,NULL,37),('BONK/USDT',8,'USDT',8,'BONK',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,1000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:33:58',NULL,NULL,38),('MKR/USDT',8,'USDT',8,'MKR',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:36:10',NULL,NULL,39),('IMX/USDT',8,'USDT',8,'IMX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:37:03',NULL,NULL,40),('LINK/USDT',8,'USDT',6,'LINK',1,0.0010,33,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:37:37',NULL,NULL,41),('MOVE/USDT',8,'USDT',8,'MOVE',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:38:18',NULL,NULL,42),('BNSOL/USDT',8,'USDT',8,'BNSOL',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:39:30',NULL,NULL,43),('RAY/USDT',8,'USDT',8,'RAY',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:40:34',NULL,NULL,44),('STX/USDT',8,'USDT',8,'STX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:41:15',NULL,NULL,45),('INJ/USDT',8,'USDT',8,'INJ',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:42:00',NULL,NULL,46),('SEI/USDT',8,'USDT',8,'SEI',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:42:43',NULL,NULL,47),('THETAUSDT',8,'USDT',8,'THETA',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:43:33',NULL,NULL,48),('LDO/USDT',8,'USDT',8,'LDO',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:44:15',NULL,NULL,49),('FORM/USDT',8,'USDT',8,'FORM',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:44:56',NULL,NULL,50),('QNT/USDT',8,'USDT',8,'QNT',1,0.0010,2,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:45:58',NULL,NULL,51),('GALA/USDT',8,'USDT',8,'GALA',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:46:46',NULL,NULL,52),('SAND/USDT',8,'USDT',8,'SAND',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:47:37',NULL,NULL,53),('GRT/USDT',8,'USDT',8,'GRT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:48:32',NULL,NULL,54),('AXS/USDT',8,'USDT',8,'AXS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:49:45',NULL,NULL,55),('BERA/USDT',8,'USDT',8,'BERA',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:50:28',NULL,NULL,56),('NEO/USDT',8,'USDT',8,'NEO',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:51:06',NULL,NULL,57),('CAKE/USDT',8,'USDT',8,'CAKE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:51:44',NULL,NULL,58),('XTZ/USDT',8,'USDT',8,'XTZ',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:52:22',NULL,NULL,59),('NEXO/USDT',8,'USDT',8,'NEXO',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:53:02',NULL,NULL,60),('PYTH/USDT',8,'USDT',8,'PYTH',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:53:51',NULL,NULL,61),('PENDLE/USDT',8,'USDT',8,'PENDLE',1,0.0010,4,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:54:46',NULL,NULL,62),('JTO/USDT',8,'USDT',8,'JTO',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:55:27',NULL,NULL,63),('IOTA/USDT',8,'USDT',8,'IOTA',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:56:10',NULL,NULL,64),('ZRO/USDT',8,'USDT',8,'ZRO',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:56:41',NULL,NULL,65),('BTTC/USDT',8,'USDT',8,'BTTC',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:57:39',NULL,NULL,66),('FLOKI/USDT',8,'USDT',8,'FLOKI',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:58:23',NULL,NULL,67),('PAXG/USDT',8,'USDT',8,'PAXG',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:59:08',NULL,NULL,68),('KAIA/USDT',8,'USDT',8,'KAIA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:59:53',NULL,NULL,69),('JASMY/USDT',8,'USDT',8,'JASMY',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:00:37',NULL,NULL,70),('DYDX/USDT',8,'USDT',8,'DYDX',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:01:15',NULL,NULL,71),('WIF/USDT',8,'USDT',8,'WIF',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:01:50',NULL,NULL,72),('EGLD/USDT',8,'USDT',8,'EGLD',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:02:32',NULL,NULL,73),('ZEC/USDT',8,'USDT',8,'ZEC',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:03:03',NULL,NULL,74),('MANA/USDT',8,'USDT',8,'MANA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:03:38',NULL,NULL,75),('FLOW/USDT',8,'USDT',8,'FLOW',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:07:40',NULL,NULL,76),('KAVA/USDT',8,'USDT',8,'KAVA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:10:27',NULL,NULL,77),('RONIN/USDT',8,'USDT',8,'RONIN',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:11:25',NULL,NULL,78),('TUSD/USDT',8,'USDT',8,'TUSD',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:12:09',NULL,NULL,79),('STRK/USDT',8,'USDT',8,'STRK',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:12:48',NULL,NULL,80),('AR/USDT',8,'USDT',8,'AR',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:13:14',NULL,NULL,81),('APE/USDT',8,'USDT',8,'APE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:13:57',NULL,NULL,82),('CFX/USDT',8,'USDT',8,'CFX',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:14:42',NULL,NULL,83),('XEC/USDT',8,'USDT',8,'XEC',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:15:16',NULL,NULL,84),('PENGU/USDT',8,'USDT',8,'PENGU',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:15:58',NULL,NULL,85),('RUNE/USDT',8,'USDT',8,'RUNE',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:16:41',NULL,NULL,86),('BEAMX/USDT',8,'USDT',8,'BEAMX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:17:22',NULL,NULL,87),('CHZ/USDT',8,'USDT',8,'CHZ',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:17:53',NULL,NULL,88),('RSR/USDT',8,'USDT',8,'RSR',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:18:29',NULL,NULL,89),('COMP/USDT',8,'USDT',8,'COMP',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:19:11',NULL,NULL,90),('AXL/USDT',8,'USDT',8,'AXL',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:19:42',NULL,NULL,91),('FTT/USDT',8,'USDT',8,'FTT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:20:11',NULL,NULL,92),('TWT/USDT',8,'USDT',8,'TWT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:20:38',NULL,NULL,93),('LAYER/USDT',8,'USDT',8,'LAYER',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:21:18',NULL,NULL,94),('1000CHEEMS/USDT',8,'USDT',8,'1000CHEEMS',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:22:11',NULL,NULL,95),('BTC/USDT',8,'USDT',8,'BTC',1,0.0010,1,1,1,0.00001000,0,0,0,NULL,0.00001000,1500000.00000000,0.00010000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 13:50:13',NULL,NULL,96),('PEPE/USDT',8,'USDT',8,'PEPE',1,0.0010,6,1,1,0.10000000,0,0,0,NULL,1.00000000,100000.00000000,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-26 18:52:23',NULL,NULL,97),('FIL/USDT',8,'USDT',4,'FIL',1,0.0010,5,1,1,0.10000000,0,0,0,NULL,1.00000000,10000000.00000000,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-26 18:53:24',NULL,NULL,98),('HC/USDT',8,'USDT',8,'AGLD',1,1.0000,10,1,1,0.10000000,0,0,0,NULL,1.00000000,9999999999.00000000,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-29 18:45:42',NULL,NULL,99),('XRP/USDT',NULL,'USDT',6,'XRP',1,0.0010,30,1,1,NULL,0,0,0,NULL,NULL,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:29:30',NULL,NULL,100),('SHIB/USDT',NULL,'USDT',8,'SHIB',1,0.0010,50,1,1,NULL,0,0,0,NULL,NULL,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:30:17',NULL,NULL,101),('DOT/USDT',NULL,'USDT',6,'DOT',1,0.0010,30,1,1,NULL,0,0,0,NULL,NULL,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:31:10',NULL,NULL,102),('BNB/USDT',NULL,'USDT',4,'BNB',1,0.0010,15,1,1,NULL,0,0,0,NULL,NULL,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:31:56',NULL,NULL,103),('MASK/USDT',NULL,'USDT',8,'MASK',1,0.0010,56,1,1,NULL,0,0,0,NULL,NULL,NULL,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:32:40',NULL,NULL,104),('CRV/USDT',NULL,'USDT',6,'CRV',1,0.0010,30,1,1,NULL,0,0,0,NULL,NULL,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:33:24',NULL,NULL,105),('ETC/USDT',NULL,'USDT',4,'ETC',1,0.0010,40,1,1,NULL,0,0,0,NULL,NULL,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-04-16 07:34:03',NULL,NULL,106);
/*!40000 ALTER TABLE `exchange_coin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exchange_coin_copy1`
--

DROP TABLE IF EXISTS `exchange_coin_copy1`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `exchange_coin_copy1` (
  `symbol` varchar(255) DEFAULT NULL,
  `base_coin_scale` int(11) DEFAULT NULL,
  `base_symbol` varchar(255) DEFAULT NULL,
  `coin_scale` int(11) DEFAULT NULL,
  `coin_symbol` varchar(255) NOT NULL,
  `enable` int(11) NOT NULL,
  `fee` decimal(8,4) DEFAULT NULL COMMENT '交易手续费',
  `sort` int(11) NOT NULL,
  `enable_market_buy` int(11) DEFAULT '1' COMMENT '是否启用市价买',
  `enable_market_sell` int(11) DEFAULT '1' COMMENT '是否启用市价卖',
  `min_sell_price` decimal(18,8) DEFAULT NULL COMMENT '最低挂单卖价',
  `flag` int(11) DEFAULT '0' COMMENT '默认为0，1表示推荐',
  `max_trading_order` int(11) DEFAULT '0' COMMENT '最大允许同时交易的订单数，0表示不限制',
  `max_trading_time` int(11) DEFAULT '0' COMMENT '委托超时自动下架时间，单位为秒，0表示不过期',
  `instrument` varchar(20) DEFAULT NULL COMMENT '交易类型，B2C2特有',
  `min_turnover` decimal(18,8) DEFAULT NULL COMMENT '最小挂单成交额',
  `max_volume` decimal(18,8) DEFAULT NULL COMMENT '最大下单量',
  `min_volume` decimal(18,8) DEFAULT NULL COMMENT '最小下单量',
  `zone` int(11) DEFAULT '0',
  `clear_time` varchar(30) DEFAULT '1' COMMENT '清盘时间',
  `end_time` varchar(30) DEFAULT '1' COMMENT '结束时间',
  `publish_price` decimal(18,8) DEFAULT NULL COMMENT ' 分摊发行价格',
  `publish_type` int(11) DEFAULT '1' COMMENT '发行活动类型 1:无活动,2:抢购发行,3:分摊发行',
  `start_time` varchar(30) DEFAULT '1' COMMENT '开始时间',
  `exchangeable` int(11) DEFAULT '1' COMMENT ' 是否可交易',
  `publish_amount` decimal(18,8) DEFAULT NULL COMMENT ' 活动发行数量',
  `visible` int(11) DEFAULT '1' COMMENT ' 前台可见状态',
  `max_buy_price` decimal(18,8) DEFAULT NULL COMMENT '最高买单价',
  `robot_type` int(11) DEFAULT '0' COMMENT '机器人类型',
  `enable_buy` int(11) DEFAULT '1' COMMENT '是否允许买',
  `enable_sell` int(11) DEFAULT '1' COMMENT '是否允许卖',
  `logo` varchar(255) DEFAULT NULL,
  `price` decimal(20,8) DEFAULT NULL,
  `open` decimal(20,8) DEFAULT NULL,
  `chg` decimal(10,4) DEFAULT NULL,
  `close` decimal(20,8) DEFAULT NULL,
  `currency_id` int(11) DEFAULT '0',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `change1` decimal(20,8) DEFAULT NULL,
  `volume1` decimal(20,8) DEFAULT NULL,
  `id` int(10) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exchange_coin_copy1`
--

LOCK TABLES `exchange_coin_copy1` WRITE;
/*!40000 ALTER TABLE `exchange_coin_copy1` DISABLE KEYS */;
INSERT INTO `exchange_coin_copy1` VALUES ('ADA/USDT',8,'USDT',8,'ADA',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,1),('AAVE/USDT',8,'USDT',8,'AAVE',1,0.0010,4,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-14 15:26:31','2019-09-14 15:26:31',NULL,1,'2019-09-14 15:26:31',2,0.00000000,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,2),('BSV/USDT',8,'USDT',8,'BSV',2,0.0010,5,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-17 14:49:23','2019-09-17 14:49:23',NULL,1,'2019-09-17 14:49:23',2,0.00000000,2,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,3),('AROR/USDT',8,'USDT',8,'AROR',1,0.0010,5,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,50.00000000,0,'2019-09-08 11:22:19','2019-09-08 11:22:19',NULL,1,'2019-09-08 11:22:19',1,0.00000000,1,1000000000.00000000,0,1,1,'/coin/new_icon_btc_64.png',29061.99000000,29193.00000000,0.0000,NULL,32,'2025-03-04 09:28:45',NULL,NULL,4),('DASH/USDT',8,'USDT',8,'DASH',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,5),('DOGE/USDT',8,'USDT',8,'DOGE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-13 15:43:30','2021-05-13 15:43:30',NULL,1,'2021-05-13 15:43:30',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,6),('EOS/USDT',8,'USDT',8,'EOS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-18 15:14:25','2019-09-18 15:14:25',NULL,1,'2019-09-18 15:14:25',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.71870000,0.71720000,0.0021,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,7),('ETH/USDT',8,'USDT',8,'ETH',1,0.0010,2,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-11 13:45:01','2019-09-11 13:45:01',NULL,1,'2019-09-11 13:45:01',1,0.00000000,1,1000000000.00000000,0,1,1,'/coin/new_icon_eth_64.png',1831.88000000,1835.60000000,0.0000,NULL,35,'2025-03-04 09:28:45',NULL,NULL,8),('LTC/USDT',8,'USDT',8,'LTC',1,0.0010,6,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00010000,0,'2019-09-16 14:37:10','2019-09-16 14:37:10',NULL,1,'2019-09-16 14:37:10',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,82.43000000,82.86000000,0.0000,NULL,38,'2025-03-04 09:28:45',NULL,NULL,9),('ORDI/USDT',8,'USDT',8,'ORDI',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-14 12:21:16','2021-05-14 12:21:16',NULL,1,'2021-05-14 12:21:16',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,10),('TEST/USDT',8,'USDT',8,'USDT',1,0.0010,1,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-03-25 14:08:45','2021-03-25 14:08:45',NULL,1,'2021-03-25 14:08:45',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,11),('TRUMP/USDT',8,'USDT',8,'TRUMP',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,12),('TRX/USDT',8,'USDT',8,'TRX',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,13),('UNI/USDT',8,'USDT',8,'UNI',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,0.00000000,0.00000000,0,'2021-05-24 19:49:17','2021-05-24 19:49:17',NULL,1,'2021-05-24 19:49:17',1,0.00000000,1,1000000000.00000000,1,1,1,NULL,NULL,NULL,NULL,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,14),('USDC/USDT',8,'USDT',8,'USDC',1,0.0010,3,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,0.00100000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,15),('NIL/USDT',8,'USDT',8,'NIL',1,0.0010,6,1,1,0.00001000,1,0,0,NULL,0.00001000,0.00000000,1.00000000,0,'2019-09-12 19:12:07','2019-09-12 19:12:07',NULL,1,'2019-09-12 19:12:07',1,0.00000000,1,1000000000.00000000,0,1,1,NULL,0.62455000,0.65774000,-0.0505,NULL,NULL,'2025-03-04 09:28:45',NULL,NULL,16),('AVAX/USDT',8,'USDT',8,'AVAX',1,1.0000,12,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-22 12:03:22',NULL,NULL,17),('ETC/USDT',8,'USDT',8,'ETC',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:13:39',NULL,NULL,18),('APT/USDT',8,'USDT',8,'APT',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:14:25',NULL,NULL,19),('WLD/USDT',8,'USDT',8,'WLD',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:15:19',NULL,NULL,20),('TAO/USDT',8,'USDT',8,'TAO',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:15:55',NULL,NULL,21),('FDUSD/USDT',8,'USDT',8,'FDUSD',1,0.0010,1,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:16:49',NULL,NULL,22),('POL/USDT',8,'USDT',8,'POL',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:17:36',NULL,NULL,23),('VET/USDT',8,'USDT',8,'VET',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:19:10',NULL,NULL,24),('ENA/USDT',8,'USDT',8,'ENA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:19:54',NULL,NULL,25),('TIA/USDT',8,'USDT',8,'TIA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:20:35',NULL,NULL,26),('RENDER/USDT',8,'USDT',8,'RENDER',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:21:28',NULL,NULL,27),('OP/USDT',8,'USDT',8,'OP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:22:11',NULL,NULL,28),('ARB/USDT',8,'USDT',8,'ARB',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:22:46',NULL,NULL,29),('ATMO/USDT',8,'USDT',8,'ATMO',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:23:29',NULL,NULL,30),('ALGO/USDT',8,'USDT',8,'ALGO',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:24:25',NULL,NULL,31),('S/USDT',8,'USDT',8,'S',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:24:56',NULL,NULL,32),('DEXE/USDT',8,'USDT',8,'DEXE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:29:44',NULL,NULL,33),('ENS/USDT',8,'USDT',8,'ENS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:30:25',NULL,NULL,34),('JUP/USDT',8,'USDT',8,'JUP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:31:10',NULL,NULL,35),('ICP/USDT',8,'USDT',8,'ICP',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:31:49',NULL,NULL,36),('FET/USDT',8,'USDT',8,'FET',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:32:27',NULL,NULL,37),('BONK/USDT',8,'USDT',8,'BONK',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,1000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:33:58',NULL,NULL,38),('MKR/USDT',8,'USDT',8,'MKR',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:36:10',NULL,NULL,39),('IMX/USDT',8,'USDT',8,'IMX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:37:03',NULL,NULL,40),('CRV/USDT',8,'USDT',8,'CRV',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:37:37',NULL,NULL,41),('MOVE/USDT',8,'USDT',8,'MOVE',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:38:18',NULL,NULL,42),('BNSOL/USDT',8,'USDT',8,'BNSOL',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:39:30',NULL,NULL,43),('RAY/USDT',8,'USDT',8,'RAY',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:40:34',NULL,NULL,44),('STX/USDT',8,'USDT',8,'STX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:41:15',NULL,NULL,45),('INJ/USDT',8,'USDT',8,'INJ',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:42:00',NULL,NULL,46),('SEI/USDT',8,'USDT',8,'SEI',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:42:43',NULL,NULL,47),('THETAUSDT',8,'USDT',8,'THETA',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:43:33',NULL,NULL,48),('LDO/USDT',8,'USDT',8,'LDO',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:44:15',NULL,NULL,49),('FORM/USDT',8,'USDT',8,'FORM',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:44:56',NULL,NULL,50),('QNT/USDT',8,'USDT',8,'QNT',1,0.0010,2,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:45:58',NULL,NULL,51),('GALA/USDT',8,'USDT',8,'GALA',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:46:46',NULL,NULL,52),('SAND/USDT',8,'USDT',8,'SAND',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.10000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:47:37',NULL,NULL,53),('GRT/USDT',8,'USDT',8,'GRT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:48:32',NULL,NULL,54),('AXS/USDT',8,'USDT',8,'AXS',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:49:45',NULL,NULL,55),('BERA/USDT',8,'USDT',8,'BERA',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:50:28',NULL,NULL,56),('NEO/USDT',8,'USDT',8,'NEO',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:51:06',NULL,NULL,57),('CAKE/USDT',8,'USDT',8,'CAKE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:51:44',NULL,NULL,58),('XTZ/USDT',8,'USDT',8,'XTZ',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:52:22',NULL,NULL,59),('NEXO/USDT',8,'USDT',8,'NEXO',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:53:02',NULL,NULL,60),('PYTH/USDT',8,'USDT',8,'PYTH',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:53:51',NULL,NULL,61),('PENDLE/USDT',8,'USDT',8,'PENDLE',1,0.0010,4,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:54:46',NULL,NULL,62),('JTO/USDT',8,'USDT',8,'JTO',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:55:27',NULL,NULL,63),('IOTA/USDT',8,'USDT',8,'IOTA',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:56:10',NULL,NULL,64),('ZRO/USDT',8,'USDT',8,'ZRO',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:56:41',NULL,NULL,65),('BTTC/USDT',8,'USDT',8,'BTTC',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:57:39',NULL,NULL,66),('FLOKI/USDT',8,'USDT',8,'FLOKI',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10000.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:58:23',NULL,NULL,67),('PAXG/USDT',8,'USDT',8,'PAXG',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:59:08',NULL,NULL,68),('KAIA/USDT',8,'USDT',8,'KAIA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 09:59:53',NULL,NULL,69),('JASMY/USDT',8,'USDT',8,'JASMY',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:00:37',NULL,NULL,70),('DYDX/USDT',8,'USDT',8,'DYDX',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:01:15',NULL,NULL,71),('WIF/USDT',8,'USDT',8,'WIF',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:01:50',NULL,NULL,72),('EGLD/USDT',8,'USDT',8,'EGLD',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:02:32',NULL,NULL,73),('ZEC/USDT',8,'USDT',8,'ZEC',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:03:03',NULL,NULL,74),('MANA/USDT',8,'USDT',8,'MANA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:03:38',NULL,NULL,75),('FLOW/USDT',8,'USDT',8,'FLOW',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:07:40',NULL,NULL,76),('KAVA/USDT',8,'USDT',8,'KAVA',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:10:27',NULL,NULL,77),('RONIN/USDT',8,'USDT',8,'RONIN',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:11:25',NULL,NULL,78),('TUSD/USDT',8,'USDT',8,'TUSD',1,0.0010,3,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:12:09',NULL,NULL,79),('STRK/USDT',8,'USDT',8,'STRK',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:12:48',NULL,NULL,80),('AR/USDT',8,'USDT',8,'AR',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:13:14',NULL,NULL,81),('APE/USDT',8,'USDT',8,'APE',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:13:57',NULL,NULL,82),('CFX/USDT',8,'USDT',8,'CFX',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:14:42',NULL,NULL,83),('XEC/USDT',8,'USDT',8,'XEC',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:15:16',NULL,NULL,84),('PENGU/USDT',8,'USDT',8,'PENGU',1,0.0010,5,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:15:58',NULL,NULL,85),('RUNE/USDT',8,'USDT',8,'RUNE',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:16:41',NULL,NULL,86),('BEAMX/USDT',8,'USDT',8,'BEAMX',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,20.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:17:22',NULL,NULL,87),('CHZ/USDT',8,'USDT',8,'CHZ',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.01000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:17:53',NULL,NULL,88),('RSR/USDT',8,'USDT',8,'RSR',1,0.0010,7,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:18:29',NULL,NULL,89),('COMP/USDT',8,'USDT',8,'COMP',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:19:11',NULL,NULL,90),('AXL/USDT',8,'USDT',8,'AXL',1,0.0010,6,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:19:42',NULL,NULL,91),('FTT/USDT',8,'USDT',8,'FTT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:20:11',NULL,NULL,92),('TWT/USDT',8,'USDT',8,'TWT',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:20:38',NULL,NULL,93),('LAYER/USDT',8,'USDT',8,'LAYER',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,0.00100000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:21:18',NULL,NULL,94),('1000CHEEMS/USDT',8,'USDT',8,'1000CHEEMS',1,0.0010,8,1,1,0.00001000,0,0,0,NULL,0.00001000,NULL,10.00000000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 10:22:11',NULL,NULL,95),('BTC/USDT',8,'USDT',8,'BTC',1,0.0010,1,1,1,0.00001000,0,0,0,NULL,0.00001000,1500000.00000000,0.00010000,0,'1','1',NULL,1,'1',1,NULL,1,1000000000.00000000,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-25 13:50:13',NULL,NULL,96),('PEPE/USDT',8,'USDT',8,'PEPE',1,0.0010,6,1,1,0.10000000,0,0,0,NULL,1.00000000,100000.00000000,100.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-26 18:52:23',NULL,NULL,97),('FIL/USDT',8,'USDT',4,'FIL',1,0.0010,5,1,1,0.10000000,0,0,0,NULL,1.00000000,10000000.00000000,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-26 18:53:24',NULL,NULL,98),('RUSK/USDT',8,'USDT',8,'RUSK',1,1.0000,10,1,1,0.10000000,0,0,0,NULL,1.00000000,100000.00000000,1.00000000,0,'1','1',NULL,1,'1',1,NULL,1,NULL,0,1,1,NULL,NULL,NULL,NULL,NULL,0,'2025-03-29 18:45:42',NULL,NULL,99);
/*!40000 ALTER TABLE `exchange_coin_copy1` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exchange_favor_symbol`
--

DROP TABLE IF EXISTS `exchange_favor_symbol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `exchange_favor_symbol` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `add_time` varchar(255) DEFAULT NULL,
  `member_id` bigint(20) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `currency_id` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exchange_favor_symbol`
--

LOCK TABLES `exchange_favor_symbol` WRITE;
/*!40000 ALTER TABLE `exchange_favor_symbol` DISABLE KEYS */;
/*!40000 ALTER TABLE `exchange_favor_symbol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exchange_order`
--

DROP TABLE IF EXISTS `exchange_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `exchange_order` (
  `order_id` varchar(255) NOT NULL,
  `amount` decimal(18,8) DEFAULT NULL,
  `base_symbol` varchar(255) DEFAULT NULL,
  `canceled_time` bigint(20) DEFAULT NULL,
  `coin_symbol` varchar(255) DEFAULT NULL,
  `completed_time` bigint(20) DEFAULT NULL,
  `direction` int(11) DEFAULT NULL,
  `member_id` bigint(20) DEFAULT NULL,
  `price` decimal(18,8) DEFAULT NULL,
  `status` int(2) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `time` bigint(20) DEFAULT NULL,
  `traded_amount` decimal(26,16) DEFAULT NULL,
  `turnover` decimal(26,16) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  `use_discount` varchar(255) DEFAULT NULL,
  `order_resource` int(11) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `account` varchar(60) DEFAULT NULL,
  `uamount` decimal(10,2) DEFAULT NULL COMMENT '买入时的USDT冻结金额',
  `coinamount` decimal(12,6) DEFAULT NULL COMMENT '卖出时BTC ETH等冻结金额',
  `open_price` decimal(18,8) DEFAULT NULL,
  `amount2` decimal(18,8) DEFAULT NULL COMMENT '原始数量',
  PRIMARY KEY (`order_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exchange_order`
--

LOCK TABLES `exchange_order` WRITE;
/*!40000 ALTER TABLE `exchange_order` DISABLE KEYS */;
INSERT INTO `exchange_order` VALUES ('E174559688575770',10000.00000000,'USDT',NULL,'RUSK',NULL,0,19,0.00082000,1,'RUSK/USDT',1745596885756,0.0000000000000000,NULL,0,'0',NULL,'2025-04-25 16:01:25','707794473@qq.com',NULL,NULL,NULL,10000.00000000),('E174559694709044',100.00000000,'USDT',NULL,'RUSK',NULL,0,19,0.00081700,1,'RUSK/USDT',1745596947090,0.0000000000000000,NULL,0,'0',NULL,'2025-04-25 16:02:27','707794473@qq.com',NULL,NULL,NULL,100.00000000),('E174559695633058',90.72000000,'USDT',NULL,'RUSK',NULL,0,19,0.00081700,1,'RUSK/USDT',1745596956330,0.0000000000000000,NULL,0,'0',NULL,'2025-04-25 16:02:36','707794473@qq.com',NULL,NULL,NULL,90.72000000),('E174559697112246',143439.00000000,'USDT',NULL,'RUSK',NULL,1,19,0.00081700,1,'RUSK/USDT',1745596971122,0.0000000000000000,NULL,0,'0',NULL,'2025-04-25 16:02:51','707794473@qq.com',NULL,NULL,NULL,143439.00000000),('E174559700080028',8566.00000000,'USDT',NULL,'RUSK',NULL,1,19,0.00081600,1,'RUSK/USDT',1745597000800,0.0000000000000000,NULL,0,'0',NULL,'2025-04-25 16:03:20','707794473@qq.com',NULL,NULL,NULL,8566.00000000),('E174564604636178',23.00000000,'USDT',NULL,'RUSK',NULL,0,19,0.00082200,1,'RUSK/USDT',1745646046361,0.0000000000000000,NULL,0,'0',NULL,'2025-04-26 05:40:46','707794473@qq.com',NULL,NULL,NULL,23.00000000),('E174565085721874',1000.00000000,'USDT',NULL,'RUSK',NULL,0,15,0.00083200,1,'RUSK/USDT',1745650857218,0.0000000000000000,NULL,0,'0',NULL,'2025-04-26 07:00:57','1187466646@qq.com',NULL,NULL,NULL,1000.00000000),('E174565117603124',2.00000000,'USDT',NULL,'RUSK',NULL,0,15,0.00083000,1,'RUSK/USDT',1745651176031,0.0000000000000000,NULL,0,'0',NULL,'2025-04-26 07:06:16','1187466646@qq.com',NULL,NULL,NULL,2.00000000),('E174905948661012',60000.00000000,'USDT',NULL,'TRUMP',NULL,0,24,10.91000000,1,'TRUMP/USDT',1749059486610,0.0000000000000000,NULL,0,'0',NULL,'2025-06-04 17:51:26','assos@126.com',NULL,NULL,NULL,60000.00000000),('E178934562601382',100.00000000,'USDT',NULL,'BTC',NULL,0,14,76612.01000000,1,'BTC/USDT',1789345626013,0.0000000000000000,NULL,0,'0',NULL,'2026-09-14 00:27:06','user@ymkuzhan.com',NULL,NULL,NULL,100.00000000);
/*!40000 ALTER TABLE `exchange_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `feedback`
--

DROP TABLE IF EXISTS `feedback`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `feedback` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `create_time` datetime DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `member_id` bigint(20) NOT NULL,
  `title` varchar(100) DEFAULT NULL,
  `contact` varchar(100) DEFAULT NULL,
  `img_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `FKmonjtjt92g6gruqyfumtmg8m8` (`member_id`) USING BTREE,
  CONSTRAINT `feedback_ibfk_1` FOREIGN KEY (`member_id`) REFERENCES `member` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedback`
--

LOCK TABLES `feedback` WRITE;
/*!40000 ALTER TABLE `feedback` DISABLE KEYS */;
/*!40000 ALTER TABLE `feedback` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `follow`
--

DROP TABLE IF EXISTS `follow`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `follow` (
  `id` int(11) unsigned NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL COMMENT '用户id',
  `number` decimal(10,2) NOT NULL COMMENT '??????',
  `type` tinyint(4) DEFAULT '1' COMMENT '?????1?????? 2??????',
  `income_amount` decimal(10,2) NOT NULL COMMENT '累计盈亏',
  `status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '?????1??? 2????',
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL,
  `single_opening_amount` decimal(10,2) NOT NULL COMMENT '??????\n',
  `total_investment_amount` decimal(10,2) DEFAULT NULL COMMENT '?????',
  `daily_investment_limit` decimal(10,2) DEFAULT NULL COMMENT '??????(??)',
  `lever_type` int(3) DEFAULT '1',
  `lever_num` decimal(4,2) DEFAULT NULL COMMENT '????',
  `balance` decimal(10,2) DEFAULT NULL COMMENT '?????????',
  `gains_losses` decimal(10,2) DEFAULT NULL,
  `pre_deducted_profit` decimal(10,2) DEFAULT NULL,
  `dividend_settled` decimal(10,2) DEFAULT NULL,
  `followers_number` int(10) DEFAULT '0' COMMENT '跟随人数',
  `tran_number` int(10) DEFAULT '0' COMMENT '累计交易笔数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uni_userid_followuserid` (`user_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='?????';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `follow`
--

LOCK TABLES `follow` WRITE;
/*!40000 ALTER TABLE `follow` DISABLE KEYS */;
/*!40000 ALTER TABLE `follow` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ieo`
--

DROP TABLE IF EXISTS `ieo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ieo` (
  `project_name` varchar(255) NOT NULL,
  `all_count` decimal(24,8) DEFAULT NULL,
  `price` decimal(24,8) DEFAULT NULL,
  `buy_limit` int(11) DEFAULT NULL,
  `min` decimal(24,8) DEFAULT NULL,
  `max` decimal(24,8) DEFAULT NULL,
  `start_time` datetime DEFAULT NULL,
  `end_time` datetime DEFAULT NULL,
  `zq_min` int(11) DEFAULT NULL,
  `zq_max` int(11) DEFAULT NULL,
  `zq_bili` decimal(4,2) DEFAULT NULL,
  `create_time` datetime NOT NULL,
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `full` smallint(6) DEFAULT '0',
  `coin` varchar(50) DEFAULT NULL,
  `has_jiesuan` smallint(6) DEFAULT '0',
  `user_balance` decimal(16,2) DEFAULT NULL,
  `already_sold_cnt` int(11) DEFAULT '0',
  `day` int(255) DEFAULT NULL,
  `time_status` int(11) DEFAULT '0',
  `surplus2` decimal(10,2) DEFAULT NULL,
  `percentage2` decimal(4,2) DEFAULT NULL,
  `content` text,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ieo`
--

LOCK TABLES `ieo` WRITE;
/*!40000 ALTER TABLE `ieo` DISABLE KEYS */;
INSERT INTO `ieo` VALUES ('1',20.00000000,1.00000000,1,1.00000000,3.00000000,'2025-01-03 00:00:00','2025-12-17 00:00:00',60,80,10.00,'2025-03-07 23:18:47',1,0,'PMBM',1,NULL,7,30,0,NULL,NULL,NULL),('XGFC申购',2000.00000000,10.00000000,2,10.00000000,20.00000000,'2025-03-03 00:00:00','2025-09-15 00:00:00',50,80,20.00,'2025-03-07 23:18:47',2,0,'XGFC',1,NULL,240,30,0,NULL,NULL,NULL),('test',100.00000000,2.00000000,1,1.00000000,10.00000000,'2025-01-03 00:00:00','2025-09-16 00:00:00',30,40,10.00,'2025-03-07 23:18:47',3,0,'LSH',1,NULL,0,30,0,NULL,NULL,NULL),('2025春节申购',100.00000000,2.00000000,2,1.00000000,10.00000000,'2025-02-08 00:00:00','2025-09-09 00:00:00',60,70,50.00,'2025-03-07 23:18:47',4,0,'LZBF',1,NULL,0,30,0,NULL,NULL,'2025年币圈最牛新币发行\r\n测试内容------------只供测试'),('test090802',100.00000000,5.00000000,1,1.00000000,10.00000000,'2025-01-08 00:00:00','2025-09-09 00:00:00',60,70,70.00,'2025-03-07 23:18:47',5,0,'LZBF',1,NULL,0,30,0,NULL,NULL,NULL),('test090803',50.00000000,6.00000000,1,1.00000000,5.00000000,'2025-01-08 15:15:01','2025-09-08 15:30:00',60,70,50.00,'2025-03-07 23:18:47',6,0,'LSH',1,NULL,0,30,0,NULL,NULL,NULL);
/*!40000 ALTER TABLE `ieo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ieo_order`
--

DROP TABLE IF EXISTS `ieo_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ieo_order` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `member_id` int(11) DEFAULT NULL,
  `buy_count` decimal(24,8) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `shengou_id` int(11) DEFAULT NULL,
  `price` decimal(24,8) DEFAULT NULL,
  `qz` decimal(10,2) DEFAULT NULL,
  `locked_amount` varchar(24) DEFAULT NULL,
  `coin` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ieo_order`
--

LOCK TABLES `ieo_order` WRITE;
/*!40000 ALTER TABLE `ieo_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `ieo_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `legal_wallet`
--

DROP TABLE IF EXISTS `legal_wallet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `legal_wallet` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `coin` varchar(50) DEFAULT NULL,
  `bankcode` varchar(50) DEFAULT NULL,
  `bankaddress` varchar(255) DEFAULT NULL,
  `swift` varchar(50) DEFAULT NULL,
  `truename` varchar(50) DEFAULT NULL COMMENT '收款人',
  `bankaccount` varchar(100) DEFAULT NULL,
  `memo` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `legal_wallet`
--

LOCK TABLES `legal_wallet` WRITE;
/*!40000 ALTER TABLE `legal_wallet` DISABLE KEYS */;
INSERT INTO `legal_wallet` VALUES (1,'USD','11','22','33','灰太狼','55','66'),(2,'EUR','222','3301','4','陈收款','230','4441'),(3,'INR','272','102182','7y','刘备','1ii','192');
/*!40000 ALTER TABLE `legal_wallet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `loan_order`
--

DROP TABLE IF EXISTS `loan_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `loan_order` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `day` int(5) DEFAULT '0',
  `amount` decimal(10,2) DEFAULT NULL,
  `createdate` timestamp NULL DEFAULT NULL,
  `auditdate` datetime DEFAULT NULL,
  `account` varchar(50) DEFAULT NULL,
  `uid` int(10) DEFAULT NULL,
  `status` int(3) DEFAULT '0',
  `totalinterest` decimal(10,2) DEFAULT NULL,
  `interestrate` decimal(10,6) DEFAULT NULL,
  `repaymentrequired` decimal(10,2) DEFAULT NULL COMMENT '需还款',
  `allowtime` varchar(20) DEFAULT NULL,
  `repaymentdate` varchar(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `loan_order`
--

LOCK TABLES `loan_order` WRITE;
/*!40000 ALTER TABLE `loan_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `loan_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `loan_product`
--

DROP TABLE IF EXISTS `loan_product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `loan_product` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `day` int(4) DEFAULT '0',
  `freeday` int(4) DEFAULT NULL,
  `interestrate` decimal(10,6) DEFAULT NULL,
  `penaltyrate` decimal(10,6) DEFAULT NULL,
  `minamount` decimal(10,2) DEFAULT NULL,
  `maxamount` decimal(10,2) DEFAULT NULL,
  `createdate` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `isdel` smallint(1) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `loan_product`
--

LOCK TABLES `loan_product` WRITE;
/*!40000 ALTER TABLE `loan_product` DISABLE KEYS */;
INSERT INTO `loan_product` VALUES (1,30,7,0.020000,0.020000,100.00,1000.00,'2025-03-09 09:28:51',0),(2,14,4,0.010000,0.020000,200.00,2000.00,'2025-03-09 09:29:26',0);
/*!40000 ALTER TABLE `loan_product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lock_mining`
--

DROP TABLE IF EXISTS `lock_mining`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `lock_mining` (
  `id` int(11) unsigned NOT NULL AUTO_INCREMENT,
  `from_coin_name` varchar(255) DEFAULT NULL COMMENT '????',
  `to_coin_name` int(11) DEFAULT NULL COMMENT '????',
  `title` varchar(255) DEFAULT NULL,
  `money` decimal(20,8) DEFAULT NULL,
  `rate` decimal(10,2) DEFAULT NULL COMMENT '?????(%)',
  `day` int(11) DEFAULT '1',
  `status` tinyint(3) DEFAULT '1' COMMENT '0??1??',
  `remark` varchar(255) DEFAULT NULL COMMENT '??',
  `created_at` int(11) DEFAULT NULL,
  `updated_at` int(11) DEFAULT NULL,
  `number` varchar(50) DEFAULT NULL,
  `min_money` decimal(20,0) DEFAULT NULL COMMENT '??????',
  `max_money` decimal(20,0) DEFAULT NULL COMMENT '??????',
  `rate_max` decimal(10,2) DEFAULT NULL COMMENT '?????(%)',
  `adance_redeem_falsify` decimal(10,2) DEFAULT NULL COMMENT '????????',
  `adance_redeem_credit` decimal(10,2) DEFAULT NULL COMMENT '???????',
  `entitle` varchar(100) DEFAULT NULL,
  `hktitle` varchar(100) DEFAULT NULL,
  `update_by` int(11) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `update_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `tran_type` int(2) DEFAULT NULL,
  `create_by` int(10) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lock_mining`
--

LOCK TABLES `lock_mining` WRITE;
/*!40000 ALTER TABLE `lock_mining` DISABLE KEYS */;
INSERT INTO `lock_mining` VALUES (1,'USDT',23,'USDT mining',NULL,0.30,7,NULL,'基础产品',NULL,NULL,NULL,200,499,NULL,NULL,NULL,'USDT mining','USDT mining',1,NULL,'2025-03-02 18:50:00',1,NULL),(2,'USDT',23,'USDT mining',NULL,0.29,12,1,NULL,1622099773,1694435122,NULL,500,1999,0.42,0.60,-10.00,'USDT mining','USDT mining',1,'2024-02-08 01:18:37','2025-04-16 07:03:27',1,NULL),(3,'USDT',23,'USDT mining',NULL,0.38,30,1,NULL,1622099773,1694435265,NULL,2000,9999,0.53,0.60,-10.00,'USDT mining','USDT mining',1,'2024-02-08 01:18:37','2025-04-16 07:03:17',1,NULL),(4,'USDT',23,'USDT mining',NULL,0.55,60,1,NULL,1622099773,1694435297,NULL,10000,99999,0.72,0.70,-10.00,'USDT mining','USDT mining',1,'2024-02-08 01:18:37','2025-04-16 07:02:47',1,NULL),(10,'USDT',23,'USDT mining',NULL,2.20,90,0,'高端理财产品',1635338203,1694435299,NULL,100000,999999,2.20,0.60,0.00,NULL,NULL,1,'2024-02-08 01:18:37','2025-03-02 18:50:12',1,NULL);
/*!40000 ALTER TABLE `lock_mining` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lock_mining_order`
--

DROP TABLE IF EXISTS `lock_mining_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `lock_mining_order` (
  `id` int(11) unsigned NOT NULL AUTO_INCREMENT,
  `member_id` int(11) DEFAULT NULL,
  `product_id` int(11) DEFAULT NULL,
  `from_coin_name` varchar(30) DEFAULT NULL COMMENT '????',
  `to_coin_name` varchar(30) DEFAULT NULL COMMENT '????',
  `day` int(11) DEFAULT NULL COMMENT '??',
  `rate` decimal(10,2) DEFAULT NULL,
  `money` decimal(10,0) DEFAULT NULL COMMENT '????',
  `profit` decimal(20,8) DEFAULT NULL COMMENT '累加利息总额',
  `status` tinyint(3) DEFAULT '0' COMMENT '0???1???',
  `updated_at` bigint(20) DEFAULT NULL COMMENT '????',
  `created_at` bigint(20) DEFAULT NULL COMMENT '????',
  `complete_at` bigint(20) DEFAULT NULL COMMENT '????',
  `level` varchar(50) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `parent_id` int(11) DEFAULT '0' COMMENT '上级用户',
  `parent_account` varchar(50) DEFAULT NULL,
  `hash` varchar(255) DEFAULT NULL,
  `tran_type` int(2) DEFAULT '0',
  `complete_date` datetime DEFAULT NULL,
  `is_reward` smallint(1) DEFAULT '0',
  `settlement` smallint(1) DEFAULT '0',
  `remark` varchar(255) DEFAULT NULL,
  `member_account` varchar(80) DEFAULT NULL COMMENT '钱包地址',
  `interest` decimal(10,2) DEFAULT NULL COMMENT '已经获得的利息',
  `adance_redeem_falsify` decimal(10,2) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lock_mining_order`
--

LOCK TABLES `lock_mining_order` WRITE;
/*!40000 ALTER TABLE `lock_mining_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `lock_mining_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_application`
--

DROP TABLE IF EXISTS `member_application`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_application` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `audit_status` int(11) NOT NULL,
  `create_time` datetime DEFAULT NULL,
  `id_card` varchar(255) DEFAULT NULL,
  `identity_card_img_front` varchar(255) NOT NULL,
  `identity_card_img_in_hand` varchar(255) NOT NULL,
  `identity_card_img_reverse` varchar(255) NOT NULL,
  `real_name` varchar(255) DEFAULT NULL,
  `reject_reason` varchar(255) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `member_id` bigint(20) NOT NULL,
  `account` varchar(40) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_application`
--

LOCK TABLES `member_application` WRITE;
/*!40000 ALTER TABLE `member_application` DISABLE KEYS */;
INSERT INTO `member_application` VALUES (1,2,'2025-05-09 00:51:52','4102928181811','https://wwew.imxlc.com/upload/2025-05-09/1746723097589.png','https://test.com/','https://wwew.imxlc.com/upload/2025-05-09/1746723102461.jpg','李世民',NULL,NULL,17,'472504519@qq.com');
/*!40000 ALTER TABLE `member_application` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_contract_wallet`
--

DROP TABLE IF EXISTS `member_contract_wallet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_contract_wallet` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `coin_balance` decimal(18,8) DEFAULT NULL COMMENT '币种余额',
  `coin_buy_leverage` decimal(18,8) DEFAULT NULL COMMENT '做多杠杆倍数',
  `coin_buy_position` decimal(18,8) DEFAULT NULL COMMENT '开多仓位',
  `coin_buy_price` decimal(18,8) DEFAULT NULL COMMENT '多仓均价',
  `coin_buy_principal_amount` decimal(18,8) DEFAULT NULL COMMENT '多仓保证金',
  `coin_frozen_balance` decimal(18,8) DEFAULT NULL COMMENT '冻结余额',
  `coin_frozen_buy_position` decimal(18,8) DEFAULT NULL COMMENT '开多仓位',
  `coin_frozen_sell_position` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `coin_pattern` int(11) DEFAULT '1' COMMENT '币本位仓位模式',
  `coin_sell_leverage` decimal(18,8) DEFAULT NULL COMMENT '做空杠杆倍数',
  `coin_sell_position` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `coin_sell_price` decimal(18,8) DEFAULT NULL COMMENT '空仓均价',
  `coin_sell_principal_amount` decimal(18,8) DEFAULT NULL COMMENT '空仓保证金',
  `coin_share_number` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `member_id` bigint(20) DEFAULT NULL,
  `usdt_balance` decimal(18,8) DEFAULT NULL COMMENT 'USDT余额',
  `usdt_buy_leverage` decimal(18,8) DEFAULT NULL COMMENT '做多杠杆倍数',
  `usdt_buy_position` decimal(18,8) DEFAULT NULL COMMENT '开多仓位',
  `usdt_buy_price` decimal(18,8) DEFAULT NULL COMMENT '多仓均价',
  `usdt_buy_principal_amount` decimal(18,8) DEFAULT NULL COMMENT '多仓保证金',
  `usdt_frozen_balance` decimal(18,8) DEFAULT NULL COMMENT '冻结余额',
  `usdt_frozen_buy_position` decimal(18,8) DEFAULT NULL COMMENT '开多仓位',
  `usdt_frozen_sell_position` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `usdt_loss` decimal(18,8) DEFAULT NULL COMMENT 'USDT亏损',
  `usdt_pattern` int(11) DEFAULT '1' COMMENT '金本位仓位模式',
  `usdt_profit` decimal(18,8) DEFAULT NULL COMMENT 'USDT盈利',
  `usdt_sell_leverage` decimal(18,8) DEFAULT NULL COMMENT '做空杠杆倍数',
  `usdt_sell_position` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `usdt_sell_price` decimal(18,8) DEFAULT NULL COMMENT '空仓均价',
  `usdt_sell_principal_amount` decimal(18,8) DEFAULT NULL COMMENT '空仓保证金',
  `usdt_share_number` decimal(18,8) DEFAULT NULL COMMENT '开空仓位',
  `contract_id` bigint(20) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL COMMENT '币种名称',
  `ubalance` decimal(16,6) DEFAULT NULL,
  `account` varchar(80) DEFAULT NULL COMMENT '用户名',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `UKe17oj0my6ih9ejhlw6m84l1cd` (`member_id`,`contract_id`) USING BTREE,
  KEY `FKni1vfmlpo78vdm4tvr5woqvpo` (`contract_id`) USING BTREE,
  CONSTRAINT `member_contract_wallet_ibfk_1` FOREIGN KEY (`contract_id`) REFERENCES `contract_coin` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_contract_wallet`
--

LOCK TABLES `member_contract_wallet` WRITE;
/*!40000 ALTER TABLE `member_contract_wallet` DISABLE KEYS */;
INSERT INTO `member_contract_wallet` VALUES (3,1000.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,14,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(4,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,15,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(5,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,16,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(6,2495.81040000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,17,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(7,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,18,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(8,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,19,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(9,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,20,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(10,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,21,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(11,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,22,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(12,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,23,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(13,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,24,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(14,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,25,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(15,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,26,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(16,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,27,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(17,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,28,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(18,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,29,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(19,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,30,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(20,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,31,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(21,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,32,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(22,500.12149085,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,33,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(23,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,34,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(24,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,35,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(25,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,36,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(26,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,37,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL),(27,0.00000000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,38,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'USDT',NULL,NULL);
/*!40000 ALTER TABLE `member_contract_wallet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_wallet`
--

DROP TABLE IF EXISTS `member_wallet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_wallet` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `account` varchar(80) DEFAULT NULL COMMENT '用户名',
  `balance` decimal(26,6) DEFAULT NULL COMMENT '可用余额',
  `frozen_balance` decimal(26,6) DEFAULT NULL COMMENT '冻结余额',
  `is_lock` int(11) DEFAULT '0' COMMENT '钱包不是锁定',
  `member_id` bigint(20) DEFAULT NULL,
  `to_released` decimal(18,8) DEFAULT NULL COMMENT '待释放总量',
  `version` int(11) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL,
  `ubalance` decimal(16,6) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1412 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_wallet`
--

LOCK TABLES `member_wallet` WRITE;
/*!40000 ALTER TABLE `member_wallet` DISABLE KEYS */;
INSERT INTO `member_wallet` VALUES (473,NULL,1899.000000,0.000000,0,14,NULL,NULL,NULL,'USDT',NULL),(474,NULL,0.001305,0.000000,0,14,NULL,NULL,NULL,'BTC',NULL),(475,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'EOS',NULL),(476,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'ETH',NULL),(477,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'LINK',NULL),(478,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'BCH',NULL),(479,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'LTC',NULL),(480,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'ETC',NULL),(481,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'FIL',NULL),(482,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'SHIB',NULL),(483,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'DOT',NULL),(484,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'ADA',NULL),(485,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'DOGE',NULL),(486,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'MASK',NULL),(487,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'DASH',NULL),(488,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'TRX',NULL),(489,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'SOL',NULL),(490,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'BNB',NULL),(491,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'AVAX',NULL),(492,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'ICP',NULL),(493,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'IMX',NULL),(494,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'RUSK',NULL),(495,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'TRUMP',NULL),(496,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'UNI',NULL),(497,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'PEPE',NULL),(498,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'AAVE',NULL),(499,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'POL',NULL),(500,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'TIA',NULL),(501,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'MKR',NULL),(502,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'CRV',NULL),(503,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'SEI',NULL),(504,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'CAKE',NULL),(505,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'PENDLE',NULL),(506,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'KAIA',NULL),(507,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'WIF',NULL),(508,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'AR',NULL),(509,NULL,0.000000,0.000000,0,14,NULL,NULL,NULL,'XRP',NULL),(510,NULL,997.139680,0.000000,0,15,NULL,NULL,NULL,'USDT',NULL),(511,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'BTC',NULL),(512,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'EOS',NULL),(513,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'ETH',NULL),(514,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'LINK',NULL),(515,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'BCH',NULL),(516,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'LTC',NULL),(517,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'ETC',NULL),(518,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'FIL',NULL),(519,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'SHIB',NULL),(520,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'DOT',NULL),(521,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'ADA',NULL),(522,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'DOGE',NULL),(523,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'MASK',NULL),(524,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'DASH',NULL),(525,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'TRX',NULL),(526,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'SOL',NULL),(527,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'BNB',NULL),(528,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'AVAX',NULL),(529,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'ICP',NULL),(530,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'IMX',NULL),(531,NULL,3409.638554,0.000000,0,15,NULL,NULL,NULL,'RUSK',NULL),(532,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'TRUMP',NULL),(533,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'UNI',NULL),(534,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'PEPE',NULL),(535,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'AAVE',NULL),(536,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'POL',NULL),(537,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'TIA',NULL),(538,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'MKR',NULL),(539,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'CRV',NULL),(540,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'SEI',NULL),(541,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'CAKE',NULL),(542,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'PENDLE',NULL),(543,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'KAIA',NULL),(544,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'WIF',NULL),(545,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'AR',NULL),(546,NULL,0.000000,0.000000,0,15,NULL,NULL,NULL,'XRP',NULL),(547,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'USDT',NULL),(548,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'BTC',NULL),(549,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'EOS',NULL),(550,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'ETH',NULL),(551,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'LINK',NULL),(552,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'BCH',NULL),(553,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'LTC',NULL),(554,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'ETC',NULL),(555,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'FIL',NULL),(556,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'SHIB',NULL),(557,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'DOT',NULL),(558,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'ADA',NULL),(559,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'DOGE',NULL),(560,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'MASK',NULL),(561,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'DASH',NULL),(562,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'TRX',NULL),(563,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'SOL',NULL),(564,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'BNB',NULL),(565,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'AVAX',NULL),(566,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'ICP',NULL),(567,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'IMX',NULL),(568,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'RUSK',NULL),(569,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'TRUMP',NULL),(570,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'UNI',NULL),(571,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'PEPE',NULL),(572,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'AAVE',NULL),(573,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'POL',NULL),(574,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'TIA',NULL),(575,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'MKR',NULL),(576,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'CRV',NULL),(577,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'SEI',NULL),(578,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'CAKE',NULL),(579,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'PENDLE',NULL),(580,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'KAIA',NULL),(581,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'WIF',NULL),(582,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'AR',NULL),(583,NULL,0.000000,0.000000,0,16,NULL,NULL,NULL,'XRP',NULL),(584,NULL,1000.000000,0.000000,0,17,NULL,NULL,NULL,'USDT',NULL),(585,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'BTC',NULL),(586,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'EOS',NULL),(587,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'ETH',NULL),(588,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'LINK',NULL),(589,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'BCH',NULL),(590,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'LTC',NULL),(591,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'ETC',NULL),(592,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'FIL',NULL),(593,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'SHIB',NULL),(594,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'DOT',NULL),(595,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'ADA',NULL),(596,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'DOGE',NULL),(597,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'MASK',NULL),(598,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'DASH',NULL),(599,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'TRX',NULL),(600,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'SOL',NULL),(601,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'BNB',NULL),(602,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'AVAX',NULL),(603,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'ICP',NULL),(604,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'IMX',NULL),(605,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'RUSK',NULL),(606,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'TRUMP',NULL),(607,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'UNI',NULL),(608,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'PEPE',NULL),(609,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'AAVE',NULL),(610,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'POL',NULL),(611,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'TIA',NULL),(612,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'MKR',NULL),(613,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'CRV',NULL),(614,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'SEI',NULL),(615,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'CAKE',NULL),(616,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'PENDLE',NULL),(617,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'KAIA',NULL),(618,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'WIF',NULL),(619,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'AR',NULL),(620,NULL,0.000000,0.000000,0,17,NULL,NULL,NULL,'XRP',NULL),(621,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'USDT',NULL),(622,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'BTC',NULL),(623,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'EOS',NULL),(624,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'ETH',NULL),(625,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'LINK',NULL),(626,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'BCH',NULL),(627,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'LTC',NULL),(628,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'ETC',NULL),(629,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'FIL',NULL),(630,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'SHIB',NULL),(631,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'DOT',NULL),(632,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'ADA',NULL),(633,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'DOGE',NULL),(634,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'MASK',NULL),(635,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'DASH',NULL),(636,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'TRX',NULL),(637,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'SOL',NULL),(638,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'BNB',NULL),(639,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'AVAX',NULL),(640,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'ICP',NULL),(641,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'IMX',NULL),(642,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'RUSK',NULL),(643,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'TRUMP',NULL),(644,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'UNI',NULL),(645,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'PEPE',NULL),(646,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'AAVE',NULL),(647,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'POL',NULL),(648,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'TIA',NULL),(649,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'MKR',NULL),(650,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'CRV',NULL),(651,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'SEI',NULL),(652,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'CAKE',NULL),(653,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'PENDLE',NULL),(654,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'KAIA',NULL),(655,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'WIF',NULL),(656,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'AR',NULL),(657,NULL,0.000000,0.000000,0,18,NULL,NULL,NULL,'XRP',NULL),(658,NULL,900.040319,0.000000,0,19,NULL,NULL,NULL,'USDT',NULL),(659,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'BTC',NULL),(660,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'EOS',NULL),(661,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'ETH',NULL),(662,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'LINK',NULL),(663,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'BCH',NULL),(664,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'LTC',NULL),(665,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'ETC',NULL),(666,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'FIL',NULL),(667,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'SHIB',NULL),(668,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'DOT',NULL),(669,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'ADA',NULL),(670,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'DOGE',NULL),(671,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'MASK',NULL),(672,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'DASH',NULL),(673,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'TRX',NULL),(674,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'SOL',NULL),(675,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'BNB',NULL),(676,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'AVAX',NULL),(677,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'ICP',NULL),(678,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'IMX',NULL),(679,NULL,117894.897765,0.000000,0,19,NULL,NULL,NULL,'RUSK',NULL),(680,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'TRUMP',NULL),(681,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'UNI',NULL),(682,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'PEPE',NULL),(683,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'AAVE',NULL),(684,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'POL',NULL),(685,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'TIA',NULL),(686,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'MKR',NULL),(687,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'CRV',NULL),(688,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'SEI',NULL),(689,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'CAKE',NULL),(690,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'PENDLE',NULL),(691,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'KAIA',NULL),(692,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'WIF',NULL),(693,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'AR',NULL),(694,NULL,0.000000,0.000000,0,19,NULL,NULL,NULL,'XRP',NULL),(695,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'USDT',NULL),(696,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'BTC',NULL),(697,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'EOS',NULL),(698,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'ETH',NULL),(699,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'LINK',NULL),(700,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'BCH',NULL),(701,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'LTC',NULL),(702,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'ETC',NULL),(703,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'FIL',NULL),(704,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'SHIB',NULL),(705,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'DOT',NULL),(706,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'ADA',NULL),(707,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'DOGE',NULL),(708,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'MASK',NULL),(709,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'DASH',NULL),(710,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'TRX',NULL),(711,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'SOL',NULL),(712,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'BNB',NULL),(713,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'AVAX',NULL),(714,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'ICP',NULL),(715,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'IMX',NULL),(716,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'RUSK',NULL),(717,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'TRUMP',NULL),(718,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'UNI',NULL),(719,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'PEPE',NULL),(720,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'AAVE',NULL),(721,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'POL',NULL),(722,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'TIA',NULL),(723,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'MKR',NULL),(724,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'CRV',NULL),(725,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'SEI',NULL),(726,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'CAKE',NULL),(727,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'PENDLE',NULL),(728,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'KAIA',NULL),(729,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'WIF',NULL),(730,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'AR',NULL),(731,NULL,0.000000,0.000000,0,20,NULL,NULL,NULL,'XRP',NULL),(732,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'USDT',NULL),(733,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'BTC',NULL),(734,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'EOS',NULL),(735,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'ETH',NULL),(736,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'LINK',NULL),(737,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'BCH',NULL),(738,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'LTC',NULL),(739,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'ETC',NULL),(740,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'FIL',NULL),(741,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'SHIB',NULL),(742,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'DOT',NULL),(743,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'ADA',NULL),(744,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'DOGE',NULL),(745,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'MASK',NULL),(746,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'DASH',NULL),(747,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'TRX',NULL),(748,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'SOL',NULL),(749,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'BNB',NULL),(750,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'AVAX',NULL),(751,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'ICP',NULL),(752,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'IMX',NULL),(753,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'RUSK',NULL),(754,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'TRUMP',NULL),(755,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'UNI',NULL),(756,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'PEPE',NULL),(757,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'AAVE',NULL),(758,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'POL',NULL),(759,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'TIA',NULL),(760,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'MKR',NULL),(761,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'CRV',NULL),(762,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'SEI',NULL),(763,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'CAKE',NULL),(764,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'PENDLE',NULL),(765,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'KAIA',NULL),(766,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'WIF',NULL),(767,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'AR',NULL),(768,NULL,0.000000,0.000000,0,21,NULL,NULL,NULL,'XRP',NULL),(769,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'USDT',NULL),(770,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'BTC',NULL),(771,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'EOS',NULL),(772,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'ETH',NULL),(773,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'LINK',NULL),(774,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'BCH',NULL),(775,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'LTC',NULL),(776,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'ETC',NULL),(777,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'FIL',NULL),(778,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'SHIB',NULL),(779,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'DOT',NULL),(780,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'ADA',NULL),(781,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'DOGE',NULL),(782,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'MASK',NULL),(783,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'DASH',NULL),(784,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'TRX',NULL),(785,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'SOL',NULL),(786,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'BNB',NULL),(787,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'AVAX',NULL),(788,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'ICP',NULL),(789,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'IMX',NULL),(790,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'RUSK',NULL),(791,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'TRUMP',NULL),(792,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'UNI',NULL),(793,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'PEPE',NULL),(794,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'AAVE',NULL),(795,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'POL',NULL),(796,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'TIA',NULL),(797,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'MKR',NULL),(798,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'CRV',NULL),(799,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'SEI',NULL),(800,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'CAKE',NULL),(801,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'PENDLE',NULL),(802,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'KAIA',NULL),(803,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'WIF',NULL),(804,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'AR',NULL),(805,NULL,0.000000,0.000000,0,22,NULL,NULL,NULL,'XRP',NULL),(806,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'USDT',NULL),(807,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'BTC',NULL),(808,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'EOS',NULL),(809,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'ETH',NULL),(810,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'LINK',NULL),(811,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'BCH',NULL),(812,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'LTC',NULL),(813,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'ETC',NULL),(814,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'FIL',NULL),(815,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'SHIB',NULL),(816,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'DOT',NULL),(817,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'ADA',NULL),(818,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'DOGE',NULL),(819,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'MASK',NULL),(820,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'DASH',NULL),(821,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'TRX',NULL),(822,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'SOL',NULL),(823,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'BNB',NULL),(824,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'AVAX',NULL),(825,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'ICP',NULL),(826,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'IMX',NULL),(827,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'RUSK',NULL),(828,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'TRUMP',NULL),(829,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'UNI',NULL),(830,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'PEPE',NULL),(831,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'AAVE',NULL),(832,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'POL',NULL),(833,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'TIA',NULL),(834,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'MKR',NULL),(835,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'CRV',NULL),(836,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'SEI',NULL),(837,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'CAKE',NULL),(838,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'PENDLE',NULL),(839,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'KAIA',NULL),(840,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'WIF',NULL),(841,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'AR',NULL),(842,NULL,0.000000,0.000000,0,23,NULL,NULL,NULL,'XRP',NULL),(843,NULL,239400.000000,0.000000,0,24,NULL,NULL,NULL,'USDT',NULL),(844,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'BTC',NULL),(845,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'EOS',NULL),(846,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'ETH',NULL),(847,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'LINK',NULL),(848,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'BCH',NULL),(849,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'LTC',NULL),(850,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'ETC',NULL),(851,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'FIL',NULL),(852,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'SHIB',NULL),(853,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'DOT',NULL),(854,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'ADA',NULL),(855,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'DOGE',NULL),(856,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'MASK',NULL),(857,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'DASH',NULL),(858,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'TRX',NULL),(859,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'SOL',NULL),(860,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'BNB',NULL),(861,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'AVAX',NULL),(862,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'ICP',NULL),(863,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'IMX',NULL),(864,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'RUSK',NULL),(865,NULL,5499.541705,0.000000,0,24,NULL,NULL,NULL,'TRUMP',NULL),(866,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'UNI',NULL),(867,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'PEPE',NULL),(868,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'AAVE',NULL),(869,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'POL',NULL),(870,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'TIA',NULL),(871,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'MKR',NULL),(872,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'CRV',NULL),(873,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'SEI',NULL),(874,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'CAKE',NULL),(875,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'PENDLE',NULL),(876,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'KAIA',NULL),(877,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'WIF',NULL),(878,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'AR',NULL),(879,NULL,0.000000,0.000000,0,24,NULL,NULL,NULL,'XRP',NULL),(880,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'AGLD',NULL),(881,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'USDT',NULL),(882,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'BTC',NULL),(883,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'EOS',NULL),(884,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'ETH',NULL),(885,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'LINK',NULL),(886,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'BCH',NULL),(887,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'LTC',NULL),(888,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'ETC',NULL),(889,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'FIL',NULL),(890,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'SHIB',NULL),(891,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'DOT',NULL),(892,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'ADA',NULL),(893,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'DOGE',NULL),(894,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'MASK',NULL),(895,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'DASH',NULL),(896,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'TRX',NULL),(897,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'SOL',NULL),(898,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'BNB',NULL),(899,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'AVAX',NULL),(900,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'ICP',NULL),(901,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'IMX',NULL),(902,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'RUSK',NULL),(903,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'TRUMP',NULL),(904,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'UNI',NULL),(905,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'PEPE',NULL),(906,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'AAVE',NULL),(907,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'POL',NULL),(908,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'TIA',NULL),(909,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'MKR',NULL),(910,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'CRV',NULL),(911,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'SEI',NULL),(912,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'CAKE',NULL),(913,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'PENDLE',NULL),(914,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'KAIA',NULL),(915,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'WIF',NULL),(916,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'AR',NULL),(917,NULL,0.000000,0.000000,0,25,NULL,NULL,NULL,'XRP',NULL),(918,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'AGLD',NULL),(919,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'USDT',NULL),(920,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'BTC',NULL),(921,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'EOS',NULL),(922,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'ETH',NULL),(923,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'LINK',NULL),(924,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'BCH',NULL),(925,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'LTC',NULL),(926,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'ETC',NULL),(927,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'FIL',NULL),(928,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'SHIB',NULL),(929,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'DOT',NULL),(930,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'ADA',NULL),(931,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'DOGE',NULL),(932,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'MASK',NULL),(933,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'DASH',NULL),(934,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'TRX',NULL),(935,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'SOL',NULL),(936,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'BNB',NULL),(937,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'AVAX',NULL),(938,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'ICP',NULL),(939,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'IMX',NULL),(940,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'RUSK',NULL),(941,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'TRUMP',NULL),(942,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'UNI',NULL),(943,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'PEPE',NULL),(944,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'AAVE',NULL),(945,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'POL',NULL),(946,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'TIA',NULL),(947,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'MKR',NULL),(948,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'CRV',NULL),(949,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'SEI',NULL),(950,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'CAKE',NULL),(951,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'PENDLE',NULL),(952,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'KAIA',NULL),(953,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'WIF',NULL),(954,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'AR',NULL),(955,NULL,0.000000,0.000000,0,26,NULL,NULL,NULL,'XRP',NULL),(956,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'AGLD',NULL),(957,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'USDT',NULL),(958,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'BTC',NULL),(959,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'EOS',NULL),(960,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'ETH',NULL),(961,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'LINK',NULL),(962,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'BCH',NULL),(963,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'LTC',NULL),(964,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'ETC',NULL),(965,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'FIL',NULL),(966,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'SHIB',NULL),(967,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'DOT',NULL),(968,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'ADA',NULL),(969,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'DOGE',NULL),(970,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'MASK',NULL),(971,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'DASH',NULL),(972,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'TRX',NULL),(973,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'SOL',NULL),(974,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'BNB',NULL),(975,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'AVAX',NULL),(976,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'ICP',NULL),(977,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'IMX',NULL),(978,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'RUSK',NULL),(979,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'TRUMP',NULL),(980,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'UNI',NULL),(981,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'PEPE',NULL),(982,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'AAVE',NULL),(983,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'POL',NULL),(984,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'TIA',NULL),(985,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'MKR',NULL),(986,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'CRV',NULL),(987,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'SEI',NULL),(988,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'CAKE',NULL),(989,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'PENDLE',NULL),(990,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'KAIA',NULL),(991,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'WIF',NULL),(992,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'AR',NULL),(993,NULL,0.000000,0.000000,0,27,NULL,NULL,NULL,'XRP',NULL),(994,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'AGLD',NULL),(995,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'USDT',NULL),(996,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'BTC',NULL),(997,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'EOS',NULL),(998,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'ETH',NULL),(999,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'LINK',NULL),(1000,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'BCH',NULL),(1001,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'LTC',NULL),(1002,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'ETC',NULL),(1003,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'FIL',NULL),(1004,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'SHIB',NULL),(1005,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'DOT',NULL),(1006,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'ADA',NULL),(1007,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'DOGE',NULL),(1008,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'MASK',NULL),(1009,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'DASH',NULL),(1010,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'TRX',NULL),(1011,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'SOL',NULL),(1012,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'BNB',NULL),(1013,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'AVAX',NULL),(1014,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'ICP',NULL),(1015,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'IMX',NULL),(1016,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'HC',NULL),(1017,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'TRUMP',NULL),(1018,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'UNI',NULL),(1019,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'PEPE',NULL),(1020,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'AAVE',NULL),(1021,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'POL',NULL),(1022,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'TIA',NULL),(1023,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'MKR',NULL),(1024,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'CRV',NULL),(1025,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'SEI',NULL),(1026,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'CAKE',NULL),(1027,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'PENDLE',NULL),(1028,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'KAIA',NULL),(1029,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'WIF',NULL),(1030,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'AR',NULL),(1031,NULL,0.000000,0.000000,0,28,NULL,NULL,NULL,'XRP',NULL),(1032,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'AGLD',NULL),(1033,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'USDT',NULL),(1034,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'BTC',NULL),(1035,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'EOS',NULL),(1036,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'ETH',NULL),(1037,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'LINK',NULL),(1038,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'BCH',NULL),(1039,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'LTC',NULL),(1040,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'ETC',NULL),(1041,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'FIL',NULL),(1042,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'SHIB',NULL),(1043,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'DOT',NULL),(1044,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'ADA',NULL),(1045,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'DOGE',NULL),(1046,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'MASK',NULL),(1047,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'DASH',NULL),(1048,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'TRX',NULL),(1049,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'SOL',NULL),(1050,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'BNB',NULL),(1051,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'AVAX',NULL),(1052,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'ICP',NULL),(1053,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'IMX',NULL),(1054,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'HC',NULL),(1055,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'TRUMP',NULL),(1056,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'UNI',NULL),(1057,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'PEPE',NULL),(1058,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'AAVE',NULL),(1059,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'POL',NULL),(1060,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'TIA',NULL),(1061,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'MKR',NULL),(1062,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'CRV',NULL),(1063,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'SEI',NULL),(1064,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'CAKE',NULL),(1065,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'PENDLE',NULL),(1066,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'KAIA',NULL),(1067,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'WIF',NULL),(1068,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'AR',NULL),(1069,NULL,0.000000,0.000000,0,29,NULL,NULL,NULL,'XRP',NULL),(1070,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'AGLD',NULL),(1071,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'USDT',NULL),(1072,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'BTC',NULL),(1073,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'EOS',NULL),(1074,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'ETH',NULL),(1075,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'LINK',NULL),(1076,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'BCH',NULL),(1077,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'LTC',NULL),(1078,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'ETC',NULL),(1079,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'FIL',NULL),(1080,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'SHIB',NULL),(1081,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'DOT',NULL),(1082,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'ADA',NULL),(1083,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'DOGE',NULL),(1084,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'MASK',NULL),(1085,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'DASH',NULL),(1086,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'TRX',NULL),(1087,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'SOL',NULL),(1088,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'BNB',NULL),(1089,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'AVAX',NULL),(1090,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'ICP',NULL),(1091,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'IMX',NULL),(1092,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'HC',NULL),(1093,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'TRUMP',NULL),(1094,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'UNI',NULL),(1095,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'PEPE',NULL),(1096,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'AAVE',NULL),(1097,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'POL',NULL),(1098,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'TIA',NULL),(1099,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'MKR',NULL),(1100,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'CRV',NULL),(1101,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'SEI',NULL),(1102,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'CAKE',NULL),(1103,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'PENDLE',NULL),(1104,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'KAIA',NULL),(1105,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'WIF',NULL),(1106,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'AR',NULL),(1107,NULL,0.000000,0.000000,0,30,NULL,NULL,NULL,'XRP',NULL),(1108,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'AGLD',NULL),(1109,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'USDT',NULL),(1110,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'BTC',NULL),(1111,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'EOS',NULL),(1112,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'ETH',NULL),(1113,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'LINK',NULL),(1114,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'BCH',NULL),(1115,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'LTC',NULL),(1116,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'ETC',NULL),(1117,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'FIL',NULL),(1118,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'SHIB',NULL),(1119,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'DOT',NULL),(1120,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'ADA',NULL),(1121,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'DOGE',NULL),(1122,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'MASK',NULL),(1123,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'DASH',NULL),(1124,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'TRX',NULL),(1125,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'SOL',NULL),(1126,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'BNB',NULL),(1127,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'AVAX',NULL),(1128,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'ICP',NULL),(1129,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'IMX',NULL),(1130,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'HC',NULL),(1131,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'TRUMP',NULL),(1132,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'UNI',NULL),(1133,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'PEPE',NULL),(1134,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'AAVE',NULL),(1135,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'POL',NULL),(1136,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'TIA',NULL),(1137,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'MKR',NULL),(1138,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'CRV',NULL),(1139,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'SEI',NULL),(1140,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'CAKE',NULL),(1141,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'PENDLE',NULL),(1142,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'KAIA',NULL),(1143,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'WIF',NULL),(1144,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'AR',NULL),(1145,NULL,0.000000,0.000000,0,31,NULL,NULL,NULL,'XRP',NULL),(1146,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'AGLD',NULL),(1147,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'USDT',NULL),(1148,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'BTC',NULL),(1149,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'EOS',NULL),(1150,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'ETH',NULL),(1151,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'LINK',NULL),(1152,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'BCH',NULL),(1153,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'LTC',NULL),(1154,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'ETC',NULL),(1155,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'FIL',NULL),(1156,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'SHIB',NULL),(1157,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'DOT',NULL),(1158,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'ADA',NULL),(1159,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'DOGE',NULL),(1160,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'MASK',NULL),(1161,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'DASH',NULL),(1162,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'TRX',NULL),(1163,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'SOL',NULL),(1164,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'BNB',NULL),(1165,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'AVAX',NULL),(1166,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'ICP',NULL),(1167,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'IMX',NULL),(1168,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'HC',NULL),(1169,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'TRUMP',NULL),(1170,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'UNI',NULL),(1171,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'PEPE',NULL),(1172,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'AAVE',NULL),(1173,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'POL',NULL),(1174,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'TIA',NULL),(1175,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'MKR',NULL),(1176,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'CRV',NULL),(1177,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'SEI',NULL),(1178,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'CAKE',NULL),(1179,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'PENDLE',NULL),(1180,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'KAIA',NULL),(1181,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'WIF',NULL),(1182,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'AR',NULL),(1183,NULL,0.000000,0.000000,0,32,NULL,NULL,NULL,'XRP',NULL),(1184,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'AGLD',NULL),(1185,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'USDT',NULL),(1186,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'BTC',NULL),(1187,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'EOS',NULL),(1188,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'ETH',NULL),(1189,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'LINK',NULL),(1190,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'BCH',NULL),(1191,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'LTC',NULL),(1192,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'ETC',NULL),(1193,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'FIL',NULL),(1194,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'SHIB',NULL),(1195,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'DOT',NULL),(1196,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'ADA',NULL),(1197,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'DOGE',NULL),(1198,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'MASK',NULL),(1199,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'DASH',NULL),(1200,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'TRX',NULL),(1201,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'SOL',NULL),(1202,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'BNB',NULL),(1203,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'AVAX',NULL),(1204,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'ICP',NULL),(1205,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'IMX',NULL),(1206,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'HC',NULL),(1207,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'TRUMP',NULL),(1208,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'UNI',NULL),(1209,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'PEPE',NULL),(1210,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'AAVE',NULL),(1211,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'POL',NULL),(1212,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'TIA',NULL),(1213,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'MKR',NULL),(1214,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'CRV',NULL),(1215,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'SEI',NULL),(1216,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'CAKE',NULL),(1217,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'PENDLE',NULL),(1218,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'KAIA',NULL),(1219,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'WIF',NULL),(1220,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'AR',NULL),(1221,NULL,0.000000,0.000000,0,33,NULL,NULL,NULL,'XRP',NULL),(1222,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'AGLD',NULL),(1223,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'USDT',NULL),(1224,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'BTC',NULL),(1225,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'EOS',NULL),(1226,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'ETH',NULL),(1227,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'LINK',NULL),(1228,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'BCH',NULL),(1229,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'LTC',NULL),(1230,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'ETC',NULL),(1231,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'FIL',NULL),(1232,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'SHIB',NULL),(1233,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'DOT',NULL),(1234,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'ADA',NULL),(1235,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'DOGE',NULL),(1236,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'MASK',NULL),(1237,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'DASH',NULL),(1238,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'TRX',NULL),(1239,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'SOL',NULL),(1240,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'BNB',NULL),(1241,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'AVAX',NULL),(1242,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'ICP',NULL),(1243,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'IMX',NULL),(1244,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'HC',NULL),(1245,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'TRUMP',NULL),(1246,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'UNI',NULL),(1247,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'PEPE',NULL),(1248,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'AAVE',NULL),(1249,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'POL',NULL),(1250,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'TIA',NULL),(1251,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'MKR',NULL),(1252,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'CRV',NULL),(1253,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'SEI',NULL),(1254,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'CAKE',NULL),(1255,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'PENDLE',NULL),(1256,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'KAIA',NULL),(1257,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'WIF',NULL),(1258,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'AR',NULL),(1259,NULL,0.000000,0.000000,0,34,NULL,NULL,NULL,'XRP',NULL),(1260,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'AGLD',NULL),(1261,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'USDT',NULL),(1262,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'BTC',NULL),(1263,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'EOS',NULL),(1264,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'ETH',NULL),(1265,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'LINK',NULL),(1266,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'BCH',NULL),(1267,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'LTC',NULL),(1268,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'ETC',NULL),(1269,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'FIL',NULL),(1270,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'SHIB',NULL),(1271,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'DOT',NULL),(1272,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'ADA',NULL),(1273,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'DOGE',NULL),(1274,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'MASK',NULL),(1275,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'DASH',NULL),(1276,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'TRX',NULL),(1277,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'SOL',NULL),(1278,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'BNB',NULL),(1279,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'AVAX',NULL),(1280,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'ICP',NULL),(1281,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'IMX',NULL),(1282,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'HC',NULL),(1283,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'TRUMP',NULL),(1284,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'UNI',NULL),(1285,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'PEPE',NULL),(1286,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'AAVE',NULL),(1287,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'POL',NULL),(1288,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'TIA',NULL),(1289,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'MKR',NULL),(1290,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'CRV',NULL),(1291,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'SEI',NULL),(1292,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'CAKE',NULL),(1293,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'PENDLE',NULL),(1294,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'KAIA',NULL),(1295,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'WIF',NULL),(1296,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'AR',NULL),(1297,NULL,0.000000,0.000000,0,35,NULL,NULL,NULL,'XRP',NULL),(1298,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'AGLD',NULL),(1299,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'USDT',NULL),(1300,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'BTC',NULL),(1301,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'EOS',NULL),(1302,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'ETH',NULL),(1303,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'LINK',NULL),(1304,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'BCH',NULL),(1305,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'LTC',NULL),(1306,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'ETC',NULL),(1307,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'FIL',NULL),(1308,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'SHIB',NULL),(1309,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'DOT',NULL),(1310,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'ADA',NULL),(1311,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'DOGE',NULL),(1312,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'MASK',NULL),(1313,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'DASH',NULL),(1314,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'TRX',NULL),(1315,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'SOL',NULL),(1316,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'BNB',NULL),(1317,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'AVAX',NULL),(1318,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'ICP',NULL),(1319,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'IMX',NULL),(1320,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'HC',NULL),(1321,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'TRUMP',NULL),(1322,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'UNI',NULL),(1323,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'PEPE',NULL),(1324,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'AAVE',NULL),(1325,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'POL',NULL),(1326,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'TIA',NULL),(1327,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'MKR',NULL),(1328,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'CRV',NULL),(1329,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'SEI',NULL),(1330,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'CAKE',NULL),(1331,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'PENDLE',NULL),(1332,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'KAIA',NULL),(1333,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'WIF',NULL),(1334,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'AR',NULL),(1335,NULL,0.000000,0.000000,0,36,NULL,NULL,NULL,'XRP',NULL),(1336,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'AGLD',NULL),(1337,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'USDT',NULL),(1338,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'BTC',NULL),(1339,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'EOS',NULL),(1340,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'ETH',NULL),(1341,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'LINK',NULL),(1342,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'BCH',NULL),(1343,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'LTC',NULL),(1344,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'ETC',NULL),(1345,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'FIL',NULL),(1346,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'SHIB',NULL),(1347,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'DOT',NULL),(1348,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'ADA',NULL),(1349,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'DOGE',NULL),(1350,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'MASK',NULL),(1351,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'DASH',NULL),(1352,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'TRX',NULL),(1353,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'SOL',NULL),(1354,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'BNB',NULL),(1355,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'AVAX',NULL),(1356,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'ICP',NULL),(1357,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'IMX',NULL),(1358,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'HC',NULL),(1359,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'TRUMP',NULL),(1360,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'UNI',NULL),(1361,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'PEPE',NULL),(1362,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'AAVE',NULL),(1363,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'POL',NULL),(1364,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'TIA',NULL),(1365,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'MKR',NULL),(1366,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'CRV',NULL),(1367,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'SEI',NULL),(1368,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'CAKE',NULL),(1369,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'PENDLE',NULL),(1370,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'KAIA',NULL),(1371,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'WIF',NULL),(1372,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'AR',NULL),(1373,NULL,0.000000,0.000000,0,37,NULL,NULL,NULL,'XRP',NULL),(1374,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'AGLD',NULL),(1375,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'USDT',NULL),(1376,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'BTC',NULL),(1377,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'EOS',NULL),(1378,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'ETH',NULL),(1379,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'LINK',NULL),(1380,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'BCH',NULL),(1381,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'LTC',NULL),(1382,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'ETC',NULL),(1383,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'FIL',NULL),(1384,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'SHIB',NULL),(1385,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'DOT',NULL),(1386,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'ADA',NULL),(1387,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'DOGE',NULL),(1388,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'MASK',NULL),(1389,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'DASH',NULL),(1390,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'TRX',NULL),(1391,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'SOL',NULL),(1392,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'BNB',NULL),(1393,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'AVAX',NULL),(1394,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'ICP',NULL),(1395,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'IMX',NULL),(1396,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'HC',NULL),(1397,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'TRUMP',NULL),(1398,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'UNI',NULL),(1399,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'PEPE',NULL),(1400,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'AAVE',NULL),(1401,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'POL',NULL),(1402,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'TIA',NULL),(1403,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'MKR',NULL),(1404,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'CRV',NULL),(1405,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'SEI',NULL),(1406,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'CAKE',NULL),(1407,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'PENDLE',NULL),(1408,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'KAIA',NULL),(1409,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'WIF',NULL),(1410,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'AR',NULL),(1411,NULL,0.000000,0.000000,0,38,NULL,NULL,NULL,'XRP',NULL);
/*!40000 ALTER TABLE `member_wallet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_wallet_derivatives`
--

DROP TABLE IF EXISTS `member_wallet_derivatives`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_wallet_derivatives` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `account` varchar(80) DEFAULT NULL COMMENT '用户名',
  `balance` decimal(26,16) DEFAULT NULL COMMENT '可用余额',
  `frozen_balance` decimal(26,16) DEFAULT NULL COMMENT '冻结余额',
  `is_lock` int(11) DEFAULT '0' COMMENT '钱包不是锁定',
  `member_id` bigint(20) DEFAULT NULL,
  `to_released` decimal(18,8) DEFAULT NULL COMMENT '待释放总量',
  `version` int(11) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT NULL,
  `shouyi` decimal(10,2) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL COMMENT '币种名称：BTC  ETH...',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `fl00091` (`coin_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_wallet_derivatives`
--

LOCK TABLES `member_wallet_derivatives` WRITE;
/*!40000 ALTER TABLE `member_wallet_derivatives` DISABLE KEYS */;
/*!40000 ALTER TABLE `member_wallet_derivatives` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_wallet_financial`
--

DROP TABLE IF EXISTS `member_wallet_financial`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_wallet_financial` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `account` varchar(80) DEFAULT NULL COMMENT '用户名',
  `balance` decimal(10,2) DEFAULT NULL COMMENT '可用余额',
  `frozen_balance` decimal(26,16) DEFAULT NULL COMMENT '冻结余额',
  `is_lock` int(11) DEFAULT '0' COMMENT '钱包不是锁定',
  `member_id` bigint(20) DEFAULT NULL,
  `to_released` decimal(18,8) DEFAULT NULL COMMENT '待释放总量',
  `version` int(11) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT NULL,
  `shouyi` decimal(10,2) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL COMMENT '币种名称：BTC  ETH...',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `fl00091` (`coin_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_wallet_financial`
--

LOCK TABLES `member_wallet_financial` WRITE;
/*!40000 ALTER TABLE `member_wallet_financial` DISABLE KEYS */;
INSERT INTO `member_wallet_financial` VALUES (3,NULL,0.00,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'USDT'),(4,NULL,0.00,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'USDT'),(5,NULL,0.00,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'USDT'),(6,NULL,2000.00,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'USDT'),(7,NULL,0.00,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'USDT'),(8,NULL,0.00,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'USDT'),(9,NULL,0.00,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'USDT'),(10,NULL,0.00,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'USDT'),(11,NULL,0.00,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'USDT'),(12,NULL,0.00,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'USDT'),(13,NULL,0.00,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'USDT'),(14,NULL,0.00,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'USDT'),(15,NULL,0.00,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'USDT'),(16,NULL,0.00,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'USDT'),(17,NULL,0.00,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'USDT'),(18,NULL,0.00,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'USDT'),(19,NULL,0.00,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'USDT'),(20,NULL,0.00,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'USDT'),(21,NULL,0.00,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'USDT'),(22,NULL,0.00,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'USDT'),(23,NULL,0.00,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'USDT'),(24,NULL,0.00,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'USDT'),(25,NULL,0.00,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'USDT'),(26,NULL,0.00,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'USDT'),(27,NULL,0.00,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'USDT');
/*!40000 ALTER TABLE `member_wallet_financial` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_wallet_fund`
--

DROP TABLE IF EXISTS `member_wallet_fund`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_wallet_fund` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `account` varchar(255) DEFAULT NULL,
  `balance` decimal(26,16) DEFAULT NULL COMMENT '可用余额',
  `frozen_balance` decimal(26,16) DEFAULT NULL COMMENT '冻结余额',
  `is_lock` int(11) DEFAULT '0' COMMENT '钱包不是锁定',
  `member_id` bigint(20) DEFAULT NULL,
  `to_released` decimal(18,8) DEFAULT NULL COMMENT '待释放总量',
  `version` int(11) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT NULL,
  `shouyi` decimal(10,2) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL COMMENT '币种名称：BTC  ETH...',
  `ubalance` decimal(20,6) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `fl00091` (`coin_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1046 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_wallet_fund`
--

LOCK TABLES `member_wallet_fund` WRITE;
/*!40000 ALTER TABLE `member_wallet_fund` DISABLE KEYS */;
INSERT INTO `member_wallet_fund` VALUES (257,NULL,6000.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'USDT',NULL),(258,NULL,10000.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'BTC',NULL),(259,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'EOS',NULL),(260,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'ETH',NULL),(261,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'LINK',NULL),(262,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'BCH',NULL),(263,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'LTC',NULL),(264,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'ETC',NULL),(265,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'FIL',NULL),(266,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'SHIB',NULL),(267,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'DOT',NULL),(268,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'ADA',NULL),(269,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'DOGE',NULL),(270,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'MASK',NULL),(271,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'DASH',NULL),(272,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'TRX',NULL),(273,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'SOL',NULL),(274,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'BNB',NULL),(275,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'AVAX',NULL),(276,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'RUSK',NULL),(277,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'TRUMP',NULL),(278,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'UNI',NULL),(279,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'PEPE',NULL),(280,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'AAVE',NULL),(281,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'POL',NULL),(282,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'CRV',NULL),(283,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'CAKE',NULL),(284,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'PENDLE',NULL),(285,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'WIF',NULL),(286,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'AR',NULL),(287,NULL,0.0000000000000000,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'XRP',NULL),(288,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'USDT',NULL),(289,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'BTC',NULL),(290,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'EOS',NULL),(291,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'ETH',NULL),(292,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'LINK',NULL),(293,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'BCH',NULL),(294,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'LTC',NULL),(295,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'ETC',NULL),(296,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'FIL',NULL),(297,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'SHIB',NULL),(298,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'DOT',NULL),(299,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'ADA',NULL),(300,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'DOGE',NULL),(301,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'MASK',NULL),(302,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'DASH',NULL),(303,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'TRX',NULL),(304,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'SOL',NULL),(305,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'BNB',NULL),(306,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'AVAX',NULL),(307,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'RUSK',NULL),(308,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'TRUMP',NULL),(309,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'UNI',NULL),(310,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'PEPE',NULL),(311,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'AAVE',NULL),(312,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'POL',NULL),(313,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'CRV',NULL),(314,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'CAKE',NULL),(315,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'PENDLE',NULL),(316,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'WIF',NULL),(317,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'AR',NULL),(318,NULL,0.0000000000000000,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'XRP',NULL),(319,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'USDT',NULL),(320,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'BTC',NULL),(321,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'EOS',NULL),(322,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'ETH',NULL),(323,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'LINK',NULL),(324,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'BCH',NULL),(325,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'LTC',NULL),(326,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'ETC',NULL),(327,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'FIL',NULL),(328,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'SHIB',NULL),(329,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'DOT',NULL),(330,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'ADA',NULL),(331,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'DOGE',NULL),(332,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'MASK',NULL),(333,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'DASH',NULL),(334,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'TRX',NULL),(335,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'SOL',NULL),(336,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'BNB',NULL),(337,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'AVAX',NULL),(338,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'RUSK',NULL),(339,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'TRUMP',NULL),(340,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'UNI',NULL),(341,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'PEPE',NULL),(342,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'AAVE',NULL),(343,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'POL',NULL),(344,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'CRV',NULL),(345,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'CAKE',NULL),(346,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'PENDLE',NULL),(347,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'WIF',NULL),(348,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'AR',NULL),(349,NULL,0.0000000000000000,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'XRP',NULL),(350,NULL,30041.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'USDT',NULL),(351,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'BTC',NULL),(352,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'EOS',NULL),(353,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'ETH',NULL),(354,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'LINK',NULL),(355,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'BCH',NULL),(356,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'LTC',NULL),(357,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'ETC',NULL),(358,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'FIL',NULL),(359,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'SHIB',NULL),(360,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'DOT',NULL),(361,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'ADA',NULL),(362,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'DOGE',NULL),(363,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'MASK',NULL),(364,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'DASH',NULL),(365,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'TRX',NULL),(366,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'SOL',NULL),(367,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'BNB',NULL),(368,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'AVAX',NULL),(369,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'RUSK',NULL),(370,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'TRUMP',NULL),(371,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'UNI',NULL),(372,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'PEPE',NULL),(373,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'AAVE',NULL),(374,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'POL',NULL),(375,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'CRV',NULL),(376,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'CAKE',NULL),(377,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'PENDLE',NULL),(378,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'WIF',NULL),(379,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'AR',NULL),(380,NULL,0.0000000000000000,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'XRP',NULL),(381,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'USDT',NULL),(382,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'BTC',NULL),(383,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'EOS',NULL),(384,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'ETH',NULL),(385,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'LINK',NULL),(386,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'BCH',NULL),(387,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'LTC',NULL),(388,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'ETC',NULL),(389,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'FIL',NULL),(390,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'SHIB',NULL),(391,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'DOT',NULL),(392,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'ADA',NULL),(393,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'DOGE',NULL),(394,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'MASK',NULL),(395,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'DASH',NULL),(396,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'TRX',NULL),(397,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'SOL',NULL),(398,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'BNB',NULL),(399,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'AVAX',NULL),(400,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'RUSK',NULL),(401,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'TRUMP',NULL),(402,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'UNI',NULL),(403,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'PEPE',NULL),(404,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'AAVE',NULL),(405,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'POL',NULL),(406,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'CRV',NULL),(407,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'CAKE',NULL),(408,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'PENDLE',NULL),(409,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'WIF',NULL),(410,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'AR',NULL),(411,NULL,0.0000000000000000,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'XRP',NULL),(412,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'USDT',NULL),(413,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'BTC',NULL),(414,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'EOS',NULL),(415,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'ETH',NULL),(416,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'LINK',NULL),(417,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'BCH',NULL),(418,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'LTC',NULL),(419,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'ETC',NULL),(420,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'FIL',NULL),(421,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'SHIB',NULL),(422,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'DOT',NULL),(423,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'ADA',NULL),(424,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'DOGE',NULL),(425,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'MASK',NULL),(426,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'DASH',NULL),(427,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'TRX',NULL),(428,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'SOL',NULL),(429,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'BNB',NULL),(430,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'AVAX',NULL),(431,NULL,200000.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'RUSK',NULL),(432,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'TRUMP',NULL),(433,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'UNI',NULL),(434,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'PEPE',NULL),(435,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'AAVE',NULL),(436,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'POL',NULL),(437,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'CRV',NULL),(438,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'CAKE',NULL),(439,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'PENDLE',NULL),(440,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'WIF',NULL),(441,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'AR',NULL),(442,NULL,0.0000000000000000,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'XRP',NULL),(443,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'USDT',NULL),(444,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'BTC',NULL),(445,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'EOS',NULL),(446,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'ETH',NULL),(447,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'LINK',NULL),(448,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'BCH',NULL),(449,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'LTC',NULL),(450,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'ETC',NULL),(451,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'FIL',NULL),(452,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'SHIB',NULL),(453,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'DOT',NULL),(454,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'ADA',NULL),(455,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'DOGE',NULL),(456,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'MASK',NULL),(457,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'DASH',NULL),(458,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'TRX',NULL),(459,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'SOL',NULL),(460,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'BNB',NULL),(461,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'AVAX',NULL),(462,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'RUSK',NULL),(463,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'TRUMP',NULL),(464,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'UNI',NULL),(465,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'PEPE',NULL),(466,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'AAVE',NULL),(467,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'POL',NULL),(468,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'CRV',NULL),(469,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'CAKE',NULL),(470,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'PENDLE',NULL),(471,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'WIF',NULL),(472,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'AR',NULL),(473,NULL,0.0000000000000000,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'XRP',NULL),(474,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'USDT',NULL),(475,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'BTC',NULL),(476,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'EOS',NULL),(477,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'ETH',NULL),(478,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'LINK',NULL),(479,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'BCH',NULL),(480,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'LTC',NULL),(481,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'ETC',NULL),(482,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'FIL',NULL),(483,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'SHIB',NULL),(484,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'DOT',NULL),(485,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'ADA',NULL),(486,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'DOGE',NULL),(487,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'MASK',NULL),(488,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'DASH',NULL),(489,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'TRX',NULL),(490,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'SOL',NULL),(491,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'BNB',NULL),(492,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'AVAX',NULL),(493,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'RUSK',NULL),(494,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'TRUMP',NULL),(495,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'UNI',NULL),(496,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'PEPE',NULL),(497,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'AAVE',NULL),(498,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'POL',NULL),(499,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'CRV',NULL),(500,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'CAKE',NULL),(501,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'PENDLE',NULL),(502,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'WIF',NULL),(503,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'AR',NULL),(504,NULL,0.0000000000000000,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'XRP',NULL),(505,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'USDT',NULL),(506,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'BTC',NULL),(507,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'EOS',NULL),(508,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'ETH',NULL),(509,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'LINK',NULL),(510,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'BCH',NULL),(511,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'LTC',NULL),(512,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'ETC',NULL),(513,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'FIL',NULL),(514,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'SHIB',NULL),(515,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'DOT',NULL),(516,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'ADA',NULL),(517,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'DOGE',NULL),(518,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'MASK',NULL),(519,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'DASH',NULL),(520,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'TRX',NULL),(521,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'SOL',NULL),(522,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'BNB',NULL),(523,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'AVAX',NULL),(524,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'RUSK',NULL),(525,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'TRUMP',NULL),(526,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'UNI',NULL),(527,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'PEPE',NULL),(528,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'AAVE',NULL),(529,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'POL',NULL),(530,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'CRV',NULL),(531,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'CAKE',NULL),(532,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'PENDLE',NULL),(533,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'WIF',NULL),(534,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'AR',NULL),(535,NULL,0.0000000000000000,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'XRP',NULL),(536,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'USDT',NULL),(537,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'BTC',NULL),(538,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'EOS',NULL),(539,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'ETH',NULL),(540,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'LINK',NULL),(541,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'BCH',NULL),(542,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'LTC',NULL),(543,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'ETC',NULL),(544,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'FIL',NULL),(545,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'SHIB',NULL),(546,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'DOT',NULL),(547,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'ADA',NULL),(548,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'DOGE',NULL),(549,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'MASK',NULL),(550,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'DASH',NULL),(551,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'TRX',NULL),(552,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'SOL',NULL),(553,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'BNB',NULL),(554,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'AVAX',NULL),(555,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'RUSK',NULL),(556,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'TRUMP',NULL),(557,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'UNI',NULL),(558,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'PEPE',NULL),(559,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'AAVE',NULL),(560,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'POL',NULL),(561,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'CRV',NULL),(562,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'CAKE',NULL),(563,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'PENDLE',NULL),(564,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'WIF',NULL),(565,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'AR',NULL),(566,NULL,0.0000000000000000,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'XRP',NULL),(567,NULL,5210000.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'USDT',NULL),(568,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'BTC',NULL),(569,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'EOS',NULL),(570,NULL,1000000.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'ETH',NULL),(571,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'LINK',NULL),(572,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'BCH',NULL),(573,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'LTC',NULL),(574,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'ETC',NULL),(575,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'FIL',NULL),(576,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'SHIB',NULL),(577,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'DOT',NULL),(578,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'ADA',NULL),(579,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'DOGE',NULL),(580,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'MASK',NULL),(581,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'DASH',NULL),(582,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'TRX',NULL),(583,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'SOL',NULL),(584,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'BNB',NULL),(585,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'AVAX',NULL),(586,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'RUSK',NULL),(587,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'TRUMP',NULL),(588,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'UNI',NULL),(589,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'PEPE',NULL),(590,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'AAVE',NULL),(591,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'POL',NULL),(592,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'CRV',NULL),(593,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'CAKE',NULL),(594,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'PENDLE',NULL),(595,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'WIF',NULL),(596,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'AR',NULL),(597,NULL,0.0000000000000000,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'XRP',NULL),(598,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'AGLD',NULL),(599,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'USDT',NULL),(600,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'BTC',NULL),(601,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'EOS',NULL),(602,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'ETH',NULL),(603,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'LINK',NULL),(604,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'BCH',NULL),(605,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'LTC',NULL),(606,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'ETC',NULL),(607,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'FIL',NULL),(608,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'SHIB',NULL),(609,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'DOT',NULL),(610,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'ADA',NULL),(611,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'DOGE',NULL),(612,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'MASK',NULL),(613,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'DASH',NULL),(614,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'TRX',NULL),(615,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'SOL',NULL),(616,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'BNB',NULL),(617,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'AVAX',NULL),(618,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'RUSK',NULL),(619,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'TRUMP',NULL),(620,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'UNI',NULL),(621,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'PEPE',NULL),(622,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'AAVE',NULL),(623,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'POL',NULL),(624,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'CRV',NULL),(625,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'CAKE',NULL),(626,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'PENDLE',NULL),(627,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'WIF',NULL),(628,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'AR',NULL),(629,NULL,0.0000000000000000,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'XRP',NULL),(630,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'AGLD',NULL),(631,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'USDT',NULL),(632,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'BTC',NULL),(633,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'EOS',NULL),(634,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'ETH',NULL),(635,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'LINK',NULL),(636,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'BCH',NULL),(637,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'LTC',NULL),(638,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'ETC',NULL),(639,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'FIL',NULL),(640,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'SHIB',NULL),(641,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'DOT',NULL),(642,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'ADA',NULL),(643,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'DOGE',NULL),(644,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'MASK',NULL),(645,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'DASH',NULL),(646,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'TRX',NULL),(647,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'SOL',NULL),(648,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'BNB',NULL),(649,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'AVAX',NULL),(650,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'RUSK',NULL),(651,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'TRUMP',NULL),(652,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'UNI',NULL),(653,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'PEPE',NULL),(654,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'AAVE',NULL),(655,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'POL',NULL),(656,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'CRV',NULL),(657,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'CAKE',NULL),(658,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'PENDLE',NULL),(659,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'WIF',NULL),(660,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'AR',NULL),(661,NULL,0.0000000000000000,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'XRP',NULL),(662,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'AGLD',NULL),(663,NULL,1.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'USDT',NULL),(664,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'BTC',NULL),(665,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'EOS',NULL),(666,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'ETH',NULL),(667,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'LINK',NULL),(668,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'BCH',NULL),(669,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'LTC',NULL),(670,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'ETC',NULL),(671,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'FIL',NULL),(672,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'SHIB',NULL),(673,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'DOT',NULL),(674,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'ADA',NULL),(675,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'DOGE',NULL),(676,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'MASK',NULL),(677,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'DASH',NULL),(678,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'TRX',NULL),(679,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'SOL',NULL),(680,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'BNB',NULL),(681,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'AVAX',NULL),(682,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'RUSK',NULL),(683,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'TRUMP',NULL),(684,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'UNI',NULL),(685,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'PEPE',NULL),(686,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'AAVE',NULL),(687,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'POL',NULL),(688,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'CRV',NULL),(689,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'CAKE',NULL),(690,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'PENDLE',NULL),(691,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'WIF',NULL),(692,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'AR',NULL),(693,NULL,0.0000000000000000,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'XRP',NULL),(694,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'AGLD',NULL),(695,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'USDT',NULL),(696,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'BTC',NULL),(697,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'EOS',NULL),(698,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'ETH',NULL),(699,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'LINK',NULL),(700,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'BCH',NULL),(701,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'LTC',NULL),(702,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'ETC',NULL),(703,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'FIL',NULL),(704,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'SHIB',NULL),(705,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'DOT',NULL),(706,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'ADA',NULL),(707,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'DOGE',NULL),(708,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'MASK',NULL),(709,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'DASH',NULL),(710,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'TRX',NULL),(711,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'SOL',NULL),(712,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'BNB',NULL),(713,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'AVAX',NULL),(714,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'HC',NULL),(715,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'TRUMP',NULL),(716,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'UNI',NULL),(717,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'PEPE',NULL),(718,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'AAVE',NULL),(719,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'POL',NULL),(720,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'CRV',NULL),(721,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'CAKE',NULL),(722,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'PENDLE',NULL),(723,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'WIF',NULL),(724,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'AR',NULL),(725,NULL,0.0000000000000000,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'XRP',NULL),(726,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'AGLD',NULL),(727,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'USDT',NULL),(728,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'BTC',NULL),(729,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'EOS',NULL),(730,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'ETH',NULL),(731,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'LINK',NULL),(732,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'BCH',NULL),(733,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'LTC',NULL),(734,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'ETC',NULL),(735,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'FIL',NULL),(736,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'SHIB',NULL),(737,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'DOT',NULL),(738,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'ADA',NULL),(739,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'DOGE',NULL),(740,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'MASK',NULL),(741,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'DASH',NULL),(742,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'TRX',NULL),(743,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'SOL',NULL),(744,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'BNB',NULL),(745,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'AVAX',NULL),(746,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'HC',NULL),(747,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'TRUMP',NULL),(748,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'UNI',NULL),(749,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'PEPE',NULL),(750,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'AAVE',NULL),(751,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'POL',NULL),(752,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'CRV',NULL),(753,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'CAKE',NULL),(754,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'PENDLE',NULL),(755,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'WIF',NULL),(756,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'AR',NULL),(757,NULL,0.0000000000000000,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'XRP',NULL),(758,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'AGLD',NULL),(759,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'USDT',NULL),(760,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'BTC',NULL),(761,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'EOS',NULL),(762,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'ETH',NULL),(763,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'LINK',NULL),(764,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'BCH',NULL),(765,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'LTC',NULL),(766,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'ETC',NULL),(767,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'FIL',NULL),(768,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'SHIB',NULL),(769,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'DOT',NULL),(770,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'ADA',NULL),(771,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'DOGE',NULL),(772,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'MASK',NULL),(773,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'DASH',NULL),(774,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'TRX',NULL),(775,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'SOL',NULL),(776,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'BNB',NULL),(777,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'AVAX',NULL),(778,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'HC',NULL),(779,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'TRUMP',NULL),(780,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'UNI',NULL),(781,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'PEPE',NULL),(782,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'AAVE',NULL),(783,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'POL',NULL),(784,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'CRV',NULL),(785,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'CAKE',NULL),(786,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'PENDLE',NULL),(787,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'WIF',NULL),(788,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'AR',NULL),(789,NULL,0.0000000000000000,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'XRP',NULL),(790,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'AGLD',NULL),(791,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'USDT',NULL),(792,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'BTC',NULL),(793,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'EOS',NULL),(794,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'ETH',NULL),(795,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'LINK',NULL),(796,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'BCH',NULL),(797,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'LTC',NULL),(798,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'ETC',NULL),(799,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'FIL',NULL),(800,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'SHIB',NULL),(801,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'DOT',NULL),(802,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'ADA',NULL),(803,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'DOGE',NULL),(804,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'MASK',NULL),(805,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'DASH',NULL),(806,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'TRX',NULL),(807,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'SOL',NULL),(808,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'BNB',NULL),(809,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'AVAX',NULL),(810,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'HC',NULL),(811,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'TRUMP',NULL),(812,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'UNI',NULL),(813,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'PEPE',NULL),(814,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'AAVE',NULL),(815,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'POL',NULL),(816,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'CRV',NULL),(817,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'CAKE',NULL),(818,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'PENDLE',NULL),(819,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'WIF',NULL),(820,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'AR',NULL),(821,NULL,0.0000000000000000,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'XRP',NULL),(822,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'AGLD',NULL),(823,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'USDT',NULL),(824,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'BTC',NULL),(825,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'EOS',NULL),(826,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'ETH',NULL),(827,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'LINK',NULL),(828,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'BCH',NULL),(829,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'LTC',NULL),(830,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'ETC',NULL),(831,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'FIL',NULL),(832,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'SHIB',NULL),(833,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'DOT',NULL),(834,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'ADA',NULL),(835,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'DOGE',NULL),(836,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'MASK',NULL),(837,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'DASH',NULL),(838,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'TRX',NULL),(839,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'SOL',NULL),(840,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'BNB',NULL),(841,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'AVAX',NULL),(842,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'HC',NULL),(843,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'TRUMP',NULL),(844,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'UNI',NULL),(845,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'PEPE',NULL),(846,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'AAVE',NULL),(847,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'POL',NULL),(848,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'CRV',NULL),(849,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'CAKE',NULL),(850,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'PENDLE',NULL),(851,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'WIF',NULL),(852,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'AR',NULL),(853,NULL,0.0000000000000000,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'XRP',NULL),(854,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'AGLD',NULL),(855,NULL,900.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'USDT',NULL),(856,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'BTC',NULL),(857,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'EOS',NULL),(858,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'ETH',NULL),(859,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'LINK',NULL),(860,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'BCH',NULL),(861,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'LTC',NULL),(862,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'ETC',NULL),(863,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'FIL',NULL),(864,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'SHIB',NULL),(865,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'DOT',NULL),(866,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'ADA',NULL),(867,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'DOGE',NULL),(868,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'MASK',NULL),(869,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'DASH',NULL),(870,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'TRX',NULL),(871,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'SOL',NULL),(872,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'BNB',NULL),(873,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'AVAX',NULL),(874,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'HC',NULL),(875,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'TRUMP',NULL),(876,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'UNI',NULL),(877,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'PEPE',NULL),(878,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'AAVE',NULL),(879,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'POL',NULL),(880,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'CRV',NULL),(881,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'CAKE',NULL),(882,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'PENDLE',NULL),(883,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'WIF',NULL),(884,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'AR',NULL),(885,NULL,0.0000000000000000,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'XRP',NULL),(886,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'AGLD',NULL),(887,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'USDT',NULL),(888,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'BTC',NULL),(889,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'EOS',NULL),(890,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'ETH',NULL),(891,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'LINK',NULL),(892,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'BCH',NULL),(893,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'LTC',NULL),(894,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'ETC',NULL),(895,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'FIL',NULL),(896,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'SHIB',NULL),(897,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'DOT',NULL),(898,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'ADA',NULL),(899,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'DOGE',NULL),(900,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'MASK',NULL),(901,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'DASH',NULL),(902,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'TRX',NULL),(903,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'SOL',NULL),(904,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'BNB',NULL),(905,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'AVAX',NULL),(906,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'HC',NULL),(907,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'TRUMP',NULL),(908,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'UNI',NULL),(909,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'PEPE',NULL),(910,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'AAVE',NULL),(911,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'POL',NULL),(912,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'CRV',NULL),(913,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'CAKE',NULL),(914,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'PENDLE',NULL),(915,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'WIF',NULL),(916,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'AR',NULL),(917,NULL,0.0000000000000000,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'XRP',NULL),(918,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'AGLD',NULL),(919,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'USDT',NULL),(920,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'BTC',NULL),(921,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'EOS',NULL),(922,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'ETH',NULL),(923,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'LINK',NULL),(924,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'BCH',NULL),(925,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'LTC',NULL),(926,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'ETC',NULL),(927,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'FIL',NULL),(928,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'SHIB',NULL),(929,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'DOT',NULL),(930,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'ADA',NULL),(931,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'DOGE',NULL),(932,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'MASK',NULL),(933,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'DASH',NULL),(934,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'TRX',NULL),(935,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'SOL',NULL),(936,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'BNB',NULL),(937,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'AVAX',NULL),(938,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'HC',NULL),(939,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'TRUMP',NULL),(940,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'UNI',NULL),(941,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'PEPE',NULL),(942,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'AAVE',NULL),(943,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'POL',NULL),(944,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'CRV',NULL),(945,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'CAKE',NULL),(946,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'PENDLE',NULL),(947,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'WIF',NULL),(948,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'AR',NULL),(949,NULL,0.0000000000000000,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'XRP',NULL),(950,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'AGLD',NULL),(951,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'USDT',NULL),(952,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'BTC',NULL),(953,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'EOS',NULL),(954,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'ETH',NULL),(955,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'LINK',NULL),(956,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'BCH',NULL),(957,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'LTC',NULL),(958,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'ETC',NULL),(959,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'FIL',NULL),(960,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'SHIB',NULL),(961,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'DOT',NULL),(962,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'ADA',NULL),(963,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'DOGE',NULL),(964,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'MASK',NULL),(965,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'DASH',NULL),(966,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'TRX',NULL),(967,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'SOL',NULL),(968,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'BNB',NULL),(969,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'AVAX',NULL),(970,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'HC',NULL),(971,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'TRUMP',NULL),(972,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'UNI',NULL),(973,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'PEPE',NULL),(974,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'AAVE',NULL),(975,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'POL',NULL),(976,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'CRV',NULL),(977,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'CAKE',NULL),(978,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'PENDLE',NULL),(979,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'WIF',NULL),(980,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'AR',NULL),(981,NULL,0.0000000000000000,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'XRP',NULL),(982,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'AGLD',NULL),(983,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'USDT',NULL),(984,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'BTC',NULL),(985,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'EOS',NULL),(986,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'ETH',NULL),(987,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'LINK',NULL),(988,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'BCH',NULL),(989,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'LTC',NULL),(990,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'ETC',NULL),(991,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'FIL',NULL),(992,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'SHIB',NULL),(993,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'DOT',NULL),(994,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'ADA',NULL),(995,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'DOGE',NULL),(996,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'MASK',NULL),(997,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'DASH',NULL),(998,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'TRX',NULL),(999,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'SOL',NULL),(1000,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'BNB',NULL),(1001,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'AVAX',NULL),(1002,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'HC',NULL),(1003,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'TRUMP',NULL),(1004,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'UNI',NULL),(1005,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'PEPE',NULL),(1006,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'AAVE',NULL),(1007,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'POL',NULL),(1008,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'CRV',NULL),(1009,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'CAKE',NULL),(1010,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'PENDLE',NULL),(1011,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'WIF',NULL),(1012,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'AR',NULL),(1013,NULL,0.0000000000000000,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'XRP',NULL),(1014,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'AGLD',NULL),(1015,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'USDT',NULL),(1016,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'BTC',NULL),(1017,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'EOS',NULL),(1018,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'ETH',NULL),(1019,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'LINK',NULL),(1020,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'BCH',NULL),(1021,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'LTC',NULL),(1022,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'ETC',NULL),(1023,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'FIL',NULL),(1024,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'SHIB',NULL),(1025,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'DOT',NULL),(1026,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'ADA',NULL),(1027,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'DOGE',NULL),(1028,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'MASK',NULL),(1029,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'DASH',NULL),(1030,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'TRX',NULL),(1031,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'SOL',NULL),(1032,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'BNB',NULL),(1033,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'AVAX',NULL),(1034,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'HC',NULL),(1035,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'TRUMP',NULL),(1036,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'UNI',NULL),(1037,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'PEPE',NULL),(1038,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'AAVE',NULL),(1039,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'POL',NULL),(1040,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'CRV',NULL),(1041,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'CAKE',NULL),(1042,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'PENDLE',NULL),(1043,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'WIF',NULL),(1044,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'AR',NULL),(1045,NULL,0.0000000000000000,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'XRP',NULL);
/*!40000 ALTER TABLE `member_wallet_fund` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member_wallet_option`
--

DROP TABLE IF EXISTS `member_wallet_option`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `member_wallet_option` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `account` varchar(80) DEFAULT NULL COMMENT '用户名',
  `balance` decimal(10,2) DEFAULT NULL COMMENT '可用余额',
  `frozen_balance` decimal(26,16) DEFAULT NULL COMMENT '冻结余额',
  `is_lock` int(11) DEFAULT '0' COMMENT '钱包不是锁定',
  `member_id` bigint(20) DEFAULT NULL,
  `to_released` decimal(18,8) DEFAULT NULL COMMENT '待释放总量',
  `version` int(11) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT NULL,
  `shouyi` decimal(10,2) DEFAULT NULL,
  `coinname` varchar(50) DEFAULT NULL COMMENT '币种名称：BTC  ETH...',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `fl00091` (`coin_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member_wallet_option`
--

LOCK TABLES `member_wallet_option` WRITE;
/*!40000 ALTER TABLE `member_wallet_option` DISABLE KEYS */;
INSERT INTO `member_wallet_option` VALUES (3,NULL,908.00,0.0000000000000000,0,14,NULL,NULL,NULL,NULL,'USDT'),(4,NULL,0.00,0.0000000000000000,0,15,NULL,NULL,NULL,NULL,'USDT'),(5,NULL,0.00,0.0000000000000000,0,16,NULL,NULL,NULL,NULL,'USDT'),(6,NULL,848.00,0.0000000000000000,0,17,NULL,NULL,NULL,NULL,'USDT'),(7,NULL,0.00,0.0000000000000000,0,18,NULL,NULL,NULL,NULL,'USDT'),(8,NULL,0.00,0.0000000000000000,0,19,NULL,NULL,NULL,NULL,'USDT'),(9,NULL,0.00,0.0000000000000000,0,20,NULL,NULL,NULL,NULL,'USDT'),(10,NULL,0.00,0.0000000000000000,0,21,NULL,NULL,NULL,NULL,'USDT'),(11,NULL,0.00,0.0000000000000000,0,22,NULL,NULL,NULL,NULL,'USDT'),(12,NULL,0.00,0.0000000000000000,0,23,NULL,NULL,NULL,NULL,'USDT'),(13,NULL,0.00,0.0000000000000000,0,24,NULL,NULL,NULL,NULL,'USDT'),(14,NULL,0.00,0.0000000000000000,0,25,NULL,NULL,NULL,NULL,'USDT'),(15,NULL,0.00,0.0000000000000000,0,26,NULL,NULL,NULL,NULL,'USDT'),(16,NULL,0.00,0.0000000000000000,0,27,NULL,NULL,NULL,NULL,'USDT'),(17,NULL,0.00,0.0000000000000000,0,28,NULL,NULL,NULL,NULL,'USDT'),(18,NULL,0.00,0.0000000000000000,0,29,NULL,NULL,NULL,NULL,'USDT'),(19,NULL,0.00,0.0000000000000000,0,30,NULL,NULL,NULL,NULL,'USDT'),(20,NULL,0.00,0.0000000000000000,0,31,NULL,NULL,NULL,NULL,'USDT'),(21,NULL,0.00,0.0000000000000000,0,32,NULL,NULL,NULL,NULL,'USDT'),(22,NULL,508.00,0.0000000000000000,0,33,NULL,NULL,NULL,NULL,'USDT'),(23,NULL,0.00,0.0000000000000000,0,34,NULL,NULL,NULL,NULL,'USDT'),(24,NULL,0.00,0.0000000000000000,0,35,NULL,NULL,NULL,NULL,'USDT'),(25,NULL,0.00,0.0000000000000000,0,36,NULL,NULL,NULL,NULL,'USDT'),(26,NULL,0.00,0.0000000000000000,0,37,NULL,NULL,NULL,NULL,'USDT'),(27,NULL,0.00,0.0000000000000000,0,38,NULL,NULL,NULL,NULL,'USDT');
/*!40000 ALTER TABLE `member_wallet_option` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `messages`
--

DROP TABLE IF EXISTS `messages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `messages` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `sender_id` int(11) DEFAULT NULL,
  `receiver_id` int(11) DEFAULT NULL,
  `title` varchar(255) NOT NULL,
  `content` text NOT NULL,
  `send_time` datetime NOT NULL,
  `is_read` tinyint(1) DEFAULT '0',
  `email` varchar(60) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `messages`
--

LOCK TABLES `messages` WRITE;
/*!40000 ALTER TABLE `messages` DISABLE KEYS */;
/*!40000 ALTER TABLE `messages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `micro_seconds`
--

DROP TABLE IF EXISTS `micro_seconds`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `micro_seconds` (
  `id` int(11) unsigned NOT NULL AUTO_INCREMENT,
  `seconds` int(11) unsigned NOT NULL COMMENT '??',
  `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '??:0.??,1.??',
  `profit_ratio` decimal(10,2) NOT NULL COMMENT '???',
  `min_amount` decimal(20,2) DEFAULT NULL COMMENT '????',
  `loss_ratio` decimal(10,2) DEFAULT NULL COMMENT '???',
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL,
  `max_amount` decimal(20,2) DEFAULT NULL,
  `fee` decimal(5,2) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `micro_seconds`
--

LOCK TABLES `micro_seconds` WRITE;
/*!40000 ALTER TABLE `micro_seconds` DISABLE KEYS */;
INSERT INTO `micro_seconds` VALUES (1,30,1,8.00,100.00,92.00,NULL,'2025-04-21 20:20:16',4999.00,NULL),(2,60,1,20.00,100.00,100.00,'2019-03-31 16:00:00','2024-06-21 17:27:49',9999999.00,NULL),(3,120,1,25.00,100.00,100.00,'2021-08-23 11:08:28','2025-04-06 10:14:33',9999999.00,NULL),(4,180,1,30.00,100.00,100.00,'2021-08-23 11:08:17','2025-04-06 10:14:58',9999999.00,NULL),(5,360,1,40.00,100.00,100.00,NULL,'2025-04-06 10:14:51',9999999.00,NULL);
/*!40000 ALTER TABLE `micro_seconds` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `platform_wallet`
--

DROP TABLE IF EXISTS `platform_wallet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `platform_wallet` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `token_address` varchar(255) DEFAULT NULL COMMENT 'ERC20地址',
  `chain_type` varchar(60) DEFAULT NULL,
  `chain_name` varchar(60) DEFAULT NULL,
  `contract_address` varchar(255) DEFAULT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `qrcode` varchar(255) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `create_by` int(11) DEFAULT NULL,
  `remark` varchar(100) DEFAULT NULL,
  `status` int(11) DEFAULT '0',
  `precision_val` int(3) DEFAULT '0',
  `min_val` decimal(16,6) DEFAULT NULL,
  `token_address2` varchar(100) DEFAULT NULL,
  `token_address3` varchar(100) DEFAULT NULL,
  `token_address4` varchar(100) DEFAULT NULL,
  `chain_name2` varchar(100) DEFAULT NULL,
  `chain_name1` varchar(100) DEFAULT NULL,
  `chain_name3` varchar(100) DEFAULT NULL,
  `chain_name4` varchar(100) DEFAULT NULL,
  `token_address1` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `platform_wallet`
--

LOCK TABLES `platform_wallet` WRITE;
/*!40000 ALTER TABLE `platform_wallet` DISABLE KEYS */;
INSERT INTO `platform_wallet` VALUES (2,'USDT','www.ymkuzhan.com',NULL,'TRC20',NULL,NULL,NULL,'2026-09-14 08:18:28',1,'',1,0,10.000000,'www.ymkuzhan.com','','','BSC','ERC20','','','www.ymkuzhan.com'),(3,'ETH','0x017aA6D6785979099D9b8D0263a4D192D7DE2baa',NULL,'ERC20',NULL,NULL,NULL,'2025-04-16 13:33:21',1,'以太坊收款地址',1,0,0.010000,'','','','','BEP20','','','0x0933ba1BF737312dbaaC140075b81f29287870Df'),(4,'BTC','bc1pxses3jsru4z3d8uuwctppg8msla3l96p74m7mu8vhkfpf4f96qesmrn0m8',NULL,'BTC',NULL,NULL,NULL,'2025-04-16 13:34:09',1,'比特币收款地址',1,0,0.001000,'','','','','','','',''),(6,'LTC','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 13:34:32',1,'',1,0,0.010000,'','','','','','','',''),(7,'TRX','TSGiemFKeFk5XUTgFXaUD43wBc6E8B6bWb',NULL,'TRC20',NULL,NULL,NULL,'2025-04-16 13:35:09',1,'',1,0,1.000000,'','','','','','','',''),(8,'ETC','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-03-29 03:08:27',1,'',1,0,0.010000,'','','','','','','',''),(9,'BCH','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-03-27 02:56:23',1,'',1,0,0.010000,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(10,'CRV','81Mo4u2LCF9S4rap4h7tfG66bM99Lq72rTZW47NhivuM',NULL,'PLO-1',NULL,NULL,NULL,'2025-04-16 13:41:53',1,'',1,0,1.000000,'','','','','ERC20','','','0x017aA6D6785979099D9b8D0263a4D192D7DE2baa'),(11,'MASK','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-03-27 03:15:32',1,'',1,0,0.100000,'0xd2FD58DbB64464c2bb14D0C86Bf90fA689Cd7617','','','polygon','Ethereum','','','0x017aA6D6785979099D9b8D0263a4D192D7DE2baa'),(13,'DASH','XdvWT9r84hcDAPMFSWefGrw2Er34XEQ4av',NULL,'Dash',NULL,NULL,NULL,'2025-03-29 03:08:12',1,'',1,0,0.100000,'','','','','','','',''),(14,'HC','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BSC',NULL,NULL,NULL,'2025-04-16 15:05:50',1,'平台币',1,0,1.000000,'','','','','','','',''),(15,'BNB','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:36:37',1,'',1,0,0.010000,'','','','','','','',''),(16,'LTC','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:40:46',1,'',1,0,0.010000,'','','','','','','',''),(17,'SOL','81Mo4u2LCF9S4rap4h7tfG66bM99Lq72rTZW47NhivuM',NULL,'SOL-1',NULL,NULL,NULL,'2025-04-16 14:42:03',1,'',1,0,0.010000,'','','','','','','',''),(18,'DOT','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:43:47',1,'',1,0,0.100000,'','','','','','','',''),(19,'UNI','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:45:19',1,'',1,0,0.010000,'','','','','ERC20','','','0x017aA6D6785979099D9b8D0263a4D192D7DE2baa'),(20,'FIL','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:46:17',1,'',1,0,0.100000,'','','','','','','',''),(21,'POL','0xd2FD58DbB64464c2bb14D0C86Bf90fA689Cd7617',NULL,'POL-1',NULL,NULL,NULL,'2025-04-16 14:46:53',1,'',1,0,0.100000,'','','','','','','',''),(22,'DOGE','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:48:17',1,'',1,0,0.100000,'','','','','','','',''),(23,'EOS','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:49:06',1,'',1,0,1.000000,'','','','','','','',''),(24,'SHIB','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:56:10',1,'',1,0,20.000000,'','','','','','','',''),(25,'LINK','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:51:26',1,'',1,0,0.100000,'81Mo4u2LCF9S4rap4h7tfG66bM99Lq72rTZW47NhivuM','','','SOL-1','TRC20','','','0x017aA6D6785979099D9b8D0263a4D192D7DE2baa'),(26,'XRP','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:52:17',1,'',1,0,0.100000,'','','','','','','',''),(27,'ADA','0x0933ba1BF737312dbaaC140075b81f29287870Df',NULL,'BEP20',NULL,NULL,NULL,'2025-04-16 14:52:46',1,'',1,0,0.100000,'','','','','','','','');
/*!40000 ALTER TABLE `platform_wallet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product_info`
--

DROP TABLE IF EXISTS `product_info`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `product_info` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `product_title` varchar(50) DEFAULT NULL COMMENT '产品名称',
  `product_title_title` varchar(50) DEFAULT NULL COMMENT '副标题',
  `product_type_id` varchar(50) DEFAULT NULL COMMENT '产品类型id',
  `product_type` varchar(20) DEFAULT NULL COMMENT '产品分类',
  `mix` decimal(11,3) DEFAULT NULL COMMENT '风控波动最小值',
  `max` decimal(11,3) DEFAULT NULL COMMENT '风控波动最大值',
  `from` varchar(20) DEFAULT NULL COMMENT '币种（from）',
  `to` varchar(20) DEFAULT NULL COMMENT '币种（to)',
  `rand` decimal(11,3) unsigned DEFAULT '10.000' COMMENT '随机波动范围',
  `product_code` varchar(50) DEFAULT NULL COMMENT '产品代码',
  `abbr` varchar(20) DEFAULT NULL COMMENT '产品缩写',
  `color_code` int(11) unsigned DEFAULT '1' COMMENT '颜色代码',
  `times` varchar(255) DEFAULT NULL COMMENT '时间玩法 英文逗号分隔',
  `minimum` varchar(255) DEFAULT NULL COMMENT '最低投注金额 英文逗号间隔',
  `maximum` varchar(255) DEFAULT NULL COMMENT '最高投注金额 英文逗号分隔',
  `ratio` varchar(255) DEFAULT NULL COMMENT '盈亏比例 英文逗号分隔 百分比',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `isshow` int(1) unsigned DEFAULT '1' COMMENT '是否显示 0 不显示 1 显示',
  `cn_description` text COMMENT '中文简介',
  `en_description` text COMMENT '英文简介',
  `publishtime` varchar(100) DEFAULT NULL COMMENT '发布时间',
  `publishnum` varchar(255) DEFAULT '0' COMMENT '发布数量',
  `monday` varchar(255) DEFAULT NULL COMMENT '周一',
  `tuesday` varchar(255) DEFAULT NULL COMMENT '周二',
  `wednesday` varchar(255) DEFAULT NULL COMMENT '周三',
  `thursday` varchar(255) DEFAULT NULL COMMENT '周四',
  `friday` varchar(255) DEFAULT NULL COMMENT '周五',
  `saturday` varchar(255) DEFAULT NULL COMMENT '周六',
  `sunday` varchar(255) DEFAULT NULL COMMENT '周日',
  `forex` smallint(1) DEFAULT '1',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='产品列表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product_info`
--

LOCK TABLES `product_info` WRITE;
/*!40000 ALTER TABLE `product_info` DISABLE KEYS */;
INSERT INTO `product_info` VALUES (9,'CNY/USD','USDCNY','2','Foreign exchange',0.001,0.005,'USDCNY','USDCNY',0.005,'USDCNY','USDCNY',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/人民币','USDCNY','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(10,'GBP/USD','USDGBP','2','Foreign exchange',0.001,0.005,'USDGBP','USDGBP',0.005,'USDGBP','USDGBP',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/英镑','USDGBP','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(11,'EUR/USD','USDEUR','2','Foreign exchange',0.001,0.005,'USDEUR','USDEUR',0.005,'USDEUR','USDEUR',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/欧元','USDEUR','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(12,'JPY/USD','USDJPY','2','Foreign exchange',0.001,0.005,'USDJPY','USDJPY',0.005,'USDJPY','USDJPY',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/日元','USDJPY','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(13,'KRW/USD','USDKRW','2','Foreign exchange',0.001,0.005,'USDKRW','USDKRW',0.005,'USDKRW','USDKRW',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/韩元','USDKRW','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(14,'AUD/USD','USDAUD','2','Foreign exchange',0.001,0.005,'USDAUD','USDAUD',0.005,'USDAUD','USDAUD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/澳元','USDAUD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(15,'CAD/USD','USDCAD','2','Foreign exchange',0.001,0.005,'USDCAD','USDCAD',0.005,'USDCAD','USDCAD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/加元','USDCAD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(16,'THB/USD','USDTHB','2','Foreign exchange',0.001,0.005,'USDTHB','USDTHB',0.005,'USDTHB','USDTHB',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/泰铢','USDTHB','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(17,'SGD/USD','USDSGD','2','Foreign exchange',0.001,0.005,'USDSGD','USDSGD',0.005,'USDSGD','USDSGD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,' 美元/新元','USDSGD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(18,'TWD/USD','USDTWD','2','Foreign exchange',0.001,0.005,'USDTWD','USDTWD',0.005,'USDTWD','USDTWD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/台币','USDTWD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(19,'HKD/USD','USDHKD','2','Foreign exchange',0.001,0.005,'USDHKD','USDHKD',0.005,'USDHKD','USDHKD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美元/港元','USDHKD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(20,'LUNA/USDT','LUNA/USDT','1','USDT',0.001,0.005,'LUNA','USDT',0.005,'LUNA-USDT','LUNA/USDT',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'LUNA/USDT','LUNA/USDT','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(22,'LINK/USDT','LINK/USDT','1','USDT',0.001,0.003,'LINK','USDT',0.005,'LINK-USDT','LINK/USDT',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'LINK/USDT','LINK/USDT','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(23,'AU','XAUUSD','2','Foreign exchange',0.001,0.005,'XAUUSD','XAUUSD',0.005,'XAUUSD','XAUUSD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'现货黄金(伦敦金)','XAUUSD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(24,'AG','XAGUSD','2','Foreign exchange',0.001,0.005,'XAGUSD','XAGUSD',0.005,'XAGUSD','XAGUSD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'现货白银(伦敦金)','XAGUSD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(25,'USOIL','USOIL','2','Foreign exchange',0.001,0.005,'USOIL','USOIL',0.005,'USOUSD','USOIL',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美国原油','USOIL','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1),(27,'NGAS','NATGAS','2','Foreign exchange',0.001,0.005,'XNGUSD','XNGUSD',0.005,'XNGUSD','XNGUSD',1,'1,2,3,5,7','10,100,500,1000,1500','5000,10000,50000,200000,500000','75,80,85,95,100',NULL,1,'美国天然气','XNGUSD','2011-11-09','1000000000','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59','00:00:00,23:59:59',1);
/*!40000 ALTER TABLE `product_info` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `second_orders`
--

DROP TABLE IF EXISTS `second_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `second_orders` (
  `id` int(11) unsigned NOT NULL AUTO_INCREMENT,
  `member_id` int(10) unsigned NOT NULL DEFAULT '0' COMMENT '用户ID',
  `symbol` varchar(20) DEFAULT NULL COMMENT '交易币种',
  `coin_id` varchar(20) NOT NULL DEFAULT '0' COMMENT '币种名称',
  `type` tinyint(4) NOT NULL DEFAULT '0',
  `is_insurance` tinyint(4) DEFAULT '0' COMMENT '????:0.?,1.???2???',
  `seconds` int(11) unsigned NOT NULL DEFAULT '0' COMMENT '??',
  `amount` decimal(20,8) unsigned NOT NULL COMMENT '????',
  `open_price` decimal(20,8) unsigned NOT NULL COMMENT '???',
  `end_price` decimal(20,8) unsigned NOT NULL COMMENT '???',
  `fee` decimal(20,8) unsigned NOT NULL COMMENT '???',
  `profit_ratio` decimal(20,2) unsigned NOT NULL COMMENT '???',
  `loss_ratio` decimal(20,2) DEFAULT NULL,
  `fact_profits` decimal(20,8) NOT NULL COMMENT '实际盈亏金额',
  `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '??:1.???,2.???,3.???',
  `pre_profit_result` tinyint(4) DEFAULT '0' COMMENT '??????:-1.??,0.???,1.??',
  `profit_result` tinyint(4) DEFAULT '0' COMMENT '????:-1.??,0.?,1.??',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `updated_at` timestamp NULL DEFAULT NULL COMMENT '????',
  `handled_at` timestamp NULL DEFAULT NULL COMMENT '????',
  `complete_at` timestamp NULL DEFAULT NULL COMMENT '????',
  `return_at` timestamp NULL DEFAULT NULL COMMENT '????????',
  `agent_path` varchar(2048) DEFAULT '1' COMMENT '?????',
  `u` decimal(20,2) DEFAULT NULL,
  `lang` varchar(50) DEFAULT NULL,
  `category` int(4) DEFAULT '0' COMMENT '0:虚拟币 1：股票 2：外汇 3：其他待定',
  `account` varchar(120) DEFAULT NULL COMMENT '会员地址',
  `updatetime` bigint(20) DEFAULT '0' COMMENT '结算时间',
  `orignal_symbol` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `user_id` (`member_id`) USING BTREE,
  KEY `match_id` (`symbol`) USING BTREE,
  KEY `currency_id` (`coin_id`) USING BTREE,
  KEY `type` (`type`) USING BTREE,
  KEY `status` (`status`) USING BTREE,
  KEY `seconds` (`seconds`) USING BTREE,
  KEY `profit_result` (`profit_result`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `second_orders`
--

LOCK TABLES `second_orders` WRITE;
/*!40000 ALTER TABLE `second_orders` DISABLE KEYS */;
INSERT INTO `second_orders` VALUES (1,17,'BTC','0',1,0,30,0.00000000,100768.86000000,100776.52000000,2.00000000,8.00,92.00,16.00000000,1,0,1,'2025-05-08 16:32:33',NULL,NULL,'2025-05-08 16:32:33',NULL,'1',200.00,NULL,0,'472504519@qq.com',1746721983114,''),(2,17,'BTC','0',1,0,30,0.00000000,103619.05000000,103597.88000000,1.00000000,8.00,92.00,92.00000000,1,0,-1,'2025-05-14 19:25:02',NULL,NULL,'2025-05-14 19:25:02',NULL,'1',100.00,NULL,0,'472504519@qq.com',1747250732112,''),(3,17,'BTC','0',1,0,30,0.00000000,103775.21000000,103791.24000000,1.00000000,8.00,92.00,8.00000000,1,0,1,'2025-05-16 10:02:49',NULL,NULL,'2025-05-16 10:02:49',NULL,'1',100.00,NULL,0,'472504519@qq.com',1747389799512,''),(4,17,'BTC','0',1,0,30,0.00000000,103805.13000000,103771.72000000,1.00000000,8.00,92.00,92.00000000,1,0,-1,'2025-05-16 10:03:27',NULL,NULL,'2025-05-16 10:03:27',NULL,'1',100.00,NULL,0,'472504519@qq.com',1747389837512,''),(5,17,'BTC','0',1,0,30,0.00000000,103730.15000000,103768.02000000,1.00000000,8.00,92.00,8.00000000,1,0,1,'2025-05-16 10:05:00',NULL,NULL,'2025-05-16 10:05:00',NULL,'1',100.00,NULL,0,'472504519@qq.com',1747389930507,''),(6,33,'BTC','0',1,0,30,0.00000000,107270.63000000,107257.23000000,1.00000000,8.00,92.00,92.00000000,1,0,-1,'2025-06-28 19:41:45',NULL,NULL,'2025-06-28 19:41:45',NULL,'1',100.00,NULL,0,'abc202201tatq@gmail.com',1751139735082,''),(7,14,'BTC','0',1,0,30,0.00000000,76752.78000000,76750.01000000,1.00000000,8.00,92.00,92.00000000,1,0,-1,'2026-09-14 00:24:09',NULL,NULL,'2026-09-14 00:24:09',NULL,'1',100.00,NULL,0,'user@ymkuzhan.com',1789345480124,'');
/*!40000 ALTER TABLE `second_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stock`
--

DROP TABLE IF EXISTS `stock`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `stock` (
  `id` int(11) NOT NULL,
  `code` varchar(18) DEFAULT NULL COMMENT ' 产品代码',
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `Close` varchar(25) DEFAULT NULL,
  `volume` varchar(100) DEFAULT NULL,
  `recommend` int(11) DEFAULT '0',
  `img` varchar(255) DEFAULT NULL COMMENT '各种货币的图片',
  `point_low` varchar(18) DEFAULT '0.00000' COMMENT '波动最小值',
  `point_top` varchar(18) DEFAULT '0.00000' COMMENT '波动最大值',
  `rands` varchar(18) DEFAULT '0.00000' COMMENT '随机波动范围',
  `protime_1` decimal(5,2) NOT NULL,
  `protime_2` decimal(5,2) NOT NULL,
  `protime_3` decimal(5,2) NOT NULL,
  `protime_4` decimal(5,2) NOT NULL,
  `proscale_1` varchar(255) DEFAULT NULL,
  `proscale_2` varchar(255) DEFAULT NULL,
  `proscale_3` varchar(255) DEFAULT NULL,
  `proscale_4` varchar(255) DEFAULT NULL,
  `lossrate_1` varchar(255) DEFAULT NULL,
  `lossrate_2` varchar(255) DEFAULT NULL,
  `lossrate_3` varchar(255) DEFAULT NULL,
  `lossrate_4` varchar(255) DEFAULT NULL,
  `opentime_1` varchar(255) DEFAULT NULL COMMENT '开启交易时间',
  `opentime_2` varchar(255) DEFAULT NULL,
  `opentime_3` varchar(255) DEFAULT NULL,
  `opentime_4` varchar(255) DEFAULT NULL,
  `opentime_5` varchar(255) DEFAULT NULL,
  `opentime_6` varchar(255) DEFAULT NULL,
  `opentime_7` varchar(255) DEFAULT NULL,
  `content` text COMMENT '备注',
  `Price` varchar(25) DEFAULT NULL,
  `Open` varchar(25) DEFAULT NULL,
  `High` varchar(25) DEFAULT NULL,
  `Low` varchar(25) DEFAULT NULL,
  `Diff` varchar(25) DEFAULT NULL,
  `DiffRate` varchar(25) DEFAULT NULL,
  `UpdateTime` int(11) NOT NULL DEFAULT '0',
  `is_deal` int(11) NOT NULL DEFAULT '0' COMMENT '是否开启',
  `isopen` int(11) DEFAULT '1',
  `sort` int(11) NOT NULL DEFAULT '0',
  `time` int(11) DEFAULT NULL COMMENT '添加时间',
  `isdelete` int(11) DEFAULT '0',
  `iskq` int(11) DEFAULT '0' COMMENT '1：开启，0关闭',
  `showps` int(11) DEFAULT '0' COMMENT '前台显示盈亏比',
  `showps2` int(11) DEFAULT '0',
  `upps` varchar(32) DEFAULT NULL,
  `downps` varchar(32) DEFAULT NULL,
  `category` int(11) DEFAULT '0',
  `chg` varchar(100) DEFAULT NULL,
  `clone_name` varchar(50) DEFAULT NULL,
  `is_forex` smallint(6) DEFAULT '0',
  `open_close_ymd` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=MyISAM DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stock`
--

LOCK TABLES `stock` WRITE;
/*!40000 ALTER TABLE `stock` DISABLE KEYS */;
INSERT INTO `stock` VALUES (45,'AAPL.US','Apple Inc','1992.800',NULL,1,'/upload/ab5161eecf4b7f3d/1b3cdc9c0ab53c1d.png','0.001','0.05','0.008',0.50,1.00,2.00,3.00,'3','5.5','7.3','8.3','5','9','9','9','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','<p>XAUUSD</p>\r\n','2000.810','1991.200','2004.500','1990.900','8.01','0.0040194700923324',1700843098,0,1,2,NULL,0,1,0,0,'','',0,NULL,NULL,0,NULL),(46,'PG.US','Procter & Gamble','12.170',NULL,0,'/upload/d746e761c46ba830/86be8371ebb878c7.png','0','0','0',4.00,4.00,4.00,4.00,'3.75','3.75','3.75','3.75','3.75','3.75','3.75','3.75','','','','','','','','<p>万科A</p>\r\n','12.120','12.190','12.300','12.080','-0.050000000000001','-0.0041084634346755',1700843099,0,1,46,NULL,0,1,0,0,NULL,NULL,0,NULL,NULL,0,NULL),(47,'\r\nGOOG.US','Alphabet','8.760',NULL,0,'/upload/c251d22b22a1cd90/2acf71e85715d7e1.png','0','0','0',4.00,4.00,4.00,4.00,'3.75','3.75','3.75','3.75','3.75','3.75','3.75','3.75','','','','','','','','<pre>\r\n龙头股份</pre>\r\n','8.000','8.600','8.600','7.900','-0.76','-0.08675799086758',1700843095,0,1,46,NULL,0,1,0,0,NULL,NULL,0,NULL,NULL,0,NULL),(76,'MSFT.US','Microsoft','16049.250',NULL,0,'/upload/6f868f59f303bc05/10a85b2f4b3299f8.png','0.001','0.005','0.003',1.00,3.00,10.00,20.00,'2','2','2','2','2','2','2','2','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','<p>台灣加權指數</p>\r\n','16008.075','16036.750','16086.500','15981.750','-41.174999999999','-0.0025655404458152',1700843095,0,1,35,NULL,0,1,0,0,'','',0,NULL,NULL,0,NULL),(53,'NVDA.US','NVIDIA Corp','77.100',NULL,1,'/upload/7b53036edf38ac97/93b95aea6719dc7c.png','0.01','0.05','0.008',3.00,5.00,10.00,20.00,'2.5','5.5','7.5','9.5','2.5','7.5','8.5','9.5','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','<p>原油</p>\r\n','76.802','76.790','77.090','75.310','-0.29799999999999','-0.003865110246433',1700843095,0,1,3,NULL,0,1,0,0,'','',0,NULL,NULL,0,NULL),(51,'TM.US','Toyota Motor','1786.000',NULL,0,'/upload/5f5f2dbbe73464ef/ac4b5485b82f5795.png','0.01','0.03','0.02',1.00,3.00,10.00,20.00,'2.5','2.5','2.5','2.5','2.5','2.5','2.5','2.5','','','','','','','','<p>贵州茅台</p>\r\n','1777.000','1789.000','1789.000','1775.000','-9','-0.0050391937290034',1700843095,0,1,46,NULL,0,1,0,0,NULL,NULL,0,NULL,NULL,0,NULL),(52,'AMZN.US','Amazon.com','11.990',NULL,0,'/upload/a304b18b755bc445/4662548278ded768.png','0.01','0.03','0.02',1.00,3.00,10.00,20.00,'2.5','2.5','2.5','2.5','2.5','2.5','2.5','2.5','9:30~11:30|13:00~15:00','9:30~11:30|13:00~15:00','9:30~11:30|13:00~15:00','9:30~11:30|13:00~15:00','9:30~11:30|13:00~15:00','','','<p>紫金矿业</p>\r\n','11.850','11.970','11.990','11.840','-0.14','-0.011676396997498',1700843095,0,1,46,NULL,0,1,0,0,NULL,NULL,0,NULL,NULL,0,NULL),(74,'TSLA.US','Tesla Inc','35318.000',NULL,0,'/upload/41c9367b8bdd7e1a/1ec1a9a1c27ae1d5.png','0.001','0.005','0.005',1.00,3.00,10.00,20.00,'2','2','2','2','2','2','2','2','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','00:00:00~11:59:59|12:00:00~23:59:59','','35415.700','35312.000','35440.000','35281.000','97.699999999997','0.0027662948071804',1700843094,0,1,35,NULL,0,1,0,0,'','',0,NULL,NULL,0,NULL);
/*!40000 ALTER TABLE `stock` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_advertise`
--

DROP TABLE IF EXISTS `sys_advertise`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_advertise` (
  `serial_number` varchar(255) DEFAULT NULL,
  `author` varchar(255) DEFAULT NULL,
  `content` text,
  `create_time` datetime DEFAULT NULL,
  `end_time` varchar(255) DEFAULT NULL,
  `link_url` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `start_time` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `location` int(11) DEFAULT NULL,
  `url` varchar(255) DEFAULT NULL,
  `lang` varchar(255) DEFAULT NULL,
  `id` int(10) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_advertise`
--

LOCK TABLES `sys_advertise` WRITE;
/*!40000 ALTER TABLE `sys_advertise` DISABLE KEYS */;
/*!40000 ALTER TABLE `sys_advertise` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `system_config`
--

DROP TABLE IF EXISTS `system_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `system_config` (
  `id` int(11) NOT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `title` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `system_config`
--

LOCK TABLES `system_config` WRITE;
/*!40000 ALTER TABLE `system_config` DISABLE KEYS */;
INSERT INTO `system_config` VALUES (1,'https://rceexchange.co/upload/2025-05-06/1746520872645.jpg','YMKUZHAN.COM');
/*!40000 ALTER TABLE `system_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_admin`
--

DROP TABLE IF EXISTS `t_admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_admin` (
  `username` varchar(50) DEFAULT NULL,
  `id` int(11) NOT NULL,
  `pwd` varchar(255) DEFAULT NULL,
  `google` varchar(255) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_admin`
--

LOCK TABLES `t_admin` WRITE;
/*!40000 ALTER TABLE `t_admin` DISABLE KEYS */;
/*!40000 ALTER TABLE `t_admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_admin_login_log`
--

DROP TABLE IF EXISTS `t_admin_login_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_admin_login_log` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `uid` int(11) DEFAULT NULL,
  `ip` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=93 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_admin_login_log`
--

LOCK TABLES `t_admin_login_log` WRITE;
/*!40000 ALTER TABLE `t_admin_login_log` DISABLE KEYS */;
INSERT INTO `t_admin_login_log` VALUES (1,'2024-11-11 04:34:20',1,'103.40.79.150'),(2,'2024-11-11 04:46:29',1,'65.181.16.50'),(3,'2024-11-11 05:36:27',1,'139.162.21.85'),(4,'2024-11-11 05:52:35',1,'43.252.80.149'),(5,'2024-11-11 16:42:12',1,'43.252.80.240'),(6,'2024-11-12 08:37:13',1,'101.44.82.92'),(7,'2024-11-17 11:15:37',1,'43.249.50.156'),(8,'2024-11-17 16:44:17',1,'43.230.11.242'),(9,'2024-11-18 14:55:51',1,'45.158.180.181'),(10,'2024-11-20 10:23:30',1,'101.44.82.70'),(11,'2025-01-18 09:09:38',1,'127.0.0.1'),(12,'2025-01-19 04:00:18',1,'127.0.0.1'),(13,'2025-01-29 12:17:05',1,'127.0.0.1'),(14,'2025-01-29 12:25:43',1,'127.0.0.1'),(15,'2025-01-31 13:38:36',1,'127.0.0.1'),(16,'2025-02-03 08:25:25',1,'127.0.0.1'),(17,'2025-02-08 15:32:08',1,'127.0.0.1'),(18,'2025-02-18 08:22:59',1,'127.0.0.1'),(19,'2025-02-25 11:46:48',1,'127.0.0.1'),(20,'2025-03-02 23:20:36',1,'127.0.0.1'),(21,'2025-03-03 12:41:03',1,'127.0.0.1'),(22,'2025-03-04 15:22:14',1,'127.0.0.1'),(23,'2025-03-04 15:22:48',1,'127.0.0.1'),(24,'2025-03-04 17:23:16',1,'8.212.61.162'),(25,'2025-03-05 07:24:01',1,'103.172.41.236'),(26,'2025-03-20 09:04:08',1,'127.0.0.1'),(27,'2025-03-21 10:24:24',1,'127.0.0.1'),(28,'2025-03-21 16:23:39',1,'127.0.0.1'),(29,'2025-03-22 07:37:43',1,'127.0.0.1'),(30,'2025-03-22 08:39:02',1,'127.0.0.1'),(31,'2025-03-24 14:52:59',1,'127.0.0.1'),(32,'2025-03-26 12:24:51',1,'103.43.162.163'),(33,'2025-03-26 13:09:52',1,'210.132.205.182'),(34,'2025-03-26 13:35:58',1,'46.232.121.101'),(35,'2025-03-26 14:14:55',1,'185.36.194.36'),(36,'2025-03-26 14:37:02',1,'43.252.208.133'),(37,'2025-03-26 16:58:40',1,'106.61.89.50'),(38,'2025-03-26 18:51:24',1,'103.43.162.150'),(39,'2025-03-27 03:39:59',1,'103.40.79.152'),(40,'2025-03-27 04:18:53',1,'106.61.89.50'),(41,'2025-03-28 17:21:29',1,'152.32.185.63'),(42,'2025-03-28 17:25:35',1,'152.32.172.215'),(43,'2025-03-30 06:08:10',1,'103.97.2.18'),(44,'2025-03-30 11:01:10',1,'61.166.195.69'),(45,'2025-03-30 13:23:26',1,'103.43.162.160'),(46,'2025-03-31 07:30:01',1,'101.44.82.230'),(47,'2025-04-02 14:40:07',1,'205.198.121.187'),(48,'2025-04-02 16:31:44',1,'61.166.195.69'),(49,'2025-04-02 19:58:57',1,'61.166.195.69'),(50,'2025-04-02 20:05:33',1,'103.97.2.32'),(51,'2025-04-03 15:33:10',1,'185.36.195.59'),(52,'2025-04-06 08:10:55',1,'222.221.187.89'),(53,'2025-04-07 17:58:50',1,'103.40.79.32'),(54,'2025-04-07 20:07:42',1,'103.97.2.202'),(55,'2025-04-08 06:35:11',1,'43.249.50.226'),(56,'2025-04-09 03:02:57',1,'222.221.187.89'),(57,'2025-04-10 07:06:08',1,'222.221.187.89'),(58,'2025-04-11 06:24:49',1,'202.43.234.103'),(59,'2025-04-13 13:03:14',1,'61.166.195.121'),(60,'2025-04-16 05:28:56',1,'61.166.195.121'),(61,'2025-04-16 05:47:17',1,'61.166.195.121'),(62,'2025-04-16 07:05:21',1,'61.166.195.121'),(63,'2025-04-16 09:00:18',1,'61.166.195.121'),(64,'2025-04-17 01:33:33',1,'61.166.195.121'),(65,'2025-04-17 15:06:18',1,'205.198.121.36'),(66,'2025-04-18 04:07:16',1,'103.147.45.129'),(67,'2025-04-18 04:19:02',1,'103.147.45.129'),(68,'2025-04-20 01:25:59',1,'165.154.21.118'),(69,'2025-04-22 14:13:12',1,'163.125.248.139'),(70,'2025-04-25 15:58:38',1,'223.160.200.37'),(71,'2025-04-25 16:06:06',1,'223.160.200.37'),(72,'2025-05-03 11:00:49',1,'103.14.33.53'),(73,'2025-05-04 11:30:09',1,'103.97.2.106'),(74,'2025-05-04 11:45:42',1,'103.167.134.116'),(75,'2025-05-05 06:30:47',1,'223.73.143.148'),(76,'2025-05-06 12:48:22',1,'101.44.82.71'),(77,'2025-05-14 21:02:48',1,'43.252.208.34'),(78,'2025-05-14 22:43:14',1,'45.201.141.94'),(79,'2025-05-15 04:41:17',1,'139.135.127.95'),(80,'2025-05-20 17:47:31',1,'101.44.81.189'),(81,'2025-05-20 17:48:38',1,'101.44.81.189'),(82,'2025-05-21 04:53:18',1,'222.129.134.75'),(83,'2025-05-28 10:17:29',1,'23.172.200.5'),(84,'2025-05-29 06:12:04',1,'171.25.193.78'),(85,'2025-05-29 06:46:12',1,'222.129.134.75'),(86,'2025-06-12 04:59:39',1,'203.186.9.253'),(87,'2025-06-12 09:04:41',1,'103.40.79.20'),(88,'2025-06-14 07:58:08',1,'103.97.2.79'),(89,'2025-06-18 12:41:59',1,'183.87.122.41'),(90,'2025-06-28 19:23:57',1,'103.97.2.77'),(91,'2026-09-13 23:42:38',1,'127.0.0.1'),(92,'2026-09-14 00:00:43',1,'127.0.0.1');
/*!40000 ALTER TABLE `t_admin_login_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_chat`
--

DROP TABLE IF EXISTS `t_chat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_chat` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `me` int(11) DEFAULT NULL,
  `other` int(11) DEFAULT NULL,
  `other_name` varchar(100) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `update_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_chat`
--

LOCK TABLES `t_chat` WRITE;
/*!40000 ALTER TABLE `t_chat` DISABLE KEYS */;
/*!40000 ALTER TABLE `t_chat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_config`
--

DROP TABLE IF EXISTS `t_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_config` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `key` varchar(50) DEFAULT NULL,
  `value` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_config`
--

LOCK TABLES `t_config` WRITE;
/*!40000 ALTER TABLE `t_config` DISABLE KEYS */;
/*!40000 ALTER TABLE `t_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_forex`
--

DROP TABLE IF EXISTS `t_forex`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_forex` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(18) DEFAULT NULL COMMENT ' 产品代码',
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `Close` varchar(25) DEFAULT NULL,
  `volume` varchar(100) DEFAULT NULL,
  `recommend` int(11) DEFAULT '0',
  `img` varchar(255) DEFAULT NULL COMMENT '各种货币的图片',
  `point_low` varchar(18) DEFAULT '0.00000' COMMENT '波动最小值',
  `point_top` varchar(18) DEFAULT '0.00000' COMMENT '波动最大值',
  `rands` varchar(18) DEFAULT '0.00000' COMMENT '随机波动范围',
  `protime1` decimal(5,2) NOT NULL,
  `protime2` decimal(5,2) NOT NULL,
  `protime3` decimal(5,2) NOT NULL,
  `protime4` decimal(5,2) NOT NULL,
  `proscale5` varchar(255) DEFAULT NULL,
  `proscale2` varchar(255) DEFAULT NULL,
  `proscale3` varchar(255) DEFAULT NULL,
  `proscale4` varchar(255) DEFAULT NULL,
  `lossrate1` varchar(255) DEFAULT NULL,
  `lossrate2` varchar(255) DEFAULT NULL,
  `lossrate3` varchar(255) DEFAULT NULL,
  `lossrate4` varchar(255) DEFAULT NULL,
  `opentime1` varchar(255) DEFAULT NULL COMMENT '开启交易时间',
  `opentime2` varchar(255) DEFAULT NULL,
  `opentime3` varchar(255) DEFAULT NULL,
  `opentime4` varchar(255) DEFAULT NULL,
  `opentime5` varchar(255) DEFAULT NULL,
  `opentime6` varchar(255) DEFAULT NULL,
  `opentime7` varchar(255) DEFAULT NULL,
  `content` text COMMENT '备注',
  `price` varchar(25) DEFAULT NULL,
  `Open` varchar(25) DEFAULT NULL,
  `High` varchar(25) DEFAULT NULL,
  `Low` varchar(25) DEFAULT NULL,
  `Diff` varchar(25) DEFAULT NULL,
  `DiffRate` varchar(25) DEFAULT NULL,
  `update_time` int(11) NOT NULL DEFAULT '0',
  `is_deal` int(11) NOT NULL DEFAULT '0' COMMENT '是否开启',
  `isopen` int(11) DEFAULT '1',
  `sort` int(11) NOT NULL DEFAULT '0',
  `time` int(11) DEFAULT NULL COMMENT '添加时间',
  `isdelete` int(11) DEFAULT '0',
  `iskq` int(11) DEFAULT '0' COMMENT '1：开启，0关闭',
  `showps` int(11) DEFAULT '0' COMMENT '前台显示盈亏比',
  `showps2` int(11) DEFAULT '0',
  `upps` varchar(32) DEFAULT NULL,
  `downps` varchar(32) DEFAULT NULL,
  `category` int(11) DEFAULT '0',
  `chg` varchar(100) DEFAULT NULL,
  `clone_name` varchar(50) DEFAULT NULL,
  `is_forex` smallint(6) DEFAULT '0',
  `open_close_ymd` varchar(100) DEFAULT NULL,
  `proscale1` varchar(255) DEFAULT NULL,
  `diff_rate` varchar(100) DEFAULT NULL,
  `spread` int(4) DEFAULT '0',
  `digits` int(4) DEFAULT '3',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=MyISAM AUTO_INCREMENT=4103 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_forex`
--

LOCK TABLES `t_forex` WRITE;
/*!40000 ALTER TABLE `t_forex` DISABLE KEYS */;
INSERT INTO `t_forex` VALUES (39,'AUDUSD',NULL,'1.27354',NULL,0,'/coin_forex/audusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1.27591','1.27253',NULL,NULL,0,0,1,0,1710536396,0,0,0,0,NULL,NULL,1,'-0.00158',NULL,1,NULL,NULL,NULL,8,5,'2024-11-10 11:04:48'),(835,'GBPUSD',NULL,'0.90771',NULL,0,'/coin_forex/hkdcny.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.90782','0.90670',NULL,NULL,0,0,0,0,1710536321,0,0,0,0,NULL,NULL,1,'+0.00035',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(20,'NZDUSD',NULL,'149.07',NULL,0,'/coin_forex/usdjpy.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'149.185','148.03',NULL,NULL,0,0,0,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.727',NULL,1,NULL,NULL,NULL,9,5,'2024-11-10 11:04:48'),(1,'USDCHF',NULL,'1.08882',NULL,0,'/coin_forex/eurusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1.09005','1.08735',NULL,NULL,0,0,0,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.00068',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(19,'USDCAD',NULL,'0.88385',NULL,0,'/coin_forex/usdchf.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.88532','0.88194',NULL,NULL,0,0,1,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.00033',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(23,'USDJPY',NULL,'7.82208',NULL,0,'/coin_forex/usdgkd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'7.82467','7.82074',NULL,NULL,0,0,0,0,1710536341,0,0,0,0,NULL,NULL,1,'-0.00079',NULL,1,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(13,'AUDJPY',NULL,'0.65615',NULL,0,'/coin_forex/audusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.65852','0.65525',NULL,NULL,0,0,1,0,1710536395,0,0,0,0,NULL,NULL,1,'-0.00169',NULL,1,NULL,NULL,NULL,10,3,'2024-11-10 11:04:48'),(410,'GOLD',NULL,'0.73851',NULL,0,'/coin_forex/cadusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.74020','0.73794',NULL,NULL,0,0,1,0,1710536312,0,0,0,0,NULL,NULL,1,'-0.00055',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(411,'CADJPY',NULL,NULL,NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,1,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(412,'EURAUD',NULL,NULL,NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(415,'EURCHF',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(416,'EURCAD',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(1410,'USOIL',NULL,'0.73851',NULL,0,'/coin_forex/cadusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.74020','0.73794',NULL,NULL,0,0,1,0,1710536312,0,0,0,0,NULL,NULL,1,'-0.00055',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(4102,'NGAS',NULL,'0.73851',NULL,0,'/coin_forex/cadusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.74020','0.73794',NULL,NULL,0,0,1,0,1710536312,0,0,0,0,NULL,NULL,1,'-0.00055',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48');
/*!40000 ALTER TABLE `t_forex` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_forex_copy1`
--

DROP TABLE IF EXISTS `t_forex_copy1`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_forex_copy1` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(18) DEFAULT NULL COMMENT ' 产品代码',
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `Close` varchar(25) DEFAULT NULL,
  `volume` varchar(100) DEFAULT NULL,
  `recommend` int(11) DEFAULT '0',
  `img` varchar(255) DEFAULT NULL COMMENT '各种货币的图片',
  `point_low` varchar(18) DEFAULT '0.00000' COMMENT '波动最小值',
  `point_top` varchar(18) DEFAULT '0.00000' COMMENT '波动最大值',
  `rands` varchar(18) DEFAULT '0.00000' COMMENT '随机波动范围',
  `protime1` decimal(5,2) NOT NULL,
  `protime2` decimal(5,2) NOT NULL,
  `protime3` decimal(5,2) NOT NULL,
  `protime4` decimal(5,2) NOT NULL,
  `proscale5` varchar(255) DEFAULT NULL,
  `proscale2` varchar(255) DEFAULT NULL,
  `proscale3` varchar(255) DEFAULT NULL,
  `proscale4` varchar(255) DEFAULT NULL,
  `lossrate1` varchar(255) DEFAULT NULL,
  `lossrate2` varchar(255) DEFAULT NULL,
  `lossrate3` varchar(255) DEFAULT NULL,
  `lossrate4` varchar(255) DEFAULT NULL,
  `opentime1` varchar(255) DEFAULT NULL COMMENT '开启交易时间',
  `opentime2` varchar(255) DEFAULT NULL,
  `opentime3` varchar(255) DEFAULT NULL,
  `opentime4` varchar(255) DEFAULT NULL,
  `opentime5` varchar(255) DEFAULT NULL,
  `opentime6` varchar(255) DEFAULT NULL,
  `opentime7` varchar(255) DEFAULT NULL,
  `content` text COMMENT '备注',
  `price` varchar(25) DEFAULT NULL,
  `Open` varchar(25) DEFAULT NULL,
  `High` varchar(25) DEFAULT NULL,
  `Low` varchar(25) DEFAULT NULL,
  `Diff` varchar(25) DEFAULT NULL,
  `DiffRate` varchar(25) DEFAULT NULL,
  `update_time` int(11) NOT NULL DEFAULT '0',
  `is_deal` int(11) NOT NULL DEFAULT '0' COMMENT '是否开启',
  `isopen` int(11) DEFAULT '1',
  `sort` int(11) NOT NULL DEFAULT '0',
  `time` int(11) DEFAULT NULL COMMENT '添加时间',
  `isdelete` int(11) DEFAULT '0',
  `iskq` int(11) DEFAULT '0' COMMENT '1：开启，0关闭',
  `showps` int(11) DEFAULT '0' COMMENT '前台显示盈亏比',
  `showps2` int(11) DEFAULT '0',
  `upps` varchar(32) DEFAULT NULL,
  `downps` varchar(32) DEFAULT NULL,
  `category` int(11) DEFAULT '0',
  `chg` varchar(100) DEFAULT NULL,
  `clone_name` varchar(50) DEFAULT NULL,
  `is_forex` smallint(6) DEFAULT '0',
  `open_close_ymd` varchar(100) DEFAULT NULL,
  `proscale1` varchar(255) DEFAULT NULL,
  `diff_rate` varchar(100) DEFAULT NULL,
  `spread` int(4) DEFAULT '0',
  `digits` int(4) DEFAULT '3',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=MyISAM AUTO_INCREMENT=836 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_forex_copy1`
--

LOCK TABLES `t_forex_copy1` WRITE;
/*!40000 ALTER TABLE `t_forex_copy1` DISABLE KEYS */;
INSERT INTO `t_forex_copy1` VALUES (39,'AUDUSD',NULL,'1.27354',NULL,0,'/coin_forex/gbpusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1.27591','1.27253',NULL,NULL,0,0,1,0,1710536396,0,0,0,0,NULL,NULL,1,'-0.00158',NULL,1,NULL,NULL,NULL,8,5,'2024-11-10 11:04:48'),(835,'GBPUSD',NULL,'0.90771',NULL,0,'/coin_forex/hkdcny.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.90782','0.90670',NULL,NULL,0,0,0,0,1710536321,0,0,0,0,NULL,NULL,1,'+0.00035',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(20,'NZDUSD',NULL,'149.07',NULL,0,'/coin_forex/usdjpy.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'149.185','148.03',NULL,NULL,0,0,0,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.727',NULL,1,NULL,NULL,NULL,9,5,'2024-11-10 11:04:48'),(1,'USDCHF',NULL,'1.08882',NULL,0,'/coin_forex/eurusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1.09005','1.08735',NULL,NULL,0,0,0,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.00068',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(19,'USDCAD',NULL,'0.88385',NULL,0,'/coin_forex/usdchf.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.88532','0.88194',NULL,NULL,0,0,1,0,1710536395,0,0,0,0,NULL,NULL,1,'+0.00033',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(23,'USDJPY',NULL,'7.82208',NULL,0,'/coin_forex/usdgkd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'7.82467','7.82074',NULL,NULL,0,0,0,0,1710536341,0,0,0,0,NULL,NULL,1,'-0.00079',NULL,1,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(13,'AUDJPY',NULL,'0.65615',NULL,0,'/coin_forex/audusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.65852','0.65525',NULL,NULL,0,0,1,0,1710536395,0,0,0,0,NULL,NULL,1,'-0.00169',NULL,1,NULL,NULL,NULL,10,3,'2024-11-10 11:04:48'),(410,'GOLD',NULL,'0.73851',NULL,0,'/coin_forex/cadusd.png','0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0.74020','0.73794',NULL,NULL,0,0,1,0,1710536312,0,0,0,0,NULL,NULL,1,'-0.00055',NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(411,'CADJPY',NULL,NULL,NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,1,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(412,'EURAUD',NULL,NULL,NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,1,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(413,'UKOIL',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,1,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(414,'UKOIL',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,3,'2024-11-10 11:04:48'),(415,'EURCHF',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48'),(416,'EURCAD',NULL,'0',NULL,0,NULL,'0.00000','0.00000','0.00000',0.00,0.00,0.00,0.00,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,NULL,0,0,0,0,NULL,NULL,0,NULL,NULL,0,NULL,NULL,NULL,0,5,'2024-11-10 11:04:48');
/*!40000 ALTER TABLE `t_forex_copy1` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_member`
--

DROP TABLE IF EXISTS `t_member`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_member` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `qr_code_url` varchar(255) DEFAULT NULL,
  `appeal_success_times` int(11) DEFAULT NULL,
  `appeal_times` int(11) DEFAULT NULL,
  `application_time` datetime DEFAULT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `bank` varchar(255) DEFAULT NULL,
  `branch` varchar(255) DEFAULT NULL,
  `card_no` varchar(255) DEFAULT NULL,
  `certified_business_apply_time` datetime DEFAULT NULL,
  `certified_business_check_time` datetime DEFAULT NULL,
  `certified_business_status` int(11) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `first_level` int(11) DEFAULT NULL,
  `google_date` datetime DEFAULT NULL,
  `google_key` varchar(255) DEFAULT NULL,
  `google_state` int(11) DEFAULT NULL,
  `id_number` varchar(255) DEFAULT NULL,
  `inviter_id` bigint(20) DEFAULT NULL,
  `jy_password` varchar(255) DEFAULT NULL COMMENT '支付密码',
  `last_login_time` datetime DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `district` varchar(255) DEFAULT NULL,
  `province` varchar(255) DEFAULT NULL,
  `login_count` int(11) DEFAULT NULL,
  `margin` varchar(255) DEFAULT NULL,
  `member_level` int(11) DEFAULT NULL,
  `mobile_phone` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `promotion_code` varchar(255) DEFAULT NULL,
  `publish_advertise` int(11) DEFAULT NULL,
  `real_name` varchar(255) DEFAULT NULL,
  `real_name_status` int(11) DEFAULT NULL,
  `registration_time` datetime DEFAULT NULL,
  `salt` varchar(255) DEFAULT NULL,
  `second_level` int(11) DEFAULT NULL,
  `sign_in_ability` bit(1) DEFAULT b'1',
  `status` int(11) DEFAULT NULL,
  `super_partner` varchar(255) DEFAULT NULL,
  `third_level` int(11) DEFAULT NULL,
  `token` varchar(255) DEFAULT NULL,
  `token_expire_time` datetime DEFAULT NULL,
  `transaction_status` int(11) DEFAULT NULL,
  `transactions` int(11) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  `qr_we_code_url` varchar(255) DEFAULT NULL,
  `local` varchar(255) DEFAULT NULL,
  `jifen` int(11) DEFAULT '0',
  `qd7` smallint(6) DEFAULT '0',
  `qd30` smallint(6) DEFAULT '0',
  `level` int(11) DEFAULT NULL,
  `is_trader` int(11) DEFAULT '0',
  `ip` varchar(50) DEFAULT NULL,
  `memo` varchar(255) DEFAULT NULL,
  `balance` decimal(10,2) DEFAULT NULL,
  `wechat` varchar(10) DEFAULT NULL,
  `address` varchar(100) DEFAULT NULL,
  `today_profit` decimal(10,2) DEFAULT NULL COMMENT '今日收益,0点后自动清0',
  `control_val` int(5) DEFAULT '0',
  `leverage` int(5) DEFAULT '100' COMMENT '用户杠杆',
  `family_name` varchar(50) DEFAULT NULL,
  `given_name` varchar(50) DEFAULT NULL,
  `country` varchar(40) DEFAULT NULL,
  `account_type` varchar(40) DEFAULT NULL,
  `postalcode` varchar(20) DEFAULT NULL,
  `income` varchar(40) DEFAULT NULL COMMENT '收入来源',
  `job` varchar(30) DEFAULT NULL,
  `netassets` varchar(30) DEFAULT NULL,
  `tran_type` varchar(30) DEFAULT NULL,
  `currency` varchar(30) DEFAULT NULL COMMENT '货币',
  `reference` varchar(30) DEFAULT NULL,
  `id_type` varchar(50) DEFAULT NULL,
  `file_a` varchar(120) DEFAULT NULL,
  `file_b` varchar(120) DEFAULT NULL,
  `file_c` varchar(120) DEFAULT NULL,
  `file_d` varchar(120) DEFAULT NULL,
  `sex` varchar(10) DEFAULT NULL,
  `idcard_no` varchar(50) DEFAULT NULL,
  `birthday` varchar(20) DEFAULT NULL,
  `c2c_merchant` smallint(1) DEFAULT '0',
  `future_trader` int(2) DEFAULT '0' COMMENT '1:合约交易员达人',
  `forex_trader` int(2) DEFAULT '0' COMMENT '1:外汇黄金交易员达人',
  `nickname` varchar(100) DEFAULT NULL COMMENT '昵称',
  `total_profit_loss` decimal(10,2) DEFAULT NULL COMMENT '累计盈亏',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `UK_gc3jmn7c2abyo3wf6syln5t2i` (`username`) USING BTREE,
  UNIQUE KEY `UK_mbmcqelty0fbrvxp1q58dn57t` (`email`) USING BTREE,
  UNIQUE KEY `UK_10ixebfiyeqolglpuye0qb49u` (`mobile_phone`) USING BTREE,
  KEY `FKbt72vgf5myy3uhygc90xna65j` (`local`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_member`
--

LOCK TABLES `t_member` WRITE;
/*!40000 ALTER TABLE `t_member` DISABLE KEYS */;
INSERT INTO `t_member` VALUES (14,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'user@ymkuzhan.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2026-09-14 09:04:58',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'E10ADC3949BA59ABBE56E057F20F883E','fwVkTDg',NULL,NULL,NULL,'2025-04-22 18:09:10',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'127.0.0.1',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,'亿码酷站',0.00),(15,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1187466646@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-24 15:58:52',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'13F14E0B7127519A5515B65EB39B5AD5','fwVkTDg',NULL,NULL,NULL,'2025-04-22 18:14:28',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'64.235.61.100',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(16,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'3550642647@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-30 11:58:17',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'08158FF02E3BC20480CED89FDF278BF5','fwVkTDg',NULL,NULL,NULL,'2025-04-22 18:17:40',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'223.104.85.239',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(17,NULL,NULL,NULL,'2025-05-09 00:52:08',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'472504519@qq.com',NULL,NULL,NULL,NULL,'4102928181811',NULL,NULL,'2025-06-12 01:44:26',NULL,NULL,NULL,NULL,NULL,1,NULL,'96E79218965EB72C92A549DD5A330112','fwVkTDg',NULL,'李世民',1,'2025-04-22 21:37:22',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'154.222.6.177',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(18,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'baiyiguoxue@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-23 11:58:03',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'21BB84FEC965FB0B09D97099DC8FCB62','fwVkTDg',NULL,NULL,NULL,'2025-04-23 00:06:59',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'156.146.53.85',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(19,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'707794473@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-28 17:30:34',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'DC483E80A7A0BD9EF71D8CF973673924','fwVkTDg',NULL,NULL,NULL,'2025-04-23 12:00:51',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'84.17.34.104',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(20,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'290350201@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-09 10:23:27',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'21BB84FEC965FB0B09D97099DC8FCB62','fwVkTDg',NULL,NULL,NULL,'2025-04-23 19:33:05',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'106.61.66.118',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(21,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'yingeng16@126.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-23 19:44:05',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'58F6065375361B590303B5E0E4381265','fwVkTDg',NULL,NULL,NULL,'2025-04-23 19:43:34',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'153.122.172.144',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(22,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1074567525@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-24 16:13:48',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0AF7E2B5DE36B7D56AB3A0B4352153FE','fwVkTDg',NULL,NULL,NULL,'2025-04-24 16:13:27',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'178.236.37.216',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(23,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'19323993683@163.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-04-29 13:01:03',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'22511CA23DF6E9F1C43033E749719F2B','fwVkTDg',NULL,NULL,NULL,'2025-04-29 13:00:41',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'192.124.176.83',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(24,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'assos@126.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-15 00:48:08',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'55511808BAF7F301B5270D7334A4CEC0','fwVkTDg',NULL,NULL,NULL,'2025-04-29 23:48:36',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'223.104.43.0',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(25,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'570511887@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-09 01:45:15',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'E1302635FD83A799803E9A300A18A0B4','fwVkTDg',NULL,NULL,NULL,'2025-05-09 01:44:46',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'38.123.137.203',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(26,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'abcd3@tecnnolu.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-15 01:14:25',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'55511808BAF7F301B5270D7334A4CEC0','fwVkTDg',NULL,NULL,NULL,'2025-05-10 19:58:29',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'14.116.141.140',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(27,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'ceshi202411@gmail.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-10 23:07:37',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'E10ADC3949BA59ABBE56E057F20F883E','fwVkTDg',NULL,NULL,NULL,'2025-05-10 23:04:43',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'98.96.211.124',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(28,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'15827462216@163.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-16 19:30:15',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'E86FDC2283AFF4717103F2D44D0610F7','fwVkTDg',NULL,NULL,NULL,'2025-05-16 19:26:34',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'38.54.106.62',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(29,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'xinxinx560@gmail.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-31 18:08:20',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'70032580AC7F76FBEAD8B82C0BB54A17','fwVkTDg',NULL,NULL,NULL,'2025-05-16 20:00:36',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'103.170.26.21',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(30,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'cristy@csgroupltd.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-22 15:51:21',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'90088B8E5E82480FBC4D68758F3E587F','fwVkTDg',NULL,NULL,NULL,'2025-05-22 15:40:45',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'114.246.238.15',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(31,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'48046993@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-22 16:06:07',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'18DF26A0B89A5BB04D6174E3EE775D33','fwVkTDg',NULL,NULL,NULL,'2025-05-22 16:05:54',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'36.112.207.155',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(32,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'k7sbc@dcpa.net',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-05-22 19:45:48',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'62B934609A568E7F6672FA1CF28A3363','fwVkTDg',NULL,NULL,NULL,'2025-05-22 19:45:33',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'94.130.27.233',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(33,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'abc202201tatq@gmail.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-29 04:13:45',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'96E79218965EB72C92A549DD5A330112','fwVkTDg',NULL,NULL,NULL,'2025-05-24 17:24:56',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'35.185.189.85',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(34,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'vobeji1807@eduhed.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-02 23:38:36',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'9F95C68E7CEFF25F65962A24E21B85C1','fwVkTDg',NULL,NULL,NULL,'2025-06-02 23:38:19',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'38.207.136.185',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(35,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'liyou0218@126.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-09 22:31:18',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'910B92DF4BD6EBE00F74F7D48148C55C','fwVkTDg',NULL,NULL,NULL,'2025-06-09 22:30:59',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'114.246.34.198',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(36,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'15777907757@163.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-24 05:35:31',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'ADA6F2B5B7BA3F1531E4C1E291CBE7B0','fwVkTDg',NULL,NULL,NULL,'2025-06-24 05:35:13',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'38.150.67.234',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(37,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'havenredcross@gmail.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-26 02:04:30',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'B16D4ED836A4AF603DB1E5E4A0432A7B','fwVkTDg',NULL,NULL,NULL,'2025-06-25 17:32:26',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'202.43.234.74',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00),(38,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'87041999@qq.com',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'2025-06-25 22:47:48',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'42E079C95B2D21596D6F956FC19B9D99','fwVkTDg',NULL,NULL,NULL,'2025-06-25 22:47:30',NULL,NULL,_binary '',NULL,NULL,NULL,NULL,NULL,0,NULL,NULL,NULL,NULL,0,0,0,NULL,0,'221.215.196.255',NULL,NULL,NULL,'',NULL,0,100,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'','null-nullnull',0,0,0,NULL,0.00);
/*!40000 ALTER TABLE `t_member` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_member_login_log`
--

DROP TABLE IF EXISTS `t_member_login_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_member_login_log` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `uid` int(11) DEFAULT NULL,
  `ip` varchar(30) DEFAULT NULL,
  `account` varchar(60) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=279 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_member_login_log`
--

LOCK TABLES `t_member_login_log` WRITE;
/*!40000 ALTER TABLE `t_member_login_log` DISABLE KEYS */;
INSERT INTO `t_member_login_log` VALUES (1,'2025-04-18 15:17:37',1,'43.252.208.40','290350201@qq.com'),(2,'2025-04-18 15:18:51',1,'43.252.208.40','290350201@qq.com'),(3,'2025-04-18 15:20:57',1,'43.252.208.43','290350201@qq.com'),(4,'2025-04-18 15:34:18',1,'205.198.121.16','290350201@qq.com'),(5,'2025-04-18 15:34:58',2,'172.104.173.17','1187466646@qq.com'),(6,'2025-04-18 15:36:12',3,'103.167.134.100','3550642647@qq.com'),(7,'2025-04-19 01:20:04',3,'38.60.161.37','3550642647@qq.com'),(8,'2025-04-19 01:20:06',3,'38.60.161.37','3550642647@qq.com'),(9,'2025-04-19 01:22:26',3,'103.43.162.136','3550642647@qq.com'),(10,'2025-04-19 01:27:16',3,'103.223.122.183','3550642647@qq.com'),(11,'2025-04-19 01:29:40',3,'103.223.122.148','3550642647@qq.com'),(12,'2025-04-19 01:32:26',1,'103.147.45.230','290350201@qq.com'),(13,'2025-04-19 01:36:24',3,'103.97.2.8','3550642647@qq.com'),(14,'2025-04-19 01:37:43',3,'103.97.2.10','3550642647@qq.com'),(15,'2025-04-19 09:10:45',1,'205.198.121.75','290350201@qq.com'),(16,'2025-04-19 10:01:21',1,'101.44.81.117','290350201@qq.com'),(17,'2025-04-19 10:08:26',1,'205.198.122.73','290350201@qq.com'),(18,'2025-04-19 10:08:26',1,'205.198.122.73','290350201@qq.com'),(19,'2025-04-19 13:18:04',1,'101.44.81.117','290350201@qq.com'),(20,'2025-04-19 13:36:08',6,'103.43.162.130','baiyiguoxue@qq.com'),(21,'2025-04-19 13:38:15',4,'156.146.53.78','690265232@qq.com'),(22,'2025-04-19 13:47:10',1,'103.43.162.132','290350201@qq.com'),(23,'2025-04-19 14:02:39',1,'101.44.81.117','290350201@qq.com'),(24,'2025-04-19 14:03:58',6,'101.44.81.117','baiyiguoxue@qq.com'),(25,'2025-04-19 14:33:51',4,'156.146.53.78','690265232@qq.com'),(26,'2025-04-19 14:42:09',6,'38.98.190.107','baiyiguoxue@qq.com'),(27,'2025-04-19 14:42:09',6,'38.98.190.107','baiyiguoxue@qq.com'),(28,'2025-04-19 14:42:11',6,'38.98.190.107','baiyiguoxue@qq.com'),(29,'2025-04-19 14:42:13',6,'38.98.190.107','baiyiguoxue@qq.com'),(30,'2025-04-19 15:45:45',6,'103.231.84.54','baiyiguoxue@qq.com'),(31,'2025-04-19 16:09:56',6,'172.104.173.17','baiyiguoxue@qq.com'),(32,'2025-04-19 16:11:29',6,'103.231.84.52','baiyiguoxue@qq.com'),(33,'2025-04-19 16:12:43',6,'172.104.173.17','baiyiguoxue@qq.com'),(34,'2025-04-20 01:24:43',7,'101.36.120.10','abc202201tatq@gmail.com'),(35,'2025-04-20 05:14:42',7,'205.198.121.100','abc202201tatq@gmail.com'),(36,'2025-04-20 05:14:45',7,'205.198.121.100','abc202201tatq@gmail.com'),(37,'2025-04-20 08:13:42',7,'103.40.79.36','test'),(38,'2025-04-20 08:25:23',7,'103.40.79.38','test'),(39,'2025-04-20 08:27:27',7,'103.40.79.37','test'),(40,'2025-04-20 08:28:58',7,'165.154.21.170','test'),(41,'2025-04-21 04:47:28',8,'103.40.79.19','290350201@qq.com'),(42,'2025-04-21 05:16:09',6,'103.40.79.19','baiyiguoxue@qq.com'),(43,'2025-04-21 08:30:48',6,'43.228.226.2','baiyiguoxue@qq.com'),(44,'2025-04-21 14:24:23',6,'101.44.81.251','baiyiguoxue@qq.com'),(45,'2025-04-21 14:38:48',8,'154.3.36.81','290350201@qq.com'),(46,'2025-04-21 19:10:56',7,'103.147.45.189','test'),(47,'2025-04-21 19:17:51',7,'205.198.121.171','test'),(48,'2025-04-21 19:26:23',7,'103.147.45.190','test'),(49,'2025-04-21 19:55:14',6,'156.146.53.85','baiyiguoxue@qq.com'),(50,'2025-04-21 19:58:50',6,'156.146.53.85','baiyiguoxue@qq.com'),(51,'2025-04-21 20:14:46',6,'156.146.53.85','baiyiguoxue@qq.com'),(52,'2025-04-22 03:40:51',6,'103.97.2.166','baiyiguoxue@qq.com'),(53,'2025-04-22 03:40:52',6,'103.97.2.166','baiyiguoxue@qq.com'),(54,'2025-04-22 05:19:37',6,'156.146.53.85','baiyiguoxue@qq.com'),(55,'2025-04-22 05:21:31',6,'156.146.53.85','baiyiguoxue@qq.com'),(56,'2025-04-22 05:23:35',6,'64.235.61.100','baiyiguoxue@qq.com'),(57,'2025-04-22 05:26:51',6,'64.235.61.100','baiyiguoxue@qq.com'),(58,'2025-04-22 05:31:03',6,'103.97.2.92','baiyiguoxue@qq.com'),(59,'2025-04-22 05:32:40',9,'103.97.2.93','3550642647@qq.com'),(60,'2025-04-22 05:34:27',6,'64.235.61.100','baiyiguoxue@qq.com'),(61,'2025-04-22 05:39:04',6,'156.146.53.85','baiyiguoxue@qq.com'),(62,'2025-04-22 08:23:30',10,'64.235.61.100','1316625545@qq.com'),(63,'2025-04-22 08:26:30',11,'64.235.61.100','3281187195@qq.com'),(64,'2025-04-22 08:38:13',12,'64.235.61.100','a1316625545@gmail.com'),(65,'2025-04-22 08:42:12',12,'156.146.53.85','a1316625545@gmail.com'),(66,'2025-04-22 08:42:13',12,'156.146.53.85','a1316625545@gmail.com'),(67,'2025-04-22 08:44:10',13,'156.146.53.85','wang17794307850@163.com'),(68,'2025-04-22 08:58:39',10,'64.235.61.100','1316625545@qq.com'),(69,'2025-04-22 08:58:40',10,'64.235.61.100','1316625545@qq.com'),(70,'2025-04-22 09:06:49',6,'156.146.53.78','baiyiguoxue@qq.com'),(71,'2025-04-22 09:06:50',6,'156.146.53.78','baiyiguoxue@qq.com'),(72,'2025-04-22 09:09:24',14,'156.146.53.78','wang17794307850@163.com'),(73,'2025-04-22 09:09:27',14,'156.146.53.78','wang17794307850@163.com'),(74,'2025-04-22 09:14:41',15,'64.235.61.100','1187466646@qq.com'),(75,'2025-04-22 09:14:43',15,'64.235.61.100','1187466646@qq.com'),(76,'2025-04-22 09:14:45',15,'64.235.61.100','1187466646@qq.com'),(77,'2025-04-22 09:18:16',16,'160.30.128.134','3550642647@qq.com'),(78,'2025-04-22 09:25:29',15,'64.235.61.100','1187466646@qq.com'),(79,'2025-04-22 09:28:16',15,'54.254.214.83','1187466646@qq.com'),(80,'2025-04-22 09:31:13',16,'54.254.214.83','3550642647@qq.com'),(81,'2025-04-22 09:33:34',15,'64.235.61.100','1187466646@qq.com'),(82,'2025-04-22 09:33:34',15,'64.235.61.100','1187466646@qq.com'),(83,'2025-04-22 09:37:35',16,'54.254.214.83','3550642647@qq.com'),(84,'2025-04-22 12:37:31',17,'103.43.162.155','472504519@qq.com'),(85,'2025-04-22 12:39:42',17,'160.30.128.168','472504519@qq.com'),(86,'2025-04-22 15:01:43',17,'43.230.11.153','472504519@qq.com'),(87,'2025-04-22 15:01:49',17,'43.230.11.153','472504519@qq.com'),(88,'2025-04-22 15:02:31',17,'43.230.11.153','472504519@qq.com'),(89,'2025-04-22 15:03:48',17,'43.230.11.153','472504519@qq.com'),(90,'2025-04-22 15:04:17',17,'43.230.11.153','472504519@qq.com'),(91,'2025-04-22 15:07:50',18,'43.252.208.78','baiyiguoxue@qq.com'),(92,'2025-04-23 01:06:35',14,'156.146.53.78','wang17794307850@163.com'),(93,'2025-04-23 01:12:25',18,'156.146.53.78','baiyiguoxue@qq.com'),(94,'2025-04-23 01:13:55',14,'156.146.53.78','wang17794307850@163.com'),(95,'2025-04-23 01:14:57',18,'156.146.53.78','baiyiguoxue@qq.com'),(96,'2025-04-23 02:15:44',14,'156.146.53.78','wang17794307850@163.com'),(97,'2025-04-23 02:28:17',16,'160.30.121.19','3550642647@qq.com'),(98,'2025-04-23 02:58:03',18,'156.146.53.85','baiyiguoxue@qq.com'),(99,'2025-04-23 03:01:13',19,'156.146.53.85','707794473@qq.com'),(100,'2025-04-23 03:37:44',17,'103.97.2.41','472504519@qq.com'),(101,'2025-04-23 06:50:14',17,'34.173.122.149','472504519@qq.com'),(102,'2025-04-23 07:18:49',17,'103.231.84.152','472504519@qq.com'),(103,'2025-04-23 07:18:50',17,'103.231.84.152','472504519@qq.com'),(104,'2025-04-23 10:33:18',20,'103.231.84.69','290350201@qq.com'),(105,'2025-04-23 10:44:05',21,'153.122.172.144','yingeng16@126.com'),(106,'2025-04-23 15:23:45',16,'43.252.208.78','3550642647@qq.com'),(107,'2025-04-23 15:23:46',16,'43.252.208.78','3550642647@qq.com'),(108,'2025-04-23 15:23:59',15,'64.235.61.100','1187466646@qq.com'),(109,'2025-04-23 15:26:23',16,'160.30.128.203','3550642647@qq.com'),(110,'2025-04-23 15:27:49',16,'160.30.128.203','3550642647@qq.com'),(111,'2025-04-24 05:29:51',16,'103.97.2.76','3550642647@qq.com'),(112,'2025-04-24 06:58:52',15,'64.235.61.100','1187466646@qq.com'),(113,'2025-04-24 07:13:48',22,'178.236.37.216','1074567525@qq.com'),(114,'2025-04-24 09:17:26',17,'103.147.45.101','472504519@qq.com'),(115,'2025-04-24 09:41:18',17,'154.84.135.4','472504519@qq.com'),(116,'2025-04-25 07:59:46',16,'43.230.11.198','3550642647@qq.com'),(117,'2025-04-25 07:59:48',16,'43.230.11.195','3550642647@qq.com'),(118,'2025-04-25 08:01:12',16,'101.44.80.213','3550642647@qq.com'),(119,'2025-04-25 15:18:05',19,'156.146.53.78','707794473@qq.com'),(120,'2025-04-25 15:24:49',19,'84.17.34.104','707794473@qq.com'),(121,'2025-04-25 15:28:27',19,'84.17.34.104','707794473@qq.com'),(122,'2025-04-25 15:28:30',19,'84.17.34.104','707794473@qq.com'),(123,'2025-04-25 15:28:31',19,'84.17.34.104','707794473@qq.com'),(124,'2025-04-27 13:28:00',16,'103.231.84.99','3550642647@qq.com'),(125,'2025-04-28 06:05:59',16,'18.140.146.42','3550642647@qq.com'),(126,'2025-04-28 06:06:00',16,'18.140.146.42','3550642647@qq.com'),(127,'2025-04-28 08:27:45',20,'101.44.82.162','290350201@qq.com'),(128,'2025-04-28 08:28:26',19,'84.17.34.104','707794473@qq.com'),(129,'2025-04-28 08:30:32',19,'84.17.34.104','707794473@qq.com'),(130,'2025-04-28 08:30:34',19,'84.17.34.104','707794473@qq.com'),(131,'2025-04-28 08:57:57',17,'126.1.166.8','472504519@qq.com'),(132,'2025-04-28 09:57:51',17,'103.97.2.173','472504519@qq.com'),(133,'2025-04-28 09:57:52',17,'103.97.2.173','472504519@qq.com'),(134,'2025-04-28 10:01:39',17,'101.44.80.213','472504519@qq.com'),(135,'2025-04-28 10:01:42',17,'101.44.80.213','472504519@qq.com'),(136,'2025-04-29 04:01:03',23,'192.124.176.83','19323993683@163.com'),(137,'2025-04-29 12:29:19',17,'101.44.80.11','472504519@qq.com'),(138,'2025-04-29 13:14:59',17,'114.230.5.178','472504519@qq.com'),(139,'2025-04-29 14:49:12',24,'223.104.71.6','assos@126.com'),(140,'2025-04-29 14:50:27',24,'223.104.71.6','assos@126.com'),(141,'2025-04-30 02:58:17',16,'223.104.85.239','3550642647@qq.com'),(142,'2025-04-30 04:54:05',17,'123.58.209.243','472504519@qq.com'),(143,'2025-04-30 04:54:08',17,'123.58.209.243','472504519@qq.com'),(144,'2025-04-30 04:54:12',17,'123.58.209.243','472504519@qq.com'),(145,'2025-04-30 08:57:06',17,'103.167.134.118','472504519@qq.com'),(146,'2025-04-30 16:30:19',17,'180.119.190.72','472504519@qq.com'),(147,'2025-04-30 16:30:21',17,'180.119.190.72','472504519@qq.com'),(148,'2025-04-30 16:30:22',17,'180.119.190.72','472504519@qq.com'),(149,'2025-04-30 16:30:36',17,'43.230.11.134','472504519@qq.com'),(150,'2025-04-30 16:30:36',17,'43.230.11.133','472504519@qq.com'),(151,'2025-05-01 12:18:54',17,'103.223.122.215','472504519@qq.com'),(152,'2025-05-02 23:35:50',17,'103.43.162.159','472504519@qq.com'),(153,'2025-05-02 23:35:52',17,'103.43.162.159','472504519@qq.com'),(154,'2025-05-04 08:09:51',17,'101.44.80.11','472504519@qq.com'),(155,'2025-05-04 08:09:51',17,'101.44.80.11','472504519@qq.com'),(156,'2025-05-04 08:28:17',17,'101.44.80.11','472504519@qq.com'),(157,'2025-05-04 10:52:07',17,'103.147.45.102','472504519@qq.com'),(158,'2025-05-04 11:52:07',17,'103.167.134.115','472504519@qq.com'),(159,'2025-05-04 12:17:09',20,'101.44.81.255','290350201@qq.com'),(160,'2025-05-04 14:23:59',17,'160.30.128.213','472504519@qq.com'),(161,'2025-05-04 19:04:47',17,'185.36.195.84','472504519@qq.com'),(162,'2025-05-04 19:17:00',17,'43.228.226.5','472504519@qq.com'),(163,'2025-05-05 03:43:59',20,'185.36.195.175','290350201@qq.com'),(164,'2025-05-06 12:30:05',17,'154.84.135.4','472504519@qq.com'),(165,'2025-05-06 12:36:09',17,'154.84.135.6','472504519@qq.com'),(166,'2025-05-06 12:45:54',17,'89.185.27.18','472504519@qq.com'),(167,'2025-05-06 18:52:11',17,'129.224.203.177','472504519@qq.com'),(168,'2025-05-06 18:53:32',17,'129.224.203.177','472504519@qq.com'),(169,'2025-05-06 18:57:32',17,'129.224.203.177','472504519@qq.com'),(170,'2025-05-07 12:16:49',17,'156.59.175.11','472504519@qq.com'),(171,'2025-05-07 12:16:53',17,'156.59.175.11','472504519@qq.com'),(172,'2025-05-07 12:16:54',17,'156.59.175.11','472504519@qq.com'),(173,'2025-05-07 12:16:55',17,'156.59.175.11','472504519@qq.com'),(174,'2025-05-07 12:16:59',17,'156.59.175.11','472504519@qq.com'),(175,'2025-05-07 12:17:35',17,'36.44.223.178','472504519@qq.com'),(176,'2025-05-08 08:57:30',20,'220.197.226.38','290350201@qq.com'),(177,'2025-05-08 16:05:32',17,'202.43.234.114','472504519@qq.com'),(178,'2025-05-08 16:40:27',17,'202.43.234.115','472504519@qq.com'),(179,'2025-05-08 16:45:15',25,'38.123.137.203','570511887@qq.com'),(180,'2025-05-10 10:43:25',24,'120.239.20.228','assos@126.com'),(181,'2025-05-10 10:54:37',20,'101.44.82.95','290350201@qq.com'),(182,'2025-05-10 11:00:21',26,'160.22.143.5','abcd3@tecnnolu.com'),(183,'2025-05-10 11:00:21',26,'160.22.143.5','abcd3@tecnnolu.com'),(184,'2025-05-10 11:00:22',26,'160.22.143.5','abcd3@tecnnolu.com'),(185,'2025-05-10 14:04:55',27,'98.96.211.124','ceshi202411@gmail.com'),(186,'2025-05-10 14:07:37',27,'98.96.211.124','ceshi202411@gmail.com'),(187,'2025-05-11 08:44:24',17,'47.242.42.70','472504519@qq.com'),(188,'2025-05-11 09:59:13',17,'103.40.79.10','472504519@qq.com'),(189,'2025-05-12 00:36:09',20,'43.228.226.5','290350201@qq.com'),(190,'2025-05-12 00:38:16',20,'43.228.226.5','290350201@qq.com'),(191,'2025-05-12 02:23:21',17,'101.44.80.11','472504519@qq.com'),(192,'2025-05-13 18:09:29',17,'188.253.120.198','472504519@qq.com'),(193,'2025-05-13 18:16:23',17,'103.129.54.26','472504519@qq.com'),(194,'2025-05-13 20:25:20',17,'160.30.128.162','472504519@qq.com'),(195,'2025-05-13 20:33:22',17,'103.147.45.174','472504519@qq.com'),(196,'2025-05-14 06:20:12',20,'101.44.81.202','290350201@qq.com'),(197,'2025-05-14 07:52:16',24,'183.241.164.164','assos@126.com'),(198,'2025-05-14 08:00:11',24,'183.241.164.164','assos@126.com'),(199,'2025-05-14 19:00:22',17,'36.37.194.188','472504519@qq.com'),(200,'2025-05-14 19:07:10',17,'165.154.21.191','472504519@qq.com'),(201,'2025-05-14 19:19:55',17,'45.201.141.193','472504519@qq.com'),(202,'2025-05-14 23:05:29',17,'139.135.127.95','472504519@qq.com'),(203,'2025-05-15 06:48:38',17,'47.242.42.70','472504519@qq.com'),(204,'2025-05-15 06:58:34',17,'36.37.205.88','472504519@qq.com'),(205,'2025-05-15 18:27:26',26,'120.239.20.236','abcd3@tecnnolu.com'),(206,'2025-05-16 10:02:14',17,'124.120.193.235','472504519@qq.com'),(207,'2025-05-16 10:03:35',17,'103.40.79.39','472504519@qq.com'),(208,'2025-05-16 10:04:29',17,'103.40.79.36','472504519@qq.com'),(209,'2025-05-16 10:27:33',28,'61.242.135.147','15827462216@163.com'),(210,'2025-05-16 10:30:13',28,'38.54.106.62','15827462216@163.com'),(211,'2025-05-16 10:30:15',28,'38.54.106.62','15827462216@163.com'),(212,'2025-05-16 11:01:53',29,'103.232.212.91','xinxinx560@gmail.com'),(213,'2025-05-16 11:01:53',29,'103.232.212.91','xinxinx560@gmail.com'),(214,'2025-05-16 11:18:17',29,'103.232.212.91','xinxinx560@gmail.com'),(215,'2025-05-17 10:11:09',24,'183.241.164.164','assos@126.com'),(216,'2025-05-17 10:12:55',24,'183.241.164.164','assos@126.com'),(217,'2025-05-17 10:26:13',24,'183.241.164.164','assos@126.com'),(218,'2025-05-17 14:51:36',20,'91.103.122.114','290350201@qq.com'),(219,'2025-05-17 16:06:08',20,'154.84.135.34','290350201@qq.com'),(220,'2025-05-18 09:42:10',17,'205.198.121.154','472504519@qq.com'),(221,'2025-05-19 04:51:28',29,'113.143.208.48','xinxinx560@gmail.com'),(222,'2025-05-22 06:41:41',30,'114.246.238.15','cristy@csgroupltd.com'),(223,'2025-05-22 06:51:20',30,'114.246.238.15','cristy@csgroupltd.com'),(224,'2025-05-22 06:51:21',30,'114.246.238.15','cristy@csgroupltd.com'),(225,'2025-05-22 07:06:07',31,'36.112.207.155','48046993@qq.com'),(226,'2025-05-22 10:45:48',32,'94.130.27.233','k7sbc@dcpa.net'),(227,'2025-05-22 11:06:15',17,'157.254.20.103','472504519@qq.com'),(228,'2025-05-22 12:37:20',17,'39.109.104.164','472504519@qq.com'),(229,'2025-05-23 03:45:27',29,'104.251.123.179','xinxinx560@gmail.com'),(230,'2025-05-23 03:47:28',29,'112.123.19.109','xinxinx560@gmail.com'),(231,'2025-05-24 08:25:17',33,'103.129.54.69','abc202201tatq@gmail.com'),(232,'2025-05-24 08:43:01',33,'103.129.54.67','abc202201tatq@gmail.com'),(233,'2025-05-24 08:43:03',33,'120.89.46.57','abc202201tatq@gmail.com'),(234,'2025-05-24 08:44:13',33,'154.84.135.197','abc202201tatq@gmail.com'),(235,'2025-05-24 09:13:53',33,'39.144.143.197','abc202201tatq@gmail.com'),(236,'2025-05-25 09:30:56',17,'89.213.179.139','472504519@qq.com'),(237,'2025-05-26 07:47:47',29,'120.220.4.71','xinxinx560@gmail.com'),(238,'2025-05-27 08:14:07',29,'104.251.123.179','xinxinx560@gmail.com'),(239,'2025-05-27 09:47:43',29,'104.251.123.179','xinxinx560@gmail.com'),(240,'2025-05-27 17:57:16',33,'101.36.109.199','abc202201tatq@gmail.com'),(241,'2025-05-27 17:58:53',33,'129.224.202.139','abc202201tatq@gmail.com'),(242,'2025-05-27 18:14:24',33,'129.224.202.139','abc202201tatq@gmail.com'),(243,'2025-05-28 00:45:12',29,'103.232.212.83','xinxinx560@gmail.com'),(244,'2025-05-29 06:47:01',26,'222.129.134.75','abcd3@tecnnolu.com'),(245,'2025-05-29 07:10:24',26,'27.40.76.44','abcd3@tecnnolu.com'),(246,'2025-05-29 15:49:08',29,'123.139.60.103','xinxinx560@gmail.com'),(247,'2025-05-31 09:08:18',29,'103.170.26.21','xinxinx560@gmail.com'),(248,'2025-05-31 09:08:20',29,'103.170.26.21','xinxinx560@gmail.com'),(249,'2025-06-02 14:38:36',34,'38.207.136.185','vobeji1807@eduhed.com'),(250,'2025-06-04 16:31:02',24,'223.104.40.1','assos@126.com'),(251,'2025-06-04 16:36:08',26,'221.216.117.13','abcd3@tecnnolu.com'),(252,'2025-06-04 16:48:19',26,'120.239.20.229','abcd3@tecnnolu.com'),(253,'2025-06-04 16:48:21',26,'120.239.20.229','abcd3@tecnnolu.com'),(254,'2025-06-04 16:48:25',26,'120.239.20.229','abcd3@tecnnolu.com'),(255,'2025-06-06 17:12:16',17,'103.129.76.12','472504519@qq.com'),(256,'2025-06-06 17:12:41',17,'129.224.203.222','472504519@qq.com'),(257,'2025-06-08 12:44:48',33,'52.78.3.167','abc202201tatq@gmail.com'),(258,'2025-06-09 01:23:27',20,'106.61.66.118','290350201@qq.com'),(259,'2025-06-09 11:15:44',33,'154.84.135.198','abc202201tatq@gmail.com'),(260,'2025-06-09 13:31:18',35,'114.246.34.198','liyou0218@126.com'),(261,'2025-06-11 16:44:26',17,'154.222.6.177','472504519@qq.com'),(262,'2025-06-14 15:40:43',24,'223.104.43.0','assos@126.com'),(263,'2025-06-14 15:48:08',24,'223.104.43.0','assos@126.com'),(264,'2025-06-14 16:14:25',26,'14.116.141.140','abcd3@tecnnolu.com'),(265,'2025-06-15 01:16:29',33,'45.149.92.65','abc202201tatq@gmail.com'),(266,'2025-06-17 09:56:26',33,'103.97.2.81','abc202201tatq@gmail.com'),(267,'2025-06-17 12:04:39',33,'102.212.4.25','abc202201tatq@gmail.com'),(268,'2025-06-18 12:37:25',33,'154.193.35.34','abc202201tatq@gmail.com'),(269,'2025-06-18 12:39:37',33,'103.129.54.186','abc202201tatq@gmail.com'),(270,'2025-06-18 13:43:22',33,'112.45.75.20','abc202201tatq@gmail.com'),(271,'2025-06-19 03:34:54',33,'43.230.11.116','abc202201tatq@gmail.com'),(272,'2025-06-23 20:35:31',36,'38.150.67.234','15777907757@163.com'),(273,'2025-06-25 08:32:41',37,'222.67.40.223','havenredcross@gmail.com'),(274,'2025-06-25 13:47:48',38,'221.215.196.255','87041999@qq.com'),(275,'2025-06-25 15:20:57',37,'212.50.251.201','havenredcross@gmail.com'),(276,'2025-06-25 17:04:30',37,'202.43.234.74','havenredcross@gmail.com'),(277,'2025-06-28 19:13:45',33,'35.185.189.85','abc202201tatq@gmail.com'),(278,'2026-09-14 00:04:58',14,'127.0.0.1','user@ymkuzhan.com');
/*!40000 ALTER TABLE `t_member_login_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_order`
--

DROP TABLE IF EXISTS `t_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `close_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `symbol_id` bigint(20) DEFAULT NULL,
  `create_time` bigint(20) DEFAULT NULL,
  `current_price` decimal(18,6) DEFAULT NULL COMMENT '当前价',
  `direction` int(11) DEFAULT '1' COMMENT '方向',
  `entrust_price` decimal(19,2) DEFAULT NULL,
  `entrust_type` int(11) DEFAULT '0' COMMENT '委托订单类型',
  `is_blast` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `is_from_spot` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `member_id` bigint(20) DEFAULT NULL,
  `open_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `patterns` int(11) DEFAULT '1' COMMENT '仓位模式',
  `principal_amount` decimal(18,8) DEFAULT NULL COMMENT '本金数量',
  `principal_unit` varchar(255) DEFAULT NULL,
  `profit_and_loss` decimal(18,2) DEFAULT NULL COMMENT '盈亏',
  `share_number` decimal(18,8) DEFAULT NULL COMMENT '合约面值',
  `status` int(11) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `traded_price` decimal(19,2) DEFAULT NULL,
  `traded_volume` decimal(18,6) DEFAULT NULL COMMENT '委托数量',
  `trigger_price` decimal(19,2) DEFAULT NULL,
  `triggering_time` bigint(20) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  `volume` decimal(18,8) DEFAULT NULL COMMENT '委托数量',
  `is_agree` int(11) DEFAULT '0' COMMENT '是否同意协议',
  `is_reward` int(11) DEFAULT '0' COMMENT '是否已返佣',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `leverage` int(5) DEFAULT '1' COMMENT '杠杆倍数  ',
  `category` int(5) DEFAULT '0' COMMENT '0:虚拟币 1：股票 2：外汇 3：其他待定',
  `target_profit_price` decimal(10,2) DEFAULT NULL COMMENT '止盈价',
  `stop_loss_price` decimal(10,2) DEFAULT NULL COMMENT '止损价',
  `open_price` decimal(10,2) DEFAULT NULL COMMENT '开仓价',
  `close_price` decimal(10,2) DEFAULT NULL COMMENT '平仓价',
  `overnight_money` decimal(10,2) DEFAULT NULL COMMENT '过夜费',
  `close_status` int(1) DEFAULT '0' COMMENT '1：已经平仓   0：没有平仓',
  `orignal_symbol` varchar(20) DEFAULT NULL COMMENT '原始平台币',
  `login` varchar(100) DEFAULT NULL COMMENT '账户',
  `comment` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_order`
--

LOCK TABLES `t_order` WRITE;
/*!40000 ALTER TABLE `t_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `t_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_position`
--

DROP TABLE IF EXISTS `t_position`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `t_position` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `close_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `symbol_id` bigint(20) DEFAULT NULL,
  `create_time` bigint(20) DEFAULT NULL,
  `current_price` decimal(18,6) DEFAULT NULL COMMENT '当前价',
  `direction` int(11) DEFAULT '1' COMMENT '方向',
  `entrust_price` decimal(19,2) DEFAULT NULL,
  `entrust_type` int(11) DEFAULT '0' COMMENT '委托订单类型',
  `is_blast` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `is_from_spot` int(11) DEFAULT '0' COMMENT '是否是计划委托的委托单',
  `member_id` bigint(20) DEFAULT NULL,
  `open_fee` decimal(18,2) DEFAULT NULL COMMENT '开仓手续费',
  `patterns` int(11) DEFAULT '1' COMMENT '仓位模式',
  `principal_amount` decimal(18,8) DEFAULT NULL COMMENT '本金数量',
  `principal_unit` varchar(255) DEFAULT NULL,
  `profit_and_loss` decimal(18,2) DEFAULT NULL COMMENT '盈亏',
  `share_number` decimal(18,8) DEFAULT NULL COMMENT '合约面值',
  `status` int(11) DEFAULT NULL,
  `symbol` varchar(255) DEFAULT NULL,
  `traded_price` decimal(19,2) DEFAULT NULL,
  `traded_volume` decimal(18,6) DEFAULT NULL COMMENT '委托数量',
  `trigger_price` decimal(19,2) DEFAULT NULL,
  `triggering_time` bigint(20) DEFAULT NULL,
  `type` int(11) DEFAULT NULL,
  `volume` decimal(18,8) DEFAULT NULL COMMENT '委托数量',
  `is_agree` int(11) DEFAULT '0' COMMENT '是否同意协议',
  `is_reward` int(11) DEFAULT '0' COMMENT '是否已返佣',
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `leverage` int(5) DEFAULT '1' COMMENT '杠杆倍数  ',
  `category` int(5) DEFAULT '0' COMMENT '0:虚拟币 1：股票 2：外汇 3：其他待定',
  `target_profit_price` decimal(10,2) DEFAULT NULL COMMENT '止盈价',
  `stop_loss_price` decimal(10,2) DEFAULT NULL COMMENT '止损价',
  `open_price` decimal(10,5) DEFAULT NULL COMMENT '开仓价',
  `close_price` decimal(10,2) DEFAULT NULL COMMENT '平仓价',
  `overnight_money` decimal(10,2) DEFAULT NULL COMMENT '过夜费',
  `close_status` int(1) DEFAULT '0' COMMENT '1：已经平仓   0：没有平仓',
  `orignal_symbol` varchar(20) DEFAULT NULL COMMENT '原始平台币',
  `login` varchar(100) DEFAULT NULL COMMENT '账户',
  `comment` varchar(255) DEFAULT NULL,
  `update_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `digits` int(4) DEFAULT '5',
  `trader_order_type` int(255) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_position`
--

LOCK TABLES `t_position` WRITE;
/*!40000 ALTER TABLE `t_position` DISABLE KEYS */;
INSERT INTO `t_position` VALUES (1,NULL,NULL,NULL,3415.480000,1,NULL,0,0,0,17,68.31,1,3415.48000000,NULL,NULL,NULL,1,'GOLD',NULL,NULL,NULL,NULL,NULL,1.00000000,0,0,'2025-05-14 19:24:00',100,0,0.00,0.00,3415.48000,3415.48,NULL,0,NULL,'472504519@qq.com','Open New Trade','2025-05-14 19:24:00',5,0);
/*!40000 ALTER TABLE `t_position` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_log`
--

DROP TABLE IF EXISTS `user_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user_log` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `u` varchar(255) DEFAULT NULL,
  `ip` varchar(255) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `uid` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_log`
--

LOCK TABLES `user_log` WRITE;
/*!40000 ALTER TABLE `user_log` DISABLE KEYS */;
/*!40000 ALTER TABLE `user_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wallet_address`
--

DROP TABLE IF EXISTS `wallet_address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wallet_address` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `coin` varchar(255) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `uid` int(11) DEFAULT NULL,
  `upload_pic` varchar(255) DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `lianType` varchar(20) DEFAULT NULL,
  `notes` varchar(255) DEFAULT NULL,
  `lian_type` varchar(25) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wallet_address`
--

LOCK TABLES `wallet_address` WRITE;
/*!40000 ALTER TABLE `wallet_address` DISABLE KEYS */;
INSERT INTO `wallet_address` VALUES (1,'USDT(TRC20)','0x111111','2025-04-23 22:49:22',17,'https://ucoin.pro//upload/2025-04-23/1745419756921.png',NULL,'2025-04-23 22:49:22',NULL,NULL,NULL);
/*!40000 ALTER TABLE `wallet_address` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wallet_log`
--

DROP TABLE IF EXISTS `wallet_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wallet_log` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `user_id` int(10) unsigned DEFAULT '0',
  `order_id` int(11) DEFAULT '0',
  `before_balance` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `change_val` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `after_balance` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `memo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `create_time` datetime DEFAULT '0000-00-00 00:00:00',
  `en_memo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT '',
  `order_no` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `account` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号  可能是email  登录钱包地址',
  `business_type` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务类型',
  `coin` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT 'USD',
  `catid` int(11) DEFAULT NULL COMMENT '1:资金  2：现货  3：合约  4：秒合约 5：理财',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  KEY `account_log_id` (`order_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=57 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wallet_log`
--

LOCK TABLES `wallet_log` WRITE;
/*!40000 ALTER TABLE `wallet_log` DISABLE KEYS */;
INSERT INTO `wallet_log` VALUES (1,7,0,'0E-16','100000.00000','100000.0000000000000000','充币','2025-04-20 09:26:13','Deposit coins','R174511237298923',NULL,'deposit','USDT',NULL),(2,19,0,'0E-16','1000.00000','1000.0000000000000000','充币','2025-04-25 23:59:29','Deposit coins','R174559676854135',NULL,'deposit','USDT',NULL),(3,19,0,'0E-16','200000.00000','200000.0000000000000000','充币','2025-04-26 00:00:04','Deposit coins','R174559680425559',NULL,'deposit','RUSK',NULL),(4,19,0,'1000.0000000000000000','-1000',NULL,'0E-16','2025-04-26 00:00:49','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',1),(5,19,0,'0.000000','1000','1000.000000','资金资产转现货资产','2025-04-26 00:00:49','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',2),(6,15,0,'0E-16','1000.00000','1000.0000000000000000','充币','2025-04-26 00:01:04','Deposit coins','R174559686398616',NULL,'deposit','USDT',NULL),(7,15,0,'1000.0000000000000000','-1000',NULL,'0E-16','2025-04-26 15:00:33','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',1),(8,15,0,'0.000000','1000','1000.000000','资金资产转现货资产','2025-04-26 15:00:34','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',2),(9,17,0,'0E-16','2.00000','2.0000000000000000','充币','2025-05-03 19:01:24','Deposit coins','R174627008398324',NULL,'deposit','USDT',NULL),(10,17,0,'2.0000000000000000','10000.00000','10002.0000000000000000','充币','2025-05-09 00:28:25','Deposit coins','R174672170503030',NULL,'deposit','USDT',NULL),(11,17,0,'10002.0000000000000000','-2000',NULL,'8002.0000000000000000','2025-05-09 00:28:54','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(12,17,0,'0E-8','2000','2000.00000000','资金资产转合约资产','2025-05-09 00:28:54','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',3),(13,17,0,'8002.0000000000000000','-1000',NULL,'7002.0000000000000000','2025-05-09 00:29:28','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',1),(14,17,0,'0.000000','1000','1000.000000','资金资产转现货资产','2025-05-09 00:29:28','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',2),(15,17,0,'7002.0000000000000000','-1000',NULL,'6002.0000000000000000','2025-05-09 00:30:01','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(16,17,0,'0.00','1000','1000.00','资金资产转秒合约资产','2025-05-09 00:30:01','Conversion of capital assets into option assets',NULL,NULL,NULL,'USD',4),(17,17,0,'6002.0000000000000000','-2000',NULL,'4002.0000000000000000','2025-05-09 00:30:27','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(18,17,0,'0.00','2000','2000.00','资金资产转秒合约资产','2025-05-09 00:30:27','Conversion of capital assets into option assets',NULL,NULL,NULL,'USD',5),(19,17,0,NULL,'0.4000',NULL,'','2025-05-15 03:22:35','',NULL,NULL,'SWAP_OPEN_FEE','USDT',NULL),(20,17,0,'4002.0000000000000000','-4000',NULL,'2.0000000000000000','2025-05-15 03:23:31','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(21,17,0,'1979.60000000','4000','5979.60000000','资金资产转合约资产','2025-05-15 03:23:31','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',3),(22,17,0,'2.0000000000000000','5000','5002.0000000000000000','后台充币','2025-05-15 05:06:02','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(23,17,0,'0','5000','5000','','2025-05-15 05:06:38','',NULL,'472504519@qq.com','admin deposit','USD',NULL),(24,17,0,'0','20000','20000','','2025-05-15 05:07:30','',NULL,'472504519@qq.com','admin deposit','USD',NULL),(25,17,0,'30002.0000000000000000','1','30003.0000000000000000','后台充币','2025-05-15 05:08:09','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(26,17,0,'30003.0000000000000000','3','30006.0000000000000000','后台充币','2025-05-15 05:12:46','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(27,17,0,'30006.0000000000000000','23','30029.0000000000000000','后台充币','2025-05-15 05:31:01','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(28,27,0,'0E-16','1','1.0000000000000000','后台充币','2025-05-15 05:31:31','Deposit coins',NULL,'ceshi202411@gmail.com','deposit','USDT',NULL),(29,17,0,'0','1','1','','2025-05-15 05:34:05','',NULL,'472504519@qq.com','admin deposit','USD',NULL),(30,17,0,'0','1','1','','2025-05-15 05:34:39','',NULL,'472504519@qq.com','admin deposit','USD',NULL),(31,17,0,'30031.0000000000000000','1','30032.0000000000000000','后台充币','2025-05-15 05:35:06','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(32,17,0,'30032.0000000000000000','4','30036.0000000000000000','后台充币','2025-05-15 05:46:40','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(33,17,0,'30036.0000000000000000','1','30037.0000000000000000','后台充币','2025-05-15 05:49:46','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(34,17,0,'30037.0000000000000000','1','30038.0000000000000000','后台充币','2025-05-15 05:49:56','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(35,17,0,'30038.0000000000000000','3','30041.0000000000000000','后台充币','2025-05-15 05:57:43','Deposit coins',NULL,'472504519@qq.com','deposit','USDT',NULL),(36,24,0,'0E-16','10000.00000','10000.0000000000000000','充币','2025-05-21 13:06:46','Deposit coins','R174780400592346',NULL,'deposit','USDT',NULL),(37,24,0,'10000.0000000000000000','5500000.00000','5510000.0000000000000000','充币','2025-05-21 13:10:16','Deposit coins','R174780421578775',NULL,'deposit','USDT',NULL),(38,24,0,'0E-16','1000000.00000','1000000.0000000000000000','充币','2025-05-21 13:13:05','Deposit coins','R174780438459827',NULL,'deposit','ETH',NULL),(39,33,0,'0E-16','2000.00000','2000.0000000000000000','充币','2025-05-24 16:27:05','Deposit coins','R174807522522972',NULL,'deposit','USDT',NULL),(40,33,0,'2000.0000000000000000','-500',NULL,'1500.0000000000000000','2025-05-24 16:27:38','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(41,33,0,'0E-8','500','500.00000000','资金资产转合约资产','2025-05-24 16:27:38','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',3),(42,33,0,'1500.0000000000000000','-600',NULL,'900.0000000000000000','2025-05-24 16:27:58','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(43,33,0,'0.00','600','600.00','资金资产转秒合约资产','2025-05-24 16:27:58','Conversion of capital assets into option assets',NULL,NULL,NULL,'USD',4),(44,24,0,'5510000.0000000000000000','-300000',NULL,'5210000.0000000000000000','2025-06-05 01:49:59','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',1),(45,24,0,'0.000000','300000','300000.000000','资金资产转现货资产','2025-06-05 01:49:59','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',2),(46,33,0,NULL,'0.0026',NULL,'','2025-06-18 20:42:44','',NULL,NULL,'SWAP_OPEN_FEE','USDT',NULL),(47,33,0,NULL,'0E-16',NULL,'','2025-06-18 20:43:00','',NULL,NULL,'CONTRACT_LOSS','USDT',NULL),(48,33,0,NULL,'-0.0033091539000000',NULL,'','2025-06-18 20:43:15','',NULL,NULL,'CONTRACT_LOSS','USDT',NULL),(49,14,0,'0','10000','10000','','2026-09-14 08:22:39','',NULL,'user@ymkuzhan.com','admin deposit','USD',NULL),(50,14,0,'0','10000','10000','','2026-09-14 08:22:47','',NULL,'user@ymkuzhan.com','admin deposit','USD',NULL),(51,14,0,'10000.0000000000000000','-1000',NULL,'9000.0000000000000000','2026-09-14 08:23:25','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(52,14,0,'0E-8','1000','1000.00000000','资金资产转合约资产','2026-09-14 08:23:25','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',3),(53,14,0,'9000.0000000000000000','-1000',NULL,'8000.0000000000000000','2026-09-14 08:23:58','Transfer of capital assets to contract assets',NULL,NULL,NULL,'USD',1),(54,14,0,'0.00','1000','1000.00','资金资产转秒合约资产','2026-09-14 08:23:58','Conversion of capital assets into option assets',NULL,NULL,NULL,'USD',4),(55,14,0,'8000.0000000000000000','-2000',NULL,'6000.0000000000000000','2026-09-14 08:26:50','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',1),(56,14,0,'0.000000','2000','2000.000000','资金资产转现货资产','2026-09-14 08:26:50','Conversion of capital assets to spot assets',NULL,NULL,NULL,'USD',2);
/*!40000 ALTER TABLE `wallet_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `withdraw_legal`
--

DROP TABLE IF EXISTS `withdraw_legal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `withdraw_legal` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `legal` varchar(50) DEFAULT NULL,
  `minamount` decimal(10,2) DEFAULT NULL,
  `maxamount` decimal(10,2) DEFAULT NULL,
  `ratio` decimal(10,4) DEFAULT NULL,
  `usdratio` decimal(14,6) DEFAULT NULL,
  `status` smallint(1) DEFAULT '1',
  `createdate` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updatedate` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `withdraw_legal`
--

LOCK TABLES `withdraw_legal` WRITE;
/*!40000 ALTER TABLE `withdraw_legal` DISABLE KEYS */;
/*!40000 ALTER TABLE `withdraw_legal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `withdraw_record`
--

DROP TABLE IF EXISTS `withdraw_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `withdraw_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `address` varchar(255) DEFAULT NULL,
  `arrived_amount` decimal(20,10) DEFAULT NULL COMMENT '预计到账数量',
  `can_auto_withdraw` int(11) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `deal_time` datetime DEFAULT NULL,
  `fee` decimal(18,10) DEFAULT NULL COMMENT '手续费',
  `is_auto` int(11) DEFAULT NULL,
  `member_id` bigint(50) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT '0',
  `total_amount` decimal(20,10) DEFAULT NULL COMMENT '申请总数量',
  `transaction_number` varchar(255) DEFAULT NULL,
  `admin_id` bigint(20) DEFAULT NULL,
  `coin_id` varchar(255) DEFAULT '0',
  `member_wallet` varchar(255) DEFAULT NULL,
  `chain_name` varchar(50) DEFAULT NULL,
  `coin_name` varchar(50) DEFAULT NULL,
  `agent_id` int(11) DEFAULT NULL,
  `order_no` varchar(100) DEFAULT NULL COMMENT '订单编号',
  `audit_username` varchar(100) DEFAULT NULL COMMENT '审核人',
  `audit_by` int(10) DEFAULT NULL,
  `before_balance` decimal(30,10) DEFAULT NULL,
  `after_balance` decimal(30,10) DEFAULT NULL,
  `currency` varchar(20) DEFAULT NULL,
  `account` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `FK2lmq6bcbk4nl3hmqcxbnx2kuc` (`admin_id`) USING BTREE,
  CONSTRAINT `withdraw_record_ibfk_1` FOREIGN KEY (`admin_id`) REFERENCES `admin` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `withdraw_record`
--

LOCK TABLES `withdraw_record` WRITE;
/*!40000 ALTER TABLE `withdraw_record` DISABLE KEYS */;
/*!40000 ALTER TABLE `withdraw_record` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-09-14  9:03:31
