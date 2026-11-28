# 后期新增功能说明（已合入源码）

本仓库的 ackend/ 是**最终部署版本的后端源码**（非原始未修改版），以下功能均已合入源码并包含在仓库中：

| 功能 | 主要源码位置 |
|---|---|
| 注册邮件外置 SMTP（修复原写死 Gmail） | ackend/user/src/main/java/com/e4/controller/MemberController.java；配置 ackend/*/src/main/resources/application.yml 中 ex76483.mail.* |
| 教学行情模拟器（K线/实时报价/WebSocket 联动） | ackend/market/src/main/java/com/e4/teach/TeachingScenarioService.java；ackend/market/src/main/java/com/e4/controller/*（BIBKlineController、BIBKlineDownController、BIBInitCurrencyController、ForexController、MarketHomeController、BinanceController、BinanceV2024Controller） |
| 期权订单控制 / 会员控制 / 全局控制 | ackend/admin/src/main/java/com/e4/controller/OptionControlController.java；ackend/user/src/main/java/com/e4/job/OrderUpdateJob.java、ackend/market/src/main/java/com/e4/job/OrderUpdateJob.java |
| 外汇订单单控（目标价/点数/收益率/时长/拉高拉低） | ackend/admin/src/main/java/com/e4/controller/ForexOrderControlController.java；ackend/admin/.../AdminPositionController.java、entity/Position.java；ackend/user/.../PositionService.java、controller/OrderController.java |
| 永续合约订单单控（目标价/拉高拉低点数/收益率/时长） | ackend/admin/src/main/java/com/e4/controller/ContractOrderControlController.java；ackend/admin/.../AdminSwapOrderController.java、entity/ContractOrderEntrust.java |
| 标准点(pip)自动换算 | ForexOrderControlController / ContractOrderControlController 的 pipMode / points 参数 |
| 后台单控 UI | dmin-custom/src/views/forex/position_list.vue、dmin-custom/src/views/swap/orderEntrustPage.vue、dmin-custom/src/api/* |
| 首页轮播图英文版 | customizations/banner-en/1.jpg ~ 5.jpg（服务器实际文件 /4e/*.jpg） |
| H5 登录浮层/行情等修复 | h5-custom/src/（对应最终构建 h5-custom/dist/） |

> 历史补丁源码仍保留在 customizations/java-patches/，方便对照；实际可编译源码以 ackend/ 为准。