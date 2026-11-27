package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.e4.entity.ExchangeCoin;

import com.e4.service.ExchangeCoinService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@Slf4j
@RestController
@RequestMapping("spot")
public class SpotCoinController {

    @PostMapping("saveSpotSymbol")
    public MessageResult saveSpotSymbol(HttpServletRequest request) {
        ExchangeCoin exchangeCoin = new ExchangeCoin();
        String symbol = request.getParameter("symbol");
        if (StringUtils.isNotBlank(symbol)) {
            symbol=symbol.toUpperCase();
            exchangeCoin.setSymbol(symbol);
        }
        boolean b = this.exchangeCoinService.selectBysymbol(symbol);
        if (b) {
            return MessageResult.error(500, symbol + "交易对已经存在");
        }


        String enable = request.getParameter("enable");
        if (StringUtils.isNotBlank(enable)) {
            exchangeCoin.setEnable(Integer.parseInt(enable));
        }
        String coinSymbol = request.getParameter("coinSymbol");
        if (StringUtils.isNotBlank(coinSymbol)) {
            coinSymbol=coinSymbol.toUpperCase();
            exchangeCoin.setCoinSymbol(coinSymbol);
        }
        String visible = request.getParameter("visible");
        if (StringUtils.isNotBlank(visible)) {
            exchangeCoin.setVisible(Integer.parseInt(visible));
        }
        String fee = request.getParameter("fee");
        if (StringUtils.isNotBlank(fee)) {
            try {
                exchangeCoin.setFee(new BigDecimal(fee));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String minVolume = request.getParameter("minVolume");
        if (StringUtils.isNotBlank(minVolume)) {
            exchangeCoin.setMinVolume(new BigDecimal(minVolume));
        }
        String sort = request.getParameter("sort");
        if (StringUtils.isNotBlank(sort)) {
            exchangeCoin.setSort(Integer.parseInt(sort));
        }
        String coinScale = request.getParameter("coinScale");
        if (StringUtils.isNotBlank(coinScale)) {
            exchangeCoin.setCoinScale(Integer.parseInt(coinScale));
        }
        String idStr = request.getParameter("id");
        Long id = 0L;
        try {
            id = Long.valueOf(idStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (id>0) {
            exchangeCoin.setId(id);
            exchangeCoinService.updateSymbol(exchangeCoin);

        } else {
            exchangeCoinService.saveSymbol(exchangeCoin);
        }

        return MessageResult.success();
    }


    @Resource
    private ExchangeCoinService exchangeCoinService;

    @PostMapping("getCoinPage")
    public MessageResult getOrderPage(
            HttpServletRequest request,
            @RequestParam("pageNo") int pageNo,
            @RequestParam("pageSize") int pageSize
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }


        String symbol = request.getParameter("symbol");
        if (StringUtils.isBlank(symbol)) {
            symbol = null;
        } else {
            symbol = symbol.toUpperCase();
        }
        Integer status = -1;
        String statusStr = request.getParameter("status");
        if (StringUtils.isNotBlank(statusStr)) {
            status = Integer.valueOf(statusStr);
        }
        IPage<ExchangeCoin> page = new Page<>(pageNo, pageSize);
        IPage<ExchangeCoin> iPage = exchangeCoinService.selectSpotCoinPage(page, symbol, status);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }
}
