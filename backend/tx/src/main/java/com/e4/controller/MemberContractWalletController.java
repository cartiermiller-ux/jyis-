package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;

import com.alibaba.fastjson.JSONObject;
import com.e4.entity.ContractCoin;
import com.e4.entity.Member;
import com.e4.entity.MemberContractWallet;
import com.e4.service.ContractCoinService;
import com.e4.service.ContractOrderEntrustService;
import com.e4.service.MemberContractWalletService;
import com.e4.service.MemberService;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("/swap/wallet")
public class MemberContractWalletController {
    @RequestMapping("getUSDTWallet")
    public MessageResult getUSDTWallet(HttpServletRequest request) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();
        MemberContractWallet data= memberContractWalletService.findUSDTWalletByMemberId(currentUid);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);

        return messageResult;

    }



    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private MemberContractWalletService walletService;


    @Resource
    private MemberService memberService;
    @Resource
    private RestTemplate restTemplate;
    @Resource
    private ContractCoinService contractCoinService;




    @Resource
    private ContractOrderEntrustService contractOrderEntrustService;

    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Resource
    private RedisTemplate redisTemplate;

    /**
     * 查询所有合约账户
     *
     *
     * @return
     */
    @RequestMapping("list")
    public MessageResult getWalletList(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long currentUid = StpUtil.getLoginIdAsLong();

            ValueOperations valueOperations = redisTemplate.opsForValue();
            System.out.println("=====>进来了1");
            Member member = memberService.findOne(currentUid);
            System.out.println("=====>进来了2");
            List<MemberContractWallet> list = memberContractWalletService.findAllByMemberId(currentUid);
            System.out.println("=====>进来了3");
            System.out.println("=====>进来了4");

            String serviceName = "bitrade-market";
            String url = "http://" + serviceName + "/market/exchange-rate/usd-cny";
            //ResponseEntity<MessageResult> retResult = restTemplate.getForEntity(url, MessageResult.class);
            BigDecimal rate = BigDecimal.valueOf(7);
//        if (retResult.getStatusCode().value() == 200 && retResult.getBody().getCode() == 0) {
//            rate = new BigDecimal((Double) retResult.getBody().getData());
//        }

            // 计算账户权益
            for (MemberContractWallet wallet : list) {
                String symbolStr = wallet.getCoinname();
                symbolStr = symbolStr.toLowerCase();
                symbolStr = symbolStr.replace("/usdt", "");
                log.info("钱包币种==>" + symbolStr);

                //BIBCoin bibCoin=(BIBCoin)valueOperations.get(symbolStr);
                //

                String urlStr = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + symbolStr;
                BigDecimal currentPrice = new BigDecimal(1);//下单时价格
                if (!"usdt".equals(symbolStr)) {
                    String result = HttpClientUtil.get(urlStr, null, null);
                    log.info("币种返回=>" + result.toString());
                    JSONObject jsonObject = JSONObject.parseObject(result);
                    JSONObject resultCoin = jsonObject.getJSONObject("data");

                    if (resultCoin != null) {
                        currentPrice = resultCoin.getBigDecimal("close");
                    }
                }

                //


                //BigDecimal currentPrice = bibCoin.getClose();
                BigDecimal coinBalance = wallet.getCoinBalance();
                coinBalance = coinBalance.multiply(currentPrice);//币种数量*币价
                wallet.setUsdtBalance(coinBalance);
                // 计算金本位权益（多仓 + 空仓）
                BigDecimal usdtTotalProfitAndLoss = BigDecimal.ZERO;
                // 多仓计算方法：（当前价格 / 开仓均价 - 1）* （可用仓位 + 冻结仓位） * 合约面值
                if (wallet.getUsdtBuyPrice().compareTo(BigDecimal.ZERO) > 0) {
                    usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(currentPrice.divide(wallet.getUsdtBuyPrice(), 8, BigDecimal.ROUND_HALF_DOWN).subtract(BigDecimal.ONE).multiply(wallet.getUsdtBuyPosition().add(wallet.getUsdtFrozenBuyPosition())).multiply(wallet.getUsdtShareNumber()));
                }

                // 空仓计算方法：（1 - 当前价格 / 开仓均价）* （可用仓位 + 冻结仓位） * 合约面值
                if (wallet.getUsdtSellPrice().compareTo(BigDecimal.ZERO) > 0) {
                    usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(BigDecimal.ONE.subtract(currentPrice.divide(wallet.getUsdtSellPrice(), 8, BigDecimal.ROUND_HALF_DOWN)).multiply(wallet.getUsdtSellPosition().add(wallet.getUsdtFrozenSellPosition())).multiply(wallet.getUsdtShareNumber()));
                }
                System.out.println("=====>进来了5");
                //wallet.setUsdtTotalProfitAndLoss(usdtTotalProfitAndLoss);
                //wallet.setCurrentPrice(currentPrice);
                //wallet.getContractCoin().setUsdtRate(rate);
                //wallet.getContractCoin().setName(wallet.getContractCoin().getCoinSymbol() + " " + msService.getMessage("SWAP_NAME"));
            }
            System.out.println("=====>进来了6");
            MessageResult result = MessageResult.success("success");
            result.setData(list);
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    /**
     * 获取用户指定合约币种的钱包信息
     *
     * @return
     */
    @RequestMapping("detail")
    public MessageResult getContractWallet(HttpServletRequest request, Long contractCoinId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();

        ContractCoin coin = contractCoinService.findOne(contractCoinId);
//        if(coin == null) {
//            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
//        }
        Member member = memberService.findOne(currentUid);
        if(member == null) {
            //return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));
        }
        MemberContractWallet wallet = memberContractWalletService.findByMemberIdAndContractCoin(currentUid, coin.getName());
        if(wallet == null) {
            //return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }

        // 计算账户权益
        //BigDecimal currentPrice = contractCoinMatchFactory.getContractCoinMatch(coin.getSymbol()).getNowPrice();

        // 计算金本位权益（多仓 + 空仓）
//        BigDecimal usdtTotalProfitAndLoss = BigDecimal.ZERO;
//        // 多仓计算方法：（当前价格 / 开仓均价 - 1）* （可用仓位 + 冻结仓位） * 合约面值
//        if(wallet.getUsdtBuyPrice().compareTo(BigDecimal.ZERO) > 0) {
//            usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(currentPrice.divide(wallet.getUsdtBuyPrice(), 8, BigDecimal.ROUND_HALF_DOWN).subtract(BigDecimal.ONE).multiply(wallet.getUsdtBuyPosition().add(wallet.getUsdtFrozenBuyPosition())).multiply(wallet.getUsdtShareNumber()));
//        }
//        // 空仓计算方法：（1 - 当前价格 / 开仓均价）* （可用仓位 + 冻结仓位） * 合约面值
//        if(wallet.getUsdtSellPrice().compareTo(BigDecimal.ZERO) > 0) {
//            usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(BigDecimal.ONE.subtract(currentPrice.divide(wallet.getUsdtSellPrice(), 8, BigDecimal.ROUND_HALF_DOWN)).multiply(wallet.getUsdtSellPosition().add(wallet.getUsdtFrozenSellPosition())).multiply(wallet.getUsdtShareNumber()));
//        }
//
//        wallet.setUsdtTotalProfitAndLoss(usdtTotalProfitAndLoss);
//        wallet.getContractCoin().setCurrentPrice(currentPrice);

        MessageResult result = MessageResult.success("success");
        result.setData(wallet);
        return result;
    }



//    @RequestMapping("all")
//    public MessageResult getContractWallet(@RequestParam("symbol") String symbol) {
//        List<MemberContractWallet> list = contractCoinMatchFactory.getContractCoinMatch(symbol).getMemberContractWalletList();
//        MessageResult result = MessageResult.success("success");
//        result.setData(list);
//        return result;
//    }

}
