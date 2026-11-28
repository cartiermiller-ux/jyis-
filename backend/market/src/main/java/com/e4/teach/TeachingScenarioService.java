package com.e4.teach;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.Currencys;
import com.e4.entity.Forex;
import com.e4.service.CurrencyService;
import com.e4.service.ForexService;
import com.e4.vo.BIBCoin;
import com.e4.vo.ForexVO;
import com.e4.ws.WebSocket2;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 教学行情模拟服务（Trading Teaching Scenario Simulator）
 *
 * 只用于课堂演示：把「行情控制 → 插针设置」表单填写的价格区间/时间窗口，
 * 转换成对外汇（t_forex 币种）或加密币/永续合约标的（currency）的“实时报价覆盖”，
 * 使 H5/PC 的报价、合约价格、持仓盈亏、下单成交价在演示窗口内按设定的曲线变化，
 * 窗口结束后自动恢复真实行情。
 *
 * 设计要点：
 *  - 不修改任何前端 UI；由现有插针设置接口触发。
 *  - 不写数据库行情，只在读取接口处做内存覆盖，外部行情源继续正常写 Redis。
 *  - 进程重启即全部失效，避免误用。
 */
@Slf4j
@Service
public class TeachingScenarioService {

    /** 单个模拟场景 */
    public static class Scenario {
        public String kind;        // coin / forex
        public String symbol;      // coin: 小写币名；forex: 大写代码
        public long startMs;
        public long endMs;
        public double startPrice;
        public double endPrice;
        public long createMs = System.currentTimeMillis();

        public boolean active(long now) {
            return now >= startMs && now <= endMs;
        }

        public boolean expired(long now) {
            return now > endMs;
        }

        public double priceAt(long now) {
            if (now <= startMs) return startPrice;
            if (now >= endMs) return endPrice;
            double ratio = (double) (now - startMs) / (double) (endMs - startMs);
            return startPrice + (endPrice - startPrice) * ratio;
        }
    }

    private final Map<String, Scenario> scenarios = new ConcurrentHashMap<>();

    @Resource
    private ForexService forexService;
    @Resource
    private CurrencyService currencyService;

    @Resource
    private WebSocket2 webSocket;

    private String key(String kind, String symbol) {
        return kind + ":" + symbol;
    }

    /** 注册/覆盖一个场景；rising=true 表示从 min 涨到 max（拉盘），false 表示从 max 跌到 min（砸盘） */
    public Scenario register(String symbol, long startMs, long endMs, double minPrice, double maxPrice, boolean rising) {
        if (StringUtils.isBlank(symbol) || endMs <= startMs || minPrice <= 0 || maxPrice <= 0) {
            return null;
        }
        String sym = symbol.trim();
        long now = System.currentTimeMillis();
        if (endMs < now - 60000L) {
            return null; // 结束时间已过，直接忽略
        }
        if (startMs < now - 5 * 60000L) {
            startMs = now; // 开始时间太早则从当前时刻开始
        }

        String kind;
        String code;
        Forex forex = forexService.findByCode(sym.toUpperCase());
        if (forex != null) {
            kind = "forex";
            code = sym.toUpperCase();
        } else {
            Currencys currency = currencyService.findByName(sym);
            if (currency == null) currency = currencyService.findByName(sym.toUpperCase());
            if (currency == null) currency = currencyService.findByName(sym.toLowerCase());
            if (currency != null) {
                kind = "coin";
                code = currency.getName().toLowerCase();
            } else {
                return null; // 既不是外汇也不是平台币种：走原有“人工K线”逻辑即可
            }
        }

        double lo = Math.min(minPrice, maxPrice);
        double hi = Math.max(minPrice, maxPrice);
        Scenario s = new Scenario();
        s.kind = kind;
        s.symbol = code;
        s.startMs = startMs;
        s.endMs = endMs;
        s.startPrice = rising ? lo : hi;
        s.endPrice = rising ? hi : lo;
        scenarios.put(key(kind, code), s);
        log.info("[teach] scenario registered: {} {} {} -> {}  {} ~ {}  (price {} -> {})",
                kind, code, new java.util.Date(startMs), new java.util.Date(endMs), s.startPrice, s.endPrice);
        return s;
    }

    public Scenario getActive(String kind, String symbol) {
        String k = key(kind, symbol);
        Scenario s = scenarios.get(k);
        if (s == null) return null;
        long now = System.currentTimeMillis();
        if (s.expired(now)) {
            scenarios.remove(k);
            return null;
        }
        return s;
    }

    /** 当前是否有生效中的场景（用于控制K线图表覆盖） */
    public boolean isActive(String kind, String symbol) {
        Scenario s = getActive(kind, symbol);
        return s != null && s.active(System.currentTimeMillis());
    }

    public java.util.List<Map<String, Object>> listActive() {
        java.util.List<Map<String, Object>> out = new java.util.ArrayList<>();
        long now = System.currentTimeMillis();
        for (Scenario s : scenarios.values()) {
            if (s.expired(now)) continue;
            Map<String, Object> m = new java.util.LinkedHashMap<>();
            m.put("kind", s.kind);
            m.put("symbol", s.symbol);
            m.put("start", s.startMs);
            m.put("end", s.endMs);
            m.put("startPrice", s.startPrice);
            m.put("endPrice", s.endPrice);
            m.put("currentPrice", priceOf(s, now));
            m.put("active", s.active(now));
            out.add(m);
        }
        return out;
    }

    public void clearAll() {
        scenarios.clear();
    }

    public void clear(String kind, String symbol) {
        scenarios.remove(key(kind, symbol));
    }

    private double priceOf(Scenario s, long now) {
        if (now < s.startMs) return s.startPrice;
        return s.priceAt(now);
    }

    // ------------------------------------------------------------------
    //  Coin (crypto / perpetual underlying) overrides
    // ------------------------------------------------------------------

    /** 加密币场景：对读取到的 BIBCoin 套用模拟价（不修改 Redis 里的真实对象） */
    public BIBCoin applyCoinOverride(String coin, BIBCoin real) {
        if (real == null) return null;
        String sym = coin == null ? null : coin.toLowerCase();
        Scenario s = sym == null ? null : getActive("coin", sym);
        if (s == null) return real;
        long now = System.currentTimeMillis();
        double price = priceOf(s, now);
        try {
            BIBCoin copy = JSON.parseObject(JSON.toJSONString(real), BIBCoin.class);
            BigDecimal close = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP);
            BigDecimal open = copy.getOpen() == null ? close : copy.getOpen();
            BigDecimal high = copy.getHigh() == null ? close : copy.getHigh();
            BigDecimal low = copy.getLow() == null ? close : copy.getLow();
            copy.setClose(close);
            copy.setOpen(open);
            copy.setHigh(high.max(close));
            copy.setLow(low.min(close));
            try {
                if (open != null && open.doubleValue() > 0) {
                    copy.setChange(close.subtract(open).divide(open, 6, RoundingMode.HALF_UP).doubleValue() * 100);
                }
            } catch (Exception ignore) {
            }
            return copy;
        } catch (Exception e) {
            log.warn("[teach] applyCoinOverride failed: {}", e.getMessage());
            return real;
        }
    }

    /** 读取报价：优先取模拟价；若不是加密币但属于外汇代码，则用外汇报价构造一个 BIBCoin（供后台“当前价格”/内部调用） */
    public BIBCoin readCoin(String coin, ValueOperations valueOperations) {
        if (coin == null) return null;
        String lower = coin.toLowerCase();
        String upper = coin.toUpperCase();
        Object obj = null;
        try {
            obj = valueOperations.get(lower);
        } catch (Exception ignore) {
        }
        if (obj instanceof BIBCoin) {
            return applyCoinOverride(lower, (BIBCoin) obj);
        }
        if (obj == null) {
            try {
                obj = valueOperations.get(upper);
            } catch (Exception ignore) {
            }
            if (obj instanceof BIBCoin) {
                return applyCoinOverride(lower, (BIBCoin) obj);
            }
        }
        // 外汇代码 → 构造 BIBCoin（用于后台插针设置页的“当前价格”自动读取）
        try {
            if (forexService.findByCode(upper) != null) {
                Object fxObj = valueOperations.get(upper);
                if (fxObj instanceof ForexVO) {
                    ForexVO fx = (ForexVO) fxObj;
                    BIBCoin c = new BIBCoin();
                    c.setCurrencyName(upper);
                    c.setClose(new BigDecimal(fx.getClose()));
                    if (fx.getOpen() != null) c.setOpen(new BigDecimal(fx.getOpen()));
                    if (fx.getHigh() != null) c.setHigh(new BigDecimal(fx.getHigh()));
                    if (fx.getLow() != null) c.setLow(new BigDecimal(fx.getLow()));
                    return c;
                }
            }
        } catch (Exception e) {
            log.warn("[teach] read forex as coin failed: {}", e.getMessage());
        }
        return null;
    }

    // ------------------------------------------------------------------
    //  Forex overrides
    // ------------------------------------------------------------------

    public ForexVO applyForexOverride(String code, ForexVO real) {
        if (real == null || code == null) return real;
        Scenario s = getActive("forex", code.toUpperCase());
        if (s == null) return real;
        long now = System.currentTimeMillis();
        double price = priceOf(s, now);
        try {
            ForexVO copy = JSON.parseObject(JSON.toJSONString(real), ForexVO.class);
            String p = BigDecimal.valueOf(price).setScale(5, RoundingMode.HALF_UP).toPlainString();
            copy.setClose(p);
            if (copy.getOpen() == null || copy.getOpen().isEmpty()) copy.setOpen(p);
            if (copy.getHigh() == null || copy.getHigh().isEmpty()) copy.setHigh(p);
            if (copy.getLow() == null || copy.getLow().isEmpty()) copy.setLow(p);
            copy.setHigh(String.valueOf(Math.max(Double.parseDouble(copy.getHigh()), price)));
            copy.setLow(String.valueOf(Math.min(Double.parseDouble(copy.getLow()), price)));
            try {
                double o = Double.parseDouble(copy.getOpen());
                if (o > 0) {
                    copy.setChg(String.format("%.2f", (price - o) / o * 100));
                }
            } catch (Exception ignore) {
            }
            return copy;
        } catch (Exception e) {
            log.warn("[teach] applyForexOverride failed: {}", e.getMessage());
            return real;
        }
    }

    /** 每秒把生效中的币种模拟价通过 WebSocket 推送给 H5/PC（合约页、行情页实时刷新用） */
    @Scheduled(fixedRate = 1000)
    public void pushCoinScenarioQuotes() {
        try {
            long now = System.currentTimeMillis();
            for (Scenario s : scenarios.values()) {
                if (!"coin".equals(s.kind) || !s.active(now)) {
                    continue;
                }
                double price = priceOf(s, now);
                long bucket = now - (now % 60000L);
                double open = priceOf(s, bucket);
                double high = Math.max(open, price);
                double low = Math.min(open, price);
                String p = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP).toPlainString();
                String po = BigDecimal.valueOf(open).setScale(6, RoundingMode.HALF_UP).toPlainString();
                String ph = BigDecimal.valueOf(high).setScale(6, RoundingMode.HALF_UP).toPlainString();
                String pl = BigDecimal.valueOf(low).setScale(6, RoundingMode.HALF_UP).toPlainString();
                JSONObject k = new JSONObject();
                k.put("t", bucket);
                k.put("o", po);
                k.put("h", ph);
                k.put("l", pl);
                k.put("c", p);
                k.put("v", 0);
                JSONObject msg = new JSONObject();
                msg.put("k", k);
                msg.put("change", 0);
                JSONObject obj = new JSONObject();
                obj.put("cmd", "kline");
                obj.put("coin", s.symbol.toUpperCase());
                obj.put("msgTxt", msg.toJSONString());
                obj.put("change", 0);
                obj.put("lowV2", p);
                obj.put("heighV2", p);
                obj.put("v", 0);
                webSocket.sendAllMessage(obj.toJSONString());
            }
        } catch (Exception e) {
            log.warn("[teach] pushCoinScenarioQuotes failed: {}", e.getMessage());
        }
    }
    /** 每秒把生效中的外汇模拟价通过 WebSocket 推送给 H5（外汇K线实时刷新用） */
    @Scheduled(fixedRate = 1000)
    public void pushForexScenarioQuotes() {
        try {
            long now = System.currentTimeMillis();
            long tickSec = (now / 60000L) * 60L;
            for (Scenario s : scenarios.values()) {
                if (!"forex".equals(s.kind) || !s.active(now)) {
                    continue;
                }
                double price = priceOf(s, now);
                String p = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP).toPlainString();
                JSONObject data = new JSONObject();
                data.put("code", s.symbol);
                data.put("price", p);
                data.put("tick_time", tickSec);
                data.put("volume", "0");
                JSONObject msg = new JSONObject();
                msg.put("data", data);
                JSONObject obj = new JSONObject();
                obj.put("cmd", "finance_kline");
                obj.put("coin", s.symbol);
                obj.put("msgTxt", msg.toJSONString());
                webSocket.sendAllMessage(obj.toJSONString());
            }
        } catch (Exception e) {
            log.warn("[teach] pushForexScenarioQuotes failed: {}", e.getMessage());
        }
    }

    /** 真实外汇行情推送到达时，若有模拟场景则把价格改写为模拟价（避免真实价覆盖 K线） */
    public void rewriteForexKlineMessage(JSONObject obj, String code) {
        Scenario s = getActive("forex", code == null ? null : code.toUpperCase());
        if (s == null) {
            return;
        }
        try {
            long now = System.currentTimeMillis();
            long tickSec = (now / 60000L) * 60L;
            double price = priceOf(s, now);
            String p = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP).toPlainString();
            Object raw = obj.get("msgTxt");
            if (raw == null) return;
            JSONObject root = JSONObject.parseObject(raw.toString());
            JSONObject data = root.getJSONObject("data");
            if (data == null) {
                data = new JSONObject();
                root.put("data", data);
            }
            data.put("code", code);
            data.put("price", p);
            data.put("tick_time", tickSec);
            data.put("volume", "0");
            obj.put("msgTxt", root.toJSONString());
        } catch (Exception e) {
            log.warn("[teach] rewriteForexKlineMessage failed: {}", e.getMessage());
        }
    }

    /** 把真实行情推送消息改写为当前模拟价（供 BinanceV2024Controller 推送前调用） */
    public void rewriteKlineMessage(JSONObject obj, String coin) {
        Scenario s = getActive("coin", coin == null ? null : coin.toLowerCase());
        if (s == null) {
            return;
        }
        long now = System.currentTimeMillis();
        double price = priceOf(s, now);
        long bucket = now - (now % 60000L);
        double open = priceOf(s, bucket);
        double high = Math.max(open, price);
        double low = Math.min(open, price);
        String p = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP).toPlainString();
        String po = BigDecimal.valueOf(open).setScale(6, RoundingMode.HALF_UP).toPlainString();
        String ph = BigDecimal.valueOf(high).setScale(6, RoundingMode.HALF_UP).toPlainString();
        String pl = BigDecimal.valueOf(low).setScale(6, RoundingMode.HALF_UP).toPlainString();
        JSONObject k = new JSONObject();
        k.put("t", bucket);
        k.put("o", po);
        k.put("h", ph);
        k.put("l", pl);
        k.put("c", p);
        k.put("v", 0);
        JSONObject msg = new JSONObject();
        msg.put("k", k);
        msg.put("change", 0);
        obj.put("msgTxt", msg.toJSONString());
        obj.put("change", 0);
        obj.put("lowV2", p);
        obj.put("heighV2", p);
        obj.put("v", 0);
    }
    /** 外汇K线覆盖：元素格式 {timestamp(秒),open_price,high_price,low_price,close_price,volume,turnover} */
    public JSONArray overlayForexKline(String code, JSONArray klineList) {
        if (klineList == null || code == null) return klineList;
        Scenario s = getActive("forex", code.toUpperCase());
        if (s == null) return klineList;
        long now = System.currentTimeMillis();
        try {
            int size = klineList.size();
            String prevClose = null;
            for (int i = 0; i < size; i++) {
                JSONObject jo = klineList.getJSONObject(i);
                if (jo == null) continue;
                long ts = 0L;
                try {
                    ts = Long.parseLong(jo.getString("timestamp")) * 1000L;
                } catch (Exception ignore) {
                }
                boolean last = (i == size - 1);
                boolean inWindow = ts >= s.startMs - 60000L && ts <= s.endMs;
                if (!inWindow && !last) {
                    prevClose = jo.getString("close_price");
                    continue;
                }
                double price = (last && s.active(now)) ? priceOf(s, now) : s.priceAt(ts);
                String p = BigDecimal.valueOf(price).setScale(5, RoundingMode.HALF_UP).toPlainString();
                String open = prevClose != null ? prevClose : p;
                jo.put("open_price", open);
                jo.put("high_price", BigDecimal.valueOf(Math.max(price, Double.parseDouble(open))).setScale(5, RoundingMode.HALF_UP).toPlainString());
                jo.put("low_price", BigDecimal.valueOf(Math.min(price, Double.parseDouble(open))).setScale(5, RoundingMode.HALF_UP).toPlainString());
                jo.put("close_price", p);
                prevClose = p;
            }
        } catch (Exception e) {
            log.warn("[teach] overlayForexKline failed: {}", e.getMessage());
        }
        return klineList;
    }
    /** 在 K 线数组上叠加模拟走势（contract/spot 图表走 controlKline 接口时使用） */
    public JSONArray overlayCoinKline(String coin, JSONArray jsonArray) {
        if (jsonArray == null || coin == null) return jsonArray;
        String sym = coin.toLowerCase();
        Scenario s = getActive("coin", sym);
        if (s == null) return jsonArray;
        try {
            long now = System.currentTimeMillis();
            int size = jsonArray.size();
            for (int i = 0; i < size; i++) {
                Object o = jsonArray.get(i);
                if (!(o instanceof JSONArray)) continue;
                JSONArray jo = (JSONArray) o;
                if (jo.size() < 5) continue;
                long time;
                try {
                    time = jo.getLongValue(0);
                } catch (Exception e) {
                    continue;
                }
                boolean last = (i == size - 1);
                boolean inWindow = time >= s.startMs - 60000L && time <= s.endMs;
                if (!inWindow && !last) continue;
                double price = last && s.active(now) ? priceOf(s, now) : s.priceAt(time + 30000L);
                BigDecimal p = BigDecimal.valueOf(price).setScale(6, RoundingMode.HALF_UP);
                double openPrice = price;
                try {
                    openPrice = jo.getDoubleValue(1);
                } catch (Exception ignore) {
                }
                jo.set(1, BigDecimal.valueOf(openPrice).setScale(6, RoundingMode.HALF_UP));
                jo.set(2, p.max(BigDecimal.valueOf(openPrice).setScale(6, RoundingMode.HALF_UP)));
                jo.set(3, p.min(BigDecimal.valueOf(openPrice).setScale(6, RoundingMode.HALF_UP)));
                jo.set(4, p);
            }
        } catch (Exception e) {
            log.warn("[teach] overlayCoinKline failed: {}", e.getMessage());
        }
        return jsonArray;
    }
}
