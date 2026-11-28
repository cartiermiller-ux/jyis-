# 76483 全开源 Java 多语言综合交易所（含教学控盘扩展）

一套 Java 多语言综合交易所项目，包含后端（Spring Boot 3.3.5 / Java 17）、H5 端（uni-app）、后台管理端（Vue3 + Vite）以及教学演示用的行情/订单单控扩展。

## 目录结构

```
backend/          Java 后端多模块 Maven 工程
  admin/ user/ market/ tx/ cloud/ ...   后台、用户、行情、合约/秒合约、公共模块
h5-app/           原始 H5 客户端源码（uni-app）
admin/            原始后台管理端源码（Vue3 + Vite）
admin-custom/     已二次开发的后台源码 + 构建产物 dist/（含教学单控等页面）
h5-custom/        已二次开发的 H5 源码 + 构建产物 dist/
sql/              数据库初始化 SQL
assets/           币种图标、首页图片等素材
customizations/   二次开发补丁与脚本
  java-patches/         market/admin/user 教学控制、单控相关 Java 源码补丁
  deploy-scripts/       部署/构建/验收脚本
  e2e/                  端到端测试脚本
  banner-en/            首页轮播图英文版图片
docs/             交付报告、教学演示手册
```

## 技术栈

- 后端：Java 17、Spring Boot 3.3.5、Sa-Token、MyBatis-Plus、MySQL、Redis、MongoDB、Kafka、Maven
- H5：uni-app / Vue
- 后台：Vue3 + Vite + Element Plus

## 构建

后端（需 JDK 17、Maven）：

```bash
cd backend
mvn -pl admin,user,market,tx -am package -DskipTests
```

H5：

```bash
cd h5-custom
npm install
npm run build
```

后台：

```bash
cd admin-custom
npm install
npm run build
```

## 二次开发/教学扩展

- 教学行情模拟（K线/实时报价/WebSocket 推送联动）
- 期权/订单控制、会员级控制、全局控制
- 外汇订单单控（目标价、点位、收益率、时长、拉高/拉低）
- 永续合约订单单控（目标价、拉高/拉低点数、收益率、时长）
- 首页轮播图英文素材

> `backend/` 为最终部署版本源码，后期新增功能（教学行情、订单控制、外汇/合约单控、点数/pip、邮件注册修复等）均已合入，详见根目录 `CHANGELOG.md`。\n>\n> 安全说明：仓库内为项目源码/交付脚本；部署环境密码等敏感信息已用占位符替换。数据库大文件/备份未纳入 Git（GitHub 单文件 100MB 限制）。

## 部署说明

参考 `docs/` 下的交付报告与 `customizations/deploy-scripts/`。生产环境请自行替换数据库、Redis、邮件、对象存储等配置。
