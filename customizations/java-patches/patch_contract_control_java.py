# -*- coding: utf-8 -*-
"""生成永续合约单控 admin 后端补丁"""
import io, os, sys

SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java\admin\src\main\java\com\e4"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\contract-control"

def read(p): return io.open(p, encoding="utf-8").read()
def write(rel, t):
    p = os.path.join(OUT, rel); os.makedirs(os.path.dirname(p), exist_ok=True)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("written", rel, len(t))

# 1) entity transient fields
p = os.path.join(SRC, "entity/ContractOrderEntrust.java")
t = read(p)
if "controlTargetPrice" not in t:
    anchor = "    private String orignalSymbol;"
    last = t.rstrip()
    idx = last.rfind("}")
    if idx < 0: sys.exit("entity closing brace missing")
    add = """
    // ---------- 永续合约单控（非数据库字段） ----------
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal controlTargetPrice;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal controlTargetRate;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.Long controlEndMs;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlTrend;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlStatus;
"""
    t = last[:idx] + add + "}\n"
    write("entity/ContractOrderEntrust.java", t)

# 2) AdminSwapOrderController enrich
p = os.path.join(SRC, "controller/AdminSwapOrderController.java")
t = read(p)
if "contractOrderControl:" not in t:
    # add redis field if absent
    if "private RedisTemplate redisTemplate" not in t:
        anchor = "    private ContractOrderEntrustService contractOrderEntrustService;"
        t = t.replace(anchor, anchor + "\n\n    @Resource\n    private org.springframework.data.redis.core.RedisTemplate redisTemplate;", 1)
    old = """        IPage<ContractOrderEntrust> iPage = contractOrderEntrustService.selectOrderPageV2(memberId, contractCoinId, pageNo, pageSize,-1,status,direction,type,account);

        MessageResult messageResult = MessageResult.success();"""
    new = """        IPage<ContractOrderEntrust> iPage = contractOrderEntrustService.selectOrderPageV2(memberId, contractCoinId, pageNo, pageSize,-1,status,direction,type,account);

        // [永续合约单控] 附加单控信息，供后台列表显示
        try {
            org.springframework.data.redis.core.ValueOperations valueOperations = redisTemplate.opsForValue();
            long nowMs = System.currentTimeMillis();
            if (iPage != null && iPage.getRecords() != null) {
                for (ContractOrderEntrust order : iPage.getRecords()) {
                    Object obj = valueOperations.get("contractOrderControl:" + order.getId());
                    if (obj == null) {
                        continue;
                    }
                    JSONObject cfg = JSONObject.parseObject(obj.toString());
                    long endMs = cfg.getLongValue("endMs");
                    order.setControlEndMs(endMs);
                    order.setControlTargetPrice(BigDecimal.valueOf(cfg.getDoubleValue("targetPrice")).setScale(4, RoundingMode.HALF_UP));
                    order.setControlTargetRate(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")).setScale(2, RoundingMode.HALF_UP));
                    order.setControlTrend("up".equals(cfg.getString("trend")) ? "拉高" : "拉低");
                    order.setControlStatus(endMs > nowMs ? "控制中" : "已到期");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        MessageResult messageResult = MessageResult.success();"""
    if old not in t:
        sys.exit("AdminSwapOrderController anchor missing")
    t = t.replace(old, new, 1)
    write("controller/AdminSwapOrderController.java", t)
print("DONE")
