package com.e4;

import com.e4.controller.BinanceV2024Controller;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CryptoMarketBootstrap {

    @Resource
    private BinanceV2024Controller binanceV2024Controller;

    @EventListener(ApplicationReadyEvent.class)
    public void startCryptoStreams() {
        try {
            log.info("====应用启动完成，自动启动虚拟币K线流====");
            binanceV2024Controller.startBinanceKline2();
        } catch (Exception e) {
            log.error("自动启动虚拟币K线流失败", e);
        }

        try {
            log.info("====应用启动完成，自动启动虚拟币深度流====");
            binanceV2024Controller.startBinanceBook();
        } catch (Exception e) {
            log.error("自动启动虚拟币深度流失败", e);
        }
    }
}
