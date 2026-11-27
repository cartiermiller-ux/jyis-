# -*- coding: utf-8 -*-
"""生成外汇订单单控的 admin/user 补丁文件"""
import io, os, sys

SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\forex-control"

def read(p):
    return io.open(p, encoding="utf-8").read()

def write(rel, text):
    p = os.path.join(OUT, rel)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    io.open(p, "w", encoding="utf-8", newline="\n").write(text)
    print("written", rel, len(text))

# ------------- 1) admin Position entity: transient control fields -------------
p = os.path.join(SRC, "admin/src/main/java/com/e4/entity/Position.java")
t = read(p)
if "controlTargetRate" not in t:
    anchor = "    private String orignalSymbol;\n}"
    repl = """    private String orignalSymbol;

    // ---------- 外汇单控（非数据库字段） ----------
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal controlTargetRate;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.Long controlEndMs;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlTrend;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlStatus;
}"""
    if anchor not in t:
        sys.exit("admin Position anchor missing")
    t = t.replace(anchor, repl, 1)
    write("admin/src/main/java/com/e4/entity/Position.java", t)

# ------------- 2) admin AdminPositionController: enrich control info -------------
p = os.path.join(SRC, "admin/src/main/java/com/e4/controller/AdminPositionController.java")
t = read(p)
if "forexOrderControl:" not in t:
    t = t.replace(
        "import com.baomidou.mybatisplus.extension.plugins.pagination.Page;",
        "import com.alibaba.fastjson.JSONObject;\nimport com.baomidou.mybatisplus.extension.plugins.pagination.Page;"
    )
    t = t.replace(
        "import org.springframework.web.bind.annotation.PostMapping;",
        "import org.springframework.data.redis.core.RedisTemplate;\nimport org.springframework.data.redis.core.ValueOperations;\nimport org.springframework.web.bind.annotation.PostMapping;"
    )
    t = t.replace(
        "import java.util.List;",
        "import java.math.BigDecimal;\nimport java.math.RoundingMode;\nimport java.util.List;"
    )
    t = t.replace(
        "    @Resource\n    private AdminPositionService adminPositionService;",
        "    @Resource\n    private AdminPositionService adminPositionService;\n\n    @Resource\n    private RedisTemplate redisTemplate;"
    )
    old = """        List<Position> list = adminPositionService.selectPage(pageNo,pageSize,  login,winLose);
        int count = this.adminPositionService.selectCount(login,winLose);"""
    new = """        List<Position> list = adminPositionService.selectPage(pageNo,pageSize,  login,winLose);
        // [外汇单控] 把 Redis 中的单控信息附加到订单上，便于后台显示
        try {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            long nowMs = System.currentTimeMillis();
            if (list != null) {
                for (Position position : list) {
                    Object obj = valueOperations.get("forexOrderControl:" + position.getId());
                    if (obj == null) {
                        continue;
                    }
                    JSONObject cfg = JSONObject.parseObject(obj.toString());
                    long endMs = cfg.getLongValue("endMs");
                    boolean active = endMs > nowMs;
                    position.setControlEndMs(endMs);
                    position.setControlTargetRate(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")).setScale(2, RoundingMode.HALF_UP));
                    position.setControlTrend("up".equals(cfg.getString("trend")) ? "拉高" : "拉低");
                    position.setControlStatus(active ? "控制中" : "已到期");
                    if (active && position.getPrincipalAmount() != null) {
                        BigDecimal pnl = position.getPrincipalAmount()
                                .multiply(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")))
                                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                        position.setProfitAndLoss(pnl);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int count = this.adminPositionService.selectCount(login,winLose);"""
    if old not in t:
        sys.exit("AdminPositionController anchor missing")
    t = t.replace(old, new, 1)
    write("admin/src/main/java/com/e4/controller/AdminPositionController.java", t)

# ------------- 3) user PositionService: add controlled close method -------------
p = os.path.join(SRC, "user/src/main/java/com/e4/service/PositionService.java")
t = read(p)
if "closePositionControlled" not in t:
    anchor = """    @Transactional
    public boolean savePosition(Position position, Member member, BigDecimal principalAmount) {"""
    method = """    /** 外汇单控：按指定盈亏平仓（收益率由后台单控决定） */
    @Transactional
    public boolean closePositionControlled(Long positionId, Long walletId, BigDecimal forcedProfitAndLoss, BigDecimal closePrice) {
        Position position = this.baseMapper.selectById(positionId);
        if (position == null) {
            return false;
        }
        UpdateWrapper<Position> updateWrapper = Wrappers.update();
        updateWrapper.set("status", OrderStatus.CLOSED);
        updateWrapper.eq("id", positionId);
        updateWrapper.set("update_date", new Date());
        updateWrapper.set("profit_and_loss", forcedProfitAndLoss);
        updateWrapper.set("close_price", closePrice);
        int result = this.baseMapper.update(updateWrapper);
        if (result > 0) {
            BigDecimal principalAmount = position.getPrincipalAmount().add(forcedProfitAndLoss);
            LambdaUpdateWrapper<MemberContractWallet> contractWalletLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
            contractWalletLambdaUpdateWrapper.eq(MemberContractWallet::getId, walletId)
                    .setSql("`coin_balance` = `coin_balance` + " + principalAmount);
            this.memberContractWalletMapper.update(contractWalletLambdaUpdateWrapper);
            return true;
        }
        return false;
    }

"""
    if anchor not in t:
        sys.exit("user PositionService anchor missing")
    t = t.replace(anchor, method + anchor, 1)
    write("user/src/main/java/com/e4/service/PositionService.java", t)

# ------------- 4) user OrderController: display + close control -------------
p = os.path.join(SRC, "user/src/main/java/com/e4/controller/OrderController.java")
t = read(p)
if "forexOrderControl:" not in t:
    t = t.replace("import com.alibaba.fastjson.JSON;", "import com.alibaba.fastjson.JSON;\nimport com.alibaba.fastjson.JSONObject;")
    t = t.replace("import java.math.BigDecimal;", "import java.math.BigDecimal;\nimport java.math.RoundingMode;")
    # closePosition controlled branch
    old_close = """            MemberContractWallet memberWallet = memberContractWalletService.findUSDTWalletByMemberId(memberId);

            boolean result = this.positionService.closePosition(positionId,memberWallet.getId(),currentPrice);"""
    new_close = """            MemberContractWallet memberWallet = memberContractWalletService.findUSDTWalletByMemberId(memberId);

            // [外汇单控] 若该订单设置了单控且控制未到期，则按单控收益率平仓
            try {
                Object controlObj = redisTemplate.opsForValue().get("forexOrderControl:" + positionId);
                if (controlObj != null) {
                    JSONObject cfg = JSONObject.parseObject(controlObj.toString());
                    if (cfg.getLongValue("endMs") > System.currentTimeMillis()) {
                        Position position = this.positionService.getById(positionId);
                        if (position != null && position.getMemberId() != null
                                && position.getMemberId().equals(memberId)
                                && position.getStatus() != null && position.getStatus() == 1) {
                            BigDecimal principal = position.getPrincipalAmount();
                            BigDecimal rate = BigDecimal.valueOf(cfg.getDoubleValue("targetRate"));
                            BigDecimal forced = principal.multiply(rate).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                            boolean ok = this.positionService.closePositionControlled(positionId, memberWallet.getId(), forced, currentPrice);
                            if (ok) {
                                redisTemplate.delete("forexOrderControl:" + positionId);
                                return MessageResult.success();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            boolean result = this.positionService.closePosition(positionId,memberWallet.getId(),currentPrice);"""
    if old_close not in t:
        sys.exit("user OrderController close anchor missing")
    t = t.replace(old_close, new_close, 1)
    # position list display override
    old_list = """            List<Position> list = this.positionService.getPositionList(status, memberId,symbol);

            MessageResult messageResult = MessageResult.success();
            messageResult.setData(list);
            return messageResult;"""
    new_list = """            List<Position> list = this.positionService.getPositionList(status, memberId,symbol);

            // [外汇单控] 控制窗口内，持仓列表返回按目标收益率计算的盈亏
            try {
                ValueOperations valueOperations = redisTemplate.opsForValue();
                long nowMs = System.currentTimeMillis();
                if (list != null && list.size() > 0) {
                    for (Position position : list) {
                        if (position.getStatus() == null || position.getStatus() != 1) {
                            continue;
                        }
                        Object obj = valueOperations.get("forexOrderControl:" + position.getId());
                        if (obj == null) {
                            continue;
                        }
                        JSONObject cfg = JSONObject.parseObject(obj.toString());
                        long endMs = cfg.getLongValue("endMs");
                        if (endMs > nowMs && position.getPrincipalAmount() != null) {
                            BigDecimal pnl = position.getPrincipalAmount()
                                    .multiply(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")))
                                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                            position.setProfitAndLoss(pnl);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            MessageResult messageResult = MessageResult.success();
            messageResult.setData(list);
            return messageResult;"""
    if old_list not in t:
        sys.exit("user OrderController list anchor missing")
    t = t.replace(old_list, new_list, 1)
    write("user/src/main/java/com/e4/controller/OrderController.java", t)

print("DONE")
