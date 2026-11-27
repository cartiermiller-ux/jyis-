# -*- coding: utf-8 -*-
import io, os, sys
SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java\market\src\main\java\com\e4\controller\BinanceV2024Controller.java"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\market-patch\com\e4\controller\BinanceV2024Controller.java"
text = io.open(SRC, encoding="utf-8").read()
if "TeachingScenarioService" not in text:
    text = text.replace("import com.e4.ws.WebSocket2;", "import com.e4.ws.WebSocket2;\nimport com.e4.teach.TeachingScenarioService;\nimport org.springframework.beans.factory.annotation.Autowired;")
    text = text.replace("    private WebSocket2 webSocket;", "    private WebSocket2 webSocket;\n\n    @Autowired\n    private TeachingScenarioService teachingScenarioService;", 1)
anchor = """                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                    webSocket.sendAllMessage(obj.toJSONString());"""
repl = """                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                    // [教学行情模拟] 若存在生效中的模拟场景，用模拟价替换真实行情推送，避免真实行情覆盖模拟价
                    try {
                        if (teachingScenarioService.isActive("coin", currencyName.toLowerCase())) {
                            teachingScenarioService.rewriteKlineMessage(obj, currencyName);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    webSocket.sendAllMessage(obj.toJSONString());"""
if anchor not in text:
    sys.exit("ANCHOR_NOT_FOUND")
text = text.replace(anchor, repl, 1)
os.makedirs(os.path.dirname(OUT), exist_ok=True)
io.open(OUT, "w", encoding="utf-8", newline="\n").write(text)
print("patched BinanceV2024Controller len", len(text))
