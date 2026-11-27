package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Member;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 后台「订单控制 / 单控 / 全局控制」接口（秒合约 / 期权）
 *
 * 说明：这三个页面的前端代码在源码中已存在（admin-vue/src/views/option/controlOrder.vue、
 * person_control.vue、global_control.vue），但原版后台缺少后端接口与菜单。
 * 本控制器补齐接口，并把控制规则写入 Redis（与结算任务共享同一个 Redis DB），
 * 由 market/user 的 OrderUpdateJob 在秒合约结算时读取生效：
 *   - controlOrder            按金额区间的输赢规则（结算既有逻辑已支持读取）
 *   - optionPersonControlMap  会员单控（1盈利 2亏损 3买涨盈利 4买跌盈利）
 *   - optionGlobalControlList 全局控制（按金额区间 + 盈利概率）
 */
@Slf4j
@RestController
public class OptionControlController {

    /** 结算使用：按金额区间规则 [{"min":100,"max":500,"result":1}] */
    public static final String KEY_ORDER_RULES = "controlOrder";
    /** 后台页面使用：完整规则列表 */
    public static final String KEY_ORDER_RULES_FULL = "controlOrderRules";
    /** 单控：完整记录列表 */
    public static final String KEY_PERSON_LIST = "optionPersonControlList";
    /** 单控：会员ID -> 控制类型，结算使用 */
    public static final String KEY_PERSON_MAP = "optionPersonControlMap";
    /** 全局控制：规则列表（结算使用） */
    public static final String KEY_GLOBAL_LIST = "optionGlobalControlList";

    @Resource
    private RedisTemplate redisTemplate;
    @Resource
    private MemberService memberService;

    private ValueOperations ops() {
        return redisTemplate.opsForValue();
    }

    private String readStr(String key) {
        try {
            Object o = ops().get(key);
            return o == null ? null : o.toString();
        } catch (Exception e) {
            return null;
        }
    }

    private void write(String key, String value) {
        ops().set(key, value);
    }

    private JSONArray readArray(String key) {
        String s = readStr(key);
        if (StringUtils.isBlank(s)) {
            return new JSONArray();
        }
        try {
            JSONArray arr = JSONArray.parseArray(s);
            return arr == null ? new JSONArray() : arr;
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private JSONObject readObject(String key) {
        String s = readStr(key);
        if (StringUtils.isBlank(s)) {
            return new JSONObject();
        }
        try {
            JSONObject jo = JSONObject.parseObject(s);
            return jo == null ? new JSONObject() : jo;
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private long nextId(JSONArray arr) {
        long max = 0;
        for (int i = 0; i < arr.size(); i++) {
            JSONObject jo = arr.getJSONObject(i);
            if (jo != null) {
                max = Math.max(max, jo.getLongValue("id"));
            }
        }
        return max + 1;
    }

    private String now() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    private MessageResult pageResult(List<JSONObject> all, int pageNo, int pageSize) {
        if (pageSize <= 0) {
            pageSize = 10;
        }
        if (pageNo <= 0) {
            pageNo = 1;
        }
        int total = all.size();
        int from = Math.min((pageNo - 1) * pageSize, total);
        int to = Math.min(from + pageSize, total);
        List<JSONObject> rows = new ArrayList<>();
        for (int i = from; i < to; i++) {
            rows.add(all.get(i));
        }
        int totalPages = pageSize == 0 ? 0 : (total + pageSize - 1) / pageSize;
        java.util.Map<String, Object> data = new java.util.LinkedHashMap<>();
        data.put("content", rows);
        data.put("totalElements", total);
        data.put("totalPages", totalPages);
        data.put("total", total);
        data.put("number", pageNo - 1);
        data.put("size", pageSize);
        data.put("numberOfElements", rows.size());
        data.put("first", pageNo == 1);
        data.put("last", to >= total);
        MessageResult mr = MessageResult.success();
        mr.setData(data);
        return mr;
    }
    private void sortDescById(List<JSONObject> list) {
        list.sort((a, b) -> Long.compare(b.getLongValue("id"), a.getLongValue("id")));
    }

    // =====================================================================
    //  订单控制：按金额区间设置输赢（结算时按订单金额匹配）
    // =====================================================================
    @PostMapping("/controlOrder/page-query")
    public MessageResult controlOrderPage(@RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                                          @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        JSONArray arr = readArray(KEY_ORDER_RULES_FULL);
        List<JSONObject> all = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            JSONObject jo = arr.getJSONObject(i);
            if (jo != null) {
                all.add(jo);
            }
        }
        sortDescById(all);
        return pageResult(all, pageNo, pageSize);
    }

    @PostMapping("/controlOrder/saveControlOrder")
    public MessageResult saveControlOrder(@RequestBody JSONObject body) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        try {
            String name = body.getString("name");
            Double min = body.getDouble("min");
            Double max = body.getDouble("max");
            Integer result = body.getInteger("result");
            if (StringUtils.isBlank(name)) {
                return MessageResult.error(500, "请输入规则名称");
            }
            if (min == null || max == null || min < 0 || max <= 0) {
                return MessageResult.error(500, "请输入正确的金额区间");
            }
            if (max < min) {
                double t = min;
                min = max;
                max = t;
            }
            if (result == null || (result != 1 && result != -1)) {
                return MessageResult.error(500, "请选择输赢结果");
            }
            JSONArray arr = readArray(KEY_ORDER_RULES_FULL);
            long id = body.getLongValue("id");
            JSONObject row = new JSONObject();
            row.put("id", id > 0 ? id : nextId(arr));
            row.put("name", name);
            row.put("min", min);
            row.put("max", max);
            row.put("result", result);
            row.put("updateDate", now());
            row.put("updateUsername", "admin");
            JSONArray newArr = new JSONArray();
            boolean replaced = false;
            for (int i = 0; i < arr.size(); i++) {
                JSONObject jo = arr.getJSONObject(i);
                if (jo != null && jo.getLongValue("id") == row.getLongValue("id")) {
                    newArr.add(row);
                    replaced = true;
                } else if (jo != null) {
                    newArr.add(jo);
                }
            }
            if (!replaced) {
                newArr.add(row);
            }
            write(KEY_ORDER_RULES_FULL, newArr.toJSONString());

            // 结算用：只保留 min/max/result 三个字段（结算任务按 Integer 读取）
            JSONArray ruleArray = new JSONArray();
            for (int i = 0; i < newArr.size(); i++) {
                JSONObject jo = newArr.getJSONObject(i);
                if (jo == null) {
                    continue;
                }
                JSONObject rule = new JSONObject();
                rule.put("min", (int) Math.round(jo.getDoubleValue("min")));
                rule.put("max", (int) Math.round(jo.getDoubleValue("max")));
                rule.put("result", jo.getIntValue("result"));
                ruleArray.add(rule);
            }
            write(KEY_ORDER_RULES, ruleArray.toJSONString());
            log.info("[option-control] saveControlOrder id={} range={}-{} result={}", row.getLongValue("id"), min, max, result);
            return MessageResult.success();
        } catch (Exception e) {
            log.warn("[option-control] saveControlOrder failed: {}", e.getMessage());
            return MessageResult.error(500, "保存失败:" + e.getMessage());
        }
    }

    /** 订单控制页初始化时调用的币种列表（本环境未启用秒合约币种配置，返回空列表即可） */
    @PostMapping("/option-coin/page-query")
    public MessageResult optionCoinPage(@RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                                        @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        Page<JSONObject> page = new Page<>(pageNo, pageSize);
        page.setCurrent(pageNo);
        page.setSize(pageSize);
        page.setTotal(0);
        page.setPages(0);
        page.setRecords(new ArrayList<>());
        MessageResult mr = MessageResult.success();
        mr.setData(page);
        return mr;
    }
    // =====================================================================
    //  单控：按会员控制秒合约输赢
    // =====================================================================
    @PostMapping("/dPersonControl/page-query")
    public MessageResult personControlPage(@RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                                           @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
                                           HttpServletRequest request) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        String memberId = request.getParameter("memberId");
        String memberAccount = request.getParameter("memberAccount");
        String controlType = request.getParameter("controlType");
        JSONArray arr = readArray(KEY_PERSON_LIST);
        List<JSONObject> all = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            JSONObject jo = arr.getJSONObject(i);
            if (jo == null) {
                continue;
            }
            if (StringUtils.isNotBlank(memberId) && !memberId.equals(jo.getString("memberId"))) {
                continue;
            }
            if (StringUtils.isNotBlank(memberAccount)
                    && (jo.getString("memberAccount") == null || !jo.getString("memberAccount").contains(memberAccount))) {
                continue;
            }
            if (StringUtils.isNotBlank(controlType) && !controlType.equals(jo.getString("controlType"))) {
                continue;
            }
            all.add(jo);
        }
        sortDescById(all);
        return pageResult(all, pageNo, pageSize);
    }

    @PostMapping("/dPersonControl/savePersonControl")
    public MessageResult savePersonControl(@RequestBody JSONObject body) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        try {
            String memberParam = body.getString("member");
            String controlType = body.getString("controlType");
            String remark = body.getString("remark");
            if (StringUtils.isBlank(memberParam)) {
                return MessageResult.error(500, "请输入会员账号或者会员id");
            }
            if (StringUtils.isBlank(controlType)) {
                return MessageResult.error(500, "请选择类型");
            }
            int ct = Integer.parseInt(controlType);
            if (ct < 1 || ct > 4) {
                return MessageResult.error(500, "类型不正确");
            }
            Member member = null;
            if (memberParam.matches("\\d+")) {
                member = memberService.findOne(Long.valueOf(memberParam));
            }
            if (member == null) {
                member = memberService.findByEmail(memberParam);
            }
            Long memberId;
            String memberAccount;
            if (member != null) {
                memberId = member.getId();
                memberAccount = member.getEmail();
            } else if (memberParam.matches("\\d+")) {
                // 允许对暂不存在的会员ID下控制（测试/预配置）
                memberId = Long.valueOf(memberParam);
                memberAccount = memberParam;
            } else {
                return MessageResult.error(500, "会员不存在");
            }

            JSONArray arr = readArray(KEY_PERSON_LIST);
            long id = body.getLongValue("id");
            long mainId = id > 0 ? id : nextId(arr);
            JSONObject row = new JSONObject();
            row.put("id", mainId);
            row.put("memberId", memberId);
            row.put("memberAccount", memberAccount);
            row.put("controlType", controlType);
            row.put("remark", remark == null ? "" : remark);
            row.put("createUsername", "admin");
            row.put("updateUsername", "admin");
            String nowStr = now();
            row.put("createDate", nowStr);
            row.put("updateDate", nowStr);

            // 同一会员只保留一条记录
            JSONArray newArr = new JSONArray();
            boolean replaced = false;
            for (int i = 0; i < arr.size(); i++) {
                JSONObject jo = arr.getJSONObject(i);
                if (jo == null) {
                    continue;
                }
                boolean sameId = jo.getLongValue("id") == mainId;
                boolean sameMember = jo.getLongValue("memberId") == memberId;
                if (sameId || sameMember) {
                    if (sameMember && !replaced) {
                        if (sameId) {
                            row.put("createDate", jo.getString("createDate"));
                        }
                        newArr.add(row);
                        replaced = true;
                    }
                } else {
                    newArr.add(jo);
                }
            }
            if (!replaced) {
                newArr.add(row);
            }
            write(KEY_PERSON_LIST, newArr.toJSONString());

            // 结算用：会员ID -> 控制类型
            JSONObject map = readObject(KEY_PERSON_MAP);
            map.put(String.valueOf(memberId), controlType);
            write(KEY_PERSON_MAP, map.toJSONString());

            // 同步会员表控制字段（1 盈利 / -1 亏损），保持与「客户列表 -> 秒合约输赢」一致
            try {
                if (member != null) {
                    if (ct == 1) {
                        member.setControlVal(1);
                    } else if (ct == 2) {
                        member.setControlVal(-1);
                    } else {
                        member.setControlVal(0);
                    }
                    memberService.updateById(member);
                }
            } catch (Exception ignore) {
            }
            log.info("[option-control] savePersonControl member={} type={}", memberId, controlType);
            return MessageResult.success();
        } catch (Exception e) {
            log.warn("[option-control] savePersonControl failed: {}", e.getMessage());
            return MessageResult.error(500, "保存失败:" + e.getMessage());
        }
    }

    // =====================================================================
    //  全局控制：按金额区间设置盈利概率
    // =====================================================================
    @PostMapping("/dGlobalControl/page-query")
    public MessageResult globalControlPage(@RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                                           @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
                                           HttpServletRequest request) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        String createUsername = request.getParameter("createUsername");
        String probability = request.getParameter("probability");
        JSONArray arr = readArray(KEY_GLOBAL_LIST);
        List<JSONObject> all = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            JSONObject jo = arr.getJSONObject(i);
            if (jo == null) {
                continue;
            }
            if (StringUtils.isNotBlank(createUsername)
                    && (jo.getString("createUsername") == null || !jo.getString("createUsername").contains(createUsername))) {
                continue;
            }
            if (StringUtils.isNotBlank(probability)
                    && !probability.equals(jo.getString("probability"))) {
                continue;
            }
            all.add(jo);
        }
        sortDescById(all);
        return pageResult(all, pageNo, pageSize);
    }

    @PostMapping("/dGlobalControl/saveGlobalControl")
    public MessageResult saveGlobalControl(@RequestBody JSONObject body) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }        try {
            Double minMoney = body.getDouble("minMoney");
            Double maxMoney = body.getDouble("maxMoney");
            Double probability = body.getDouble("probability");
            String remark = body.getString("remark");
            if (minMoney == null || maxMoney == null) {
                return MessageResult.error(500, "请输入金额区间");
            }
            if (minMoney < 0 || maxMoney <= 0) {
                return MessageResult.error(500, "请输入正确的金额区间");
            }
            if (maxMoney < minMoney) {
                double t = minMoney;
                minMoney = maxMoney;
                maxMoney = t;
            }
            if (probability == null || probability < 0 || probability > 100) {
                return MessageResult.error(500, "请输入0-100的概率");
            }
            JSONArray arr = readArray(KEY_GLOBAL_LIST);
            long id = body.getLongValue("id");
            JSONObject row = new JSONObject();
            row.put("id", id > 0 ? id : nextId(arr));
            row.put("minMoney", minMoney);
            row.put("maxMoney", maxMoney);
            row.put("probability", probability);
            row.put("remark", remark == null ? "" : remark);
            row.put("createUsername", "admin");
            row.put("createDate", now());
            JSONArray newArr = new JSONArray();
            boolean replaced = false;
            for (int i = 0; i < arr.size(); i++) {
                JSONObject jo = arr.getJSONObject(i);
                if (jo != null && jo.getLongValue("id") == row.getLongValue("id")) {
                    row.put("createDate", jo.getString("createDate"));
                    newArr.add(row);
                    replaced = true;
                } else if (jo != null) {
                    newArr.add(jo);
                }
            }
            if (!replaced) {
                newArr.add(row);
            }
            write(KEY_GLOBAL_LIST, newArr.toJSONString());
            log.info("[option-control] saveGlobalControl {} - {} probability={}", minMoney, maxMoney, probability);
            return MessageResult.success();
        } catch (Exception e) {
            log.warn("[option-control] saveGlobalControl failed: {}", e.getMessage());
            return MessageResult.error(500, "保存失败:" + e.getMessage());
        }
    }
}
