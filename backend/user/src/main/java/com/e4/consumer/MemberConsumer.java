package com.e4.consumer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.*;
import com.e4.service.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
public class MemberConsumer {
    @Resource
    private CoinService coinService;


    @Resource
    private MemberWalletService memberWalletService;

    @Resource
    private MemberWalletFinancialService memberWalletFinancialService;

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @Resource
    private MemberWalletOptionService memberWalletOptionService;

    @Resource
    private MemberContractWalletService memberContractWalletService;

    @KafkaListener(topics = {"member-register"})
    public void handle(String content) {
        log.info("handle member-register,data={}", content);

        JSONObject json = JSON.parseObject(content);

        List<Currency> coins =  coinService.findAll();
        for(Currency coin:coins) {
            Integer canRecharge=coin.getCanRecharge();

            String account=json.getString("email");
            String coinName=coin.getName();
            if(!"DENT".equals(coinName)) {
                log.info("memberId:{},name:{}", json.getLong("uid"), coin.getName());
                MemberWallet wallet = new MemberWallet();
                wallet.setCoinname(coin.getName());

                wallet.setMemberId(json.getLong("uid"));
                wallet.setBalance(new BigDecimal(0));
                wallet.setFrozenBalance(new BigDecimal(0));
                wallet.setAccount(account);
                memberWalletService.save(wallet);


                //
                if ("USDT".equals(coin.getName())) {//理财只要USDT
                    MemberWalletFinancial wallet2 = new MemberWalletFinancial();
                    wallet2.setCoinname(coin.getName());
                    wallet2.setMemberId(json.getLong("uid"));
                    wallet2.setBalance(new BigDecimal(0));
                    wallet2.setFrozenBalance(new BigDecimal(0));
                    wallet2.setAccount(account);
                    memberWalletFinancialService.save(wallet2);
                }

                if (canRecharge != null && canRecharge == 1) {//是否允许充币
                    MemberWalletFund memberWalletFund = new MemberWalletFund();
                    memberWalletFund.setCoinname(coin.getName());
                    memberWalletFund.setMemberId(json.getLong("uid"));
                    memberWalletFund.setBalance(new BigDecimal(0));
                    memberWalletFund.setFrozenBalance(new BigDecimal(0));
                    memberWalletFund.setAccount(account);
                    memberWalletFundService.save(memberWalletFund);
                }

                if ("USDT".equals(coinName)) {
                    MemberWalletOption wallet3 = new MemberWalletOption();
                    wallet3.setCoinname(coin.getName());

                    wallet3.setMemberId(json.getLong("uid"));
                    wallet3.setBalance(new BigDecimal(0));
                    wallet3.setFrozenBalance(new BigDecimal(0));
                    wallet3.setAccount(account);
                    memberWalletOptionService.save(wallet3);

                    MemberContractWallet memberContractWallet = new MemberContractWallet();
                    memberContractWallet.setCoinname(coin.getName());

                    memberContractWallet.setMemberId(json.getLong("uid"));
                    memberContractWallet.setCoinBalance(new BigDecimal(0));

                    memberContractWalletService.save(memberContractWallet);
                    log.info("保存秒合约钱包==>{}");
                }


/** 此处获取地址注释掉，所有币种地址由用户主动获取才生成  **/
//            if(coin.getEnableRpc() == BooleanEnum.IS_TRUE) {
//                String account = "U" + json.getLong("uid");
//                //远程RPC服务URL,后缀为币种单位
//                String serviceName = "SERVICE-RPC-" + coin.getName();
//                try{
//                    String url = "http://" + serviceName + "/rpc/address/{account}";
//                    ResponseEntity<MessageResult> result = restTemplate.getForEntity(url, MessageResult.class, account);
//                    logger.info("remote call:service={},result={}", serviceName, result);
//                    if (result.getStatusCode().value() == 200) {
//                        MessageResult mr = result.getBody();
//                        logger.info("mr={}", mr);
//                        if (mr.getCode() == 0) {
//                            //返回地址成功，调用持久化
//                            String address = (String) mr.getData();
//                            wallet.setAddress(address);
//                        }
//                    }
//                }
//                catch (Exception e){
//                    logger.error("call {} failed,error={}",serviceName,e.getMessage());
//                    wallet.setAddress("");
//                }
//            }
//            else{
//                wallet.setAddress("");
//            }
                //保存
            }

        }

    }
}
