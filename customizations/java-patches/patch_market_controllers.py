# -*- coding: utf-8 -*-
"""Generate patched market-module controllers for the teaching scenario simulator."""
import io, os, re, sys

SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java\market\src\main\java\com\e4\controller"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\market-patch\com\e4\controller"
os.makedirs(OUT, exist_ok=True)

def read(name):
    return io.open(os.path.join(SRC, name), "r", encoding="utf-8").read()

def write(name, text):
    io.open(os.path.join(OUT, name), "w", encoding="utf-8", newline="\n").write(text)
    print("patched", name, "len", len(text))

def must_replace(text, old, new, times=None):
    if old not in text:
        sys.exit("PATTERN NOT FOUND: " + old[:120])
    if times is None:
        return text.replace(old, new)
    return text.replace(old, new, times)

# ---------------- 1) BIBKlineController (拉高) ----------------
f = read("BIBKlineController.java")
f = must_replace(f, "import com.e4.service.BIBMarketService;",
                 "import com.e4.service.BIBMarketService;\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "import org.springframework.web.bind.annotation.RequestParam;",
                 "import org.springframework.web.bind.annotation.RequestParam;\nimport org.springframework.beans.factory.annotation.Autowired;")
f = must_replace(f, "    private BIBMarketService bibMarketService;",
                 "    private BIBMarketService bibMarketService;\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;")
f = must_replace(f, "        Double max=Double.valueOf(maxPrice);\n        Double min=Double.valueOf(minPrice);",
                 "        Double max=Double.valueOf(maxPrice);\n        Double min=Double.valueOf(minPrice);\n\n"
                 "        // [教学行情模拟] 若 symbol 是外汇代码/平台币种，则登记实时行情模拟场景（拉盘）\n"
                 "        try {\n"
                 "            teachingScenarioService.register(symbol, fromDateLong, toDateLong, min, max, true);\n"
                 "        } catch (Exception e) {\n"
                 "            e.printStackTrace();\n"
                 "        }")
write("BIBKlineController.java", f)

# ---------------- 2) BIBKlineDownController (拉低) ----------------
f = read("BIBKlineDownController.java")
f = must_replace(f, "import com.e4.service.BIBMarketService;",
                 "import com.e4.service.BIBMarketService;\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "import org.springframework.beans.factory.annotation.Autowired;",
                 "import org.springframework.beans.factory.annotation.Autowired;")  # already there
f = must_replace(f, "    private BIBMarketService bibMarketService;",
                 "    private BIBMarketService bibMarketService;\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;")
f = must_replace(f, "        Double max=Double.valueOf(maxPrice);\n        Double min=Double.valueOf(minPrice);",
                 "        Double max=Double.valueOf(maxPrice);\n        Double min=Double.valueOf(minPrice);\n\n"
                 "        // [教学行情模拟] 拉低场景\n"
                 "        try {\n"
                 "            teachingScenarioService.register(symbol, fromDateLong, toDateLong, min, max, false);\n"
                 "        } catch (Exception e) {\n"
                 "            e.printStackTrace();\n"
                 "        }")
write("BIBKlineDownController.java", f)

# ---------------- 3) BIBInitCurrencyController ----------------
f = read("BIBInitCurrencyController.java")
f = must_replace(f, "import com.e4.service.CurrencyService;",
                 "import com.e4.service.CurrencyService;\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "public class BIBInitCurrencyController {",
                 "public class BIBInitCurrencyController {\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;\n")
f = must_replace(f, "                    BIBCoin coin = (BIBCoin) valueOperations.get(coinName);//0",
                 "                    BIBCoin coin = teachingScenarioService.applyCoinOverride(coinName, (BIBCoin) valueOperations.get(coinName));//0")
f = must_replace(f, "                    BIBCoin redisCoin = (BIBCoin) valueOperations.get(name);",
                 "                    BIBCoin redisCoin = teachingScenarioService.applyCoinOverride(name, (BIBCoin) valueOperations.get(name));")
f = re.sub(r'BIBCoin (\w+) = \(BIBCoin\) valueOperations\.get\("(\w+)"\);',
           r'BIBCoin \1 = teachingScenarioService.applyCoinOverride("\2", (BIBCoin) valueOperations.get("\2"));', f)
# last: the single getLatestQuotation endpoint
f = must_replace(f, "        BIBCoin resultCoin = (BIBCoin) valueOperations.get(coin);\n\n\n        MessageResult messageResult = MessageResult.success();",
                 "        BIBCoin resultCoin = teachingScenarioService.readCoin(coin, valueOperations);\n\n\n        MessageResult messageResult = MessageResult.success();")
write("BIBInitCurrencyController.java", f)

# ---------------- 4) ForexController (market) ----------------
f = read("ForexController.java")
f = must_replace(f, "import com.e4.service.ForexService;",
                 "import com.e4.service.ForexService;\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "    private ForexService forexService;",
                 "    private ForexService forexService;\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;")
f = must_replace(f, "ForexVO data = (ForexVO) valueOperations.get(code);",
                 "ForexVO data = teachingScenarioService.applyForexOverride(code, (ForexVO) valueOperations.get(code));")
f = must_replace(f, "ForexVO stockRedis = (ForexVO) valueOperations.get(code);",
                 "ForexVO stockRedis = teachingScenarioService.applyForexOverride(code, (ForexVO) valueOperations.get(code));")
write("ForexController.java", f)

# ---------------- 5) MarketHomeController ----------------
SC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java\market\src\main\java\com\e4\controller"
f = io.open(os.path.join(SC, "MarketHomeController.java"), "r", encoding="utf-8").read()
f = must_replace(f, "package com.e4.controller;",
                 "package com.e4.controller;\n\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "public class MarketHomeController {",
                 "public class MarketHomeController {\n\n    @org.springframework.beans.factory.annotation.Autowired\n    private TeachingScenarioService teachingScenarioService;\n")
f = re.sub(r'ForexVO (\w+) = \(ForexVO\) valueOperations\.get\("([A-Z]+)"\);',
           r'ForexVO \1 = teachingScenarioService.applyForexOverride("\2", (ForexVO) valueOperations.get("\2"));', f)
write("MarketHomeController.java", f)

# ---------------- 6) BinanceController (controlKline 图表覆盖) ----------------
f = read("BinanceController.java")
f = must_replace(f, "import com.e4.service.BIBMarketService;",
                 "import com.e4.service.BIBMarketService;\nimport com.e4.teach.TeachingScenarioService;")
f = must_replace(f, "    private BIBMarketService bibMarketService;",
                 "    private BIBMarketService bibMarketService;\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;")
f = must_replace(f, "        destSymbol=destSymbol.toLowerCase();",
                 "        destSymbol=destSymbol.toLowerCase();\n"
                 "        // [教学行情模拟] 若该币种存在生效中的模拟场景，则把K线覆盖为模拟走势\n"
                 "        try {\n"
                 "            jsonArray = teachingScenarioService.overlayCoinKline(destSymbol, jsonArray);\n"
                 "        } catch (Exception e) {\n"
                 "            e.printStackTrace();\n"
                 "        }")
write("BinanceController.java", f)

print("ALL PATCHED OK")
