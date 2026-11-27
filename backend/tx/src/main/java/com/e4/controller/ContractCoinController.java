package com.e4.controller;

import com.e4.entity.ContractCoin;
import com.e4.entity.ExchangeCoin;
import com.e4.service.ContractCoinService;
import com.e4.service.ContractOrderEntrustService;

import com.e4.service.ExchangeCoinService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Calendar;
import java.util.List;

@RestController
@RequestMapping("coin")
public class ContractCoinController extends BaseController {

    @Resource
    private ContractCoinService contractCoinService;

    @Resource
    private ContractOrderEntrustService orderEntrustService;

    @Resource
    private ExchangeCoinService exchangeCoinService;

    @RequestMapping("findSpotSymbolList")
    public MessageResult findSpotSymbolList() {
        List<ExchangeCoin> coins = exchangeCoinService.findAll();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(coins);
        return messageResult;
    }



    @RequestMapping("symbol-thumb-v2")
    public MessageResult findSymbolThumbV2() {
        List<ContractCoin> coins = contractCoinService.findAllVisible();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(coins);
        return messageResult;
    }


    /**
     * 获取合约信息
     * @param symbol
     * @return
     */
    @RequestMapping("symbol-info")
    public MessageResult coinInfo(String symbol) {

        ContractCoin coin = contractCoinService.findBySymbol(symbol);
        if(coin == null) {
            return error("合约交易对不存在");
        }
        return success(coin);
    }


}
