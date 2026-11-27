package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.SecondOrderVO;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/v2/second_stock")
public class SecondStockOrderController {



    @Autowired
    private SecondContractService secondContractService;
    @Autowired
    private LocaleMessageSourceService sourceService;
    @Autowired
    private MemberService memberService;


    @Autowired
    CoinService coinService;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private MemberWalletService walletService;

    @Autowired
    private MemberWalletOptionService memberWalletOptionService;

    @Autowired
    private AppConfigService appConfigService;

    @RequestMapping("submitV2")
    public MessageResult submitV2(
                                  @RequestParam(value = "lang", required = false) String lang,
                                  @RequestParam("type") Integer type,
                                  @RequestParam("currencyName") String currencyName,
                                  @RequestParam(value = "coinUnit", required = false) String coinUnit,
                                  @RequestParam(value = "symbolId", required = false) String symbolId,
                                  @RequestParam("seconds") Integer seconds,
                                  @RequestParam("amount") BigDecimal amount,
                                  @RequestParam("category") Integer category
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        BigDecimal u = amount;

        Member user = this.memberService.findOne(uid);
//        if (user.getTransactionStatus().equals(BooleanEnum.IS_FALSE)) {
//            return MessageResult.error(sourceService.getMessage("CANNOT_TRADE"));
//        }


        MemberWalletOption acceptCoinWallet = memberWalletOptionService.findUSDTWalletByMemberId(uid);
        BigDecimal balanceUSDT = acceptCoinWallet.getBalance().subtract(u);//可用余额
        BigDecimal moneyBig = u;
        if (balanceUSDT.compareTo(moneyBig) < 0) {
            return MessageResult.error(506, "您的可用USDT不足");
        }


        //进行基本验证
        Settings settings1 = secondContractService.findSettingsByKey("insurance_start");
        if (settings1 != null) {
            String insurance_start = settings1.getValue();
        }
        //$insurance_end = Setting::getValueByKey('insurance_end','12:00');

        Settings settings2 = secondContractService.findSettingsByKey("insurance_end");
        if (settings2 != null) {
            String insurance_end = settings2.getValue();
        }

        //$insurance_start_datetime = Carbon::parse(date("Y-m-d {$insurance_start}:00"));
        //$insurance_end_datetime = Carbon::parse(date("Y-m-d {$insurance_end}:00"));
        //$use_insurance = 0;//是否使用受保金额
        //$currency = Currency::find($currency_id);
        Currencys coin = this.coinService.findByUnit(coinUnit);
        if (coin == null) {
            //throw new \Exception(trans('microorder.wzdgbz'));
        }


        //throw new \Exception("===>>".$currencyName);


//            $currencyName=strtolower($currencyName);
//            $url="https://api.huobi.pro/market/detail/merged?symbol=".$currencyName."usdt";
//            $result= $this->curl($url);
//            $result=json_decode($result);
//            $tick=$result->tick;
//            $price=$tick->close;

        //currencyName=currencyName.toLowerCase();
        String url = "http://127.0.0.1:6004/market/stock/redis/getStock?code=" + currencyName;
        String result = HttpClientUtil.get(url, null, null);
        System.out.println("币种返回=>" + result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin = jsonObject.getJSONObject("data");
        System.out.println("resultCoin==>" + resultCoin.toJSONString());
        BigDecimal price = null;
        if (resultCoin != null) {
            price = resultCoin.getBigDecimal("close");
        }

//            ValueOperations valueOperations = redisTemplate.opsForValue();
//            //currencyName=currencyName.toLowerCase();
//            System.out.println("当前股票币种==>"+currencyName);
//            Stock stock = (Stock) valueOperations.get(currencyName);
//            String priceStr=stock.getPrice();
//            BigDecimal price=new BigDecimal(priceStr);


//            if (mt_rand(0, 1)) {   2023-05-19注释掉
//                $price = bc_add($price, $float_diff);
//            } else {
//                $price = bc_sub($price, $float_diff);
//            }
        amount = amount.divide(price, BigDecimal.ROUND_HALF_DOWN);
//            $order_data = [
//            'u' =>$number,
//                    'user_id' => $user_id,
//                    'type' => $type,
//                    'match_id' => $match_id,
//                    'currency_id' => $currency_id,
//                    'seconds' => $seconds,
//                    'price' => $price,
//                    'number' => $amount,
//                    'use_insurance' => $use_insurance,
//            ];
        SecondOrders po = new SecondOrders();
        po.setCompleteAt(LocalDateTime.now());

        po.setCategory(category);//0默认是虚拟币秒合约订单   1：股票 2：外汇 3：其他待定
        po.setMemberId(uid);
        po.setSeconds(seconds);
        po.setAmount(amount);
        po.setU(u);
        po.setOpenPrice(price);
        po.setCreatedAt(LocalDateTime.now());


        MicroSeconds microSeconds = this.secondContractService.findBySeconds(seconds);
        Double profitRatio = microSeconds.getProfitRatio();
        Double lossRatio=microSeconds.getLossRatio();

        po.setProfitRatio(profitRatio);
        po.setType(type);
        po.setLossRatio(lossRatio);


        po.setEndPrice(price);//提交订单 和初始价格一样


        String option_order_fee="0";
        try {
            AppConfig dAppConfig = appConfigService.findOne(5L);
            option_order_fee = dAppConfig.getValue();
        }catch (Exception e){
            e.printStackTrace();
        }

        BigDecimal option_order_feeRatio=new BigDecimal(option_order_fee);
        BigDecimal fee=u.multiply(option_order_feeRatio);

        po.setFee(fee);

        po.setFactProfits(new BigDecimal(0));
        po.setStatus(0);//0:进行中 1：盈利  2：亏损

        po.setCoinId(currencyName);
        if (StringUtils.isNotBlank(symbolId)) {
            po.setCoinId(symbolId);
        }
        po.setAccount(user.getEmail());//客户账号Email

        SecondOrders order = this.secondContractService.saveOrder(po);

        memberWalletOptionService.deductBalance(acceptCoinWallet, u);

        memberWalletOptionService.deductBalance(acceptCoinWallet, u);

        //
        Long orderId = order.getId();
        //orderId openPrice type endTime 放入内存 redis
        SecondOrderVO vo = new SecondOrderVO();
        vo.setMemberId(user.getId());//2024-08-11
        vo.setOrderId(orderId);
        vo.setOpenPrice(price);
        vo.setType(type);
        Instant now = Instant.now();
        // 创建一个 Duration 对象，代表 30 秒
        Duration duration = Duration.ofSeconds(seconds);
        // 将 Duration 对象添加到当前时间戳
        Instant futureInstant = now.plus(duration);
        // 将 Instant 对象转换为毫秒时间戳
        long endTime = futureInstant.toEpochMilli();
        vo.setEndTime(endTime);
        vo.setCategory(1);
        vo.setCoinName(currencyName);
        vo.setProfitRatio(profitRatio);
        vo.setLossRatio(lossRatio);
        vo.setAmount(u.doubleValue());

        Integer controlVal= this.memberService.getControlVal(uid);
        vo.setControlVa(controlVal);

        ValueOperations valueOperations = redisTemplate.opsForValue();
        valueOperations.set(orderId, vo);//订单关键信息放入redis

        redisTemplate.opsForList().rightPush("secondOrderIds", orderId);


        //$order = MicroTradeLogic::addOrder($order_data);
        //Redis::set('micro_tip_count', 1);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(order);
        return messageResult;


    }
}
