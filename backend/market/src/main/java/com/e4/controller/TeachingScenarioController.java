package com.e4.controller;

import com.e4.teach.TeachingScenarioService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教学场景管理接口（无前端 UI，课堂维护用）：
 *   GET /market/teach/status         查看当前生效中的模拟场景
 *   GET /market/teach/stop           立即恢复真实行情（清空全部场景）
 *   GET /market/teach/clear?symbol=  清除指定品种场景（symbol 支持 btc / USDCAD）
 *
 * 触发方式仍然是后台现有的「行情控制 → 插针设置」表单，此处仅用于查询与恢复。
 */
@RestController
public class TeachingScenarioController {

    @Resource
    private TeachingScenarioService teachingScenarioService;

    @RequestMapping("/teach/status")
    public MessageResult status() {
        MessageResult r = MessageResult.success();
        r.setData(teachingScenarioService.listActive());
        return r;
    }

    @RequestMapping("/teach/stop")
    public MessageResult stop() {
        teachingScenarioService.clearAll();
        MessageResult r = MessageResult.success();
        r.setData("all scenarios cleared, real quotes restored");
        return r;
    }

    @RequestMapping("/teach/clear")
    public MessageResult clear(@RequestParam("symbol") String symbol) {
        String s = symbol == null ? "" : symbol.trim();
        teachingScenarioService.clear("coin", s.toLowerCase());
        teachingScenarioService.clear("forex", s.toUpperCase());
        MessageResult r = MessageResult.success();
        r.setData("cleared " + s);
        return r;
    }
}
