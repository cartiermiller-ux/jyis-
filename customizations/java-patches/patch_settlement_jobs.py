# -*- coding: utf-8 -*-
"""Patch market & user OrderUpdateJob to apply order/person/global option control at settlement."""
import io, os, sys

SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\option-control"

METHOD_TEMPLATE = '''    /** 订单控制 > 单控 > 会员控制 > 全局概率（教学/运营用，可在后台配置） */
    public Integer resolveControl(SecondOrderVO vo) {
        try {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            // 1) 订单控制：按订单金额区间匹配输赢
            Integer ruleResult = this.getControlResult(vo);
            if (ruleResult != null && (ruleResult == 1 || ruleResult == -1)) {
                log.info("[option-control] order-rule result={} amount={}", ruleResult, vo.getAmount());
                return ruleResult;
            }
            // 2) 单控：按会员控制类型（1盈利 2亏损 3买涨盈利 4买跌盈利）
            Object personObj = valueOperations.get("optionPersonControlMap");
            if (personObj != null) {
                JSONObject personMap = JSONObject.parseObject(personObj.toString());
                if (personMap != null) {
                    String ct = personMap.getString(String.valueOf(vo.getMemberId()));
                    if (ct != null && ct.length() > 0) {
                        int type = Integer.parseInt(ct);
                        Integer result = null;
                        if (type == 1) {
                            result = 1;
                        } else if (type == 2) {
                            result = -1;
                        } else if (type == 3) {
                            result = (vo.getType() != null && vo.getType() == 1) ? 1 : -1;
                        } else if (type == 4) {
                            result = (vo.getType() != null && vo.getType() == 2) ? 1 : -1;
                        }
                        if (result != null) {
                            log.info("[option-control] person-control member={} type={} result={}", vo.getMemberId(), ct, result);
                            return result;
                        }
                    }
                }
            }
            // 3) 会员控制（member.controlVal 订单快照）
            if (vo.getCONTROL_FIELD() != null && vo.getCONTROL_FIELD() != 0) {
                log.info("[option-control] member-control member={} result={}", vo.getMemberId(), vo.getCONTROL_FIELD());
                return vo.getCONTROL_FIELD();
            }
            // 4) 全局控制：按金额区间 + 盈利概率
            Object globalObj = valueOperations.get("optionGlobalControlList");
            if (globalObj != null) {
                JSONArray globalArr = JSONArray.parseArray(globalObj.toString());
                if (globalArr != null) {
                    for (int i = 0; i < globalArr.size(); i++) {
                        JSONObject jo = globalArr.getJSONObject(i);
                        if (jo == null) continue;
                        Double minMoney = jo.getDouble("minMoney");
                        Double maxMoney = jo.getDouble("maxMoney");
                        Double probability = jo.getDouble("probability");
                        Double amount = vo.getAmount();
                        if (minMoney == null || maxMoney == null || amount == null) continue;
                        if (amount >= minMoney && amount <= maxMoney) {
                            double p = probability == null ? 0 : probability;
                            int result = (Math.random() * 100 < p) ? 1 : -1;
                            log.info("[option-control] global-control range={}-{} probability={} result={}", minMoney, maxMoney, p, result);
                            return result;
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warn("[option-control] resolveControl failed: {}", e.getMessage());
        }
        return 0;
    }

'''

def patch(module, control_field):
    src = os.path.join(SRC, module, "src", "main", "java", "com", "e4", "job", "OrderUpdateJob.java")
    text = io.open(src, "r", encoding="utf-8").read()

    # 1) insert resolveControl before executeCoinOrder
    anchor = "    public void executeCoinOrder(SecondOrderVO vo,BigDecimal close){"
    if anchor not in text:
        sys.exit("ANCHOR executeCoinOrder not found in " + module)
    method = METHOD_TEMPLATE.replace("getCONTROL_FIELD()", "get" + control_field + "()").replace("getCONTROL_FIELD", "get" + control_field)
    text = text.replace(anchor, method + anchor, 1)

    # 2) replace control value acquisition
    old = "Integer controlVal = vo.get" + control_field + "();"
    if old not in text:
        sys.exit("control assignment not found in " + module)
    text = text.replace(old, "Integer controlVal = resolveControl(vo);", 1)

    outdir = os.path.join(OUT, module)
    os.makedirs(outdir, exist_ok=True)
    out = os.path.join(outdir, "OrderUpdateJob.java")
    io.open(out, "w", encoding="utf-8", newline="\n").write(text)
    print("patched", module, "->", out, "len", len(text))

patch("market", "ControlVal")
patch("user", "ControlVa")
print("DONE")
