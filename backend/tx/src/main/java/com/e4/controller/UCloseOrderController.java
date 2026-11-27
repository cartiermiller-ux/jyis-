package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.e4.entity.AppConfig;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.Member;
import com.e4.entity.MemberContractWallet;
import com.e4.service.*;
import com.e4.utils.ContractOrderEntrustType;
import com.e4.utils.MessageResult;

import com.e4.vo.UOrderVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@Slf4j
@RestController
@RequestMapping("/uCloseOrder")
public class UCloseOrderController {
    @Autowired
    private AppConfigService dAppConfigService;
    @Autowired
    private MemberService memberService;
    @Autowired
    private LocaleMessageSourceService msService;

    @Autowired
    private MemberContractWalletService memberContractWalletService;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ContractOrderEntrustService contractOrderEntrustService;

    @Resource
    private ContractCoinMatchService contractCoinMatchService;

    @Resource
    private RestTemplate restTemplate;

    //客户自己点击合约平仓按钮
    @RequestMapping("close")
    public MessageResult closeOrder(
                                    @RequestParam(value = "orderId") Long orderId//订单ID

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        //close_swap_order_fee
        AppConfig dAppConfig=dAppConfigService.findOne(14L);
        String feeStr=dAppConfig.getValue();
        Double fee=Double.valueOf(feeStr);

        Member member = memberService.findOne(uid);
        if (member == null) return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));

        if (member.getTransactionStatus()==-1) {
            return MessageResult.error(500, "Prohibited operation, please contact customer service");
        }
        // 获取账户
        MemberContractWallet memberContractWallet = memberContractWalletService.findUSDTWalletByMemberId(uid);
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("NONSUPPORT_COIN"));
        }
        //
        ContractOrderEntrust order=contractOrderEntrustService.findOne(orderId);
        order.setStatus(4);// 0:委托中  1:已撤销 2:委托失败 3:委托成功  4:已平仓

        contractCoinMatchService.dealCloseOrder(order);
        //从redis删除副本
        String url2 = "http://127.0.0.1:6004/market/v2/uorder/delFromRedis";
        UOrderVO vo = new UOrderVO();
        vo.setId(orderId);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Object> entity = new HttpEntity<>(vo, headers);
        restTemplate.postForEntity(url2, entity, String.class);



        //通知钱包变更
        /**
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("symbol", contractCoin.getSymbol());
        jsonObj.put("walletId", memberContractWallet.getId());
        kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));
         **/

        log.info(">>>>>>>>>>操作完成>>>>>>>>>>");
        // 返回结果
        MessageResult result = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
        result.setData(order);
        return result;



    }
}

