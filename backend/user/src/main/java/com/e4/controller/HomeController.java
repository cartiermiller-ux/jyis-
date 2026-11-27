package com.e4.controller;


import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.*;
import com.e4.entity.Currency;
import com.e4.service.*;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.*;


@RestController
@Slf4j
@RequestMapping("/api/home")
public class HomeController extends BaseController {
    @Resource
    private AppConfigService appConfigService;


    @ResponseBody
    @PostMapping("/getAppVersion")
    public MessageResult getAppVersion() {
        AppConfig appConfig = appConfigService.findOne(100L);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(appConfig.getValue());

        return messageResult;
    }


    @Resource
    private CurrencyService currencyService;

    @ResponseBody
    @PostMapping("/findAllWallets")
    public MessageResult findAllWallets(HttpServletRequest request) {

        List<PlatformWallet> data = platformWalletService.findAll();
        if (data != null && data.size() > 0) {
            for (PlatformWallet platformWallet : data) {
                String name = platformWallet.getName();
                if (StringUtils.isNotBlank(name)) {
                    String logo = currencyService.findLogoByUnit(name);
                    if (StringUtils.isNotBlank(logo)) {
                        platformWallet.setLogo(logo);
                    }
                }

            }
        }
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(data);

        return messageResult;

    }


    @ResponseBody
    @PostMapping("/getCZAddress")
    public MessageResult getCZAddress(HttpServletRequest request) {
        String key = request.getParameter("key");
        PlatformWallet po = platformWalletService.findByChainName(key);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(po);

        return messageResult;

    }


    @RequestMapping("getRechargeOrderList")
    public MessageResult getOrderList() {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            List<DepositCoin> orderList = depositCoinService.finaAllByMemberId(uid);
            return success(orderList);
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @Autowired
    private PlatformWalletService platformWalletService;
    @Resource
    private MemberService memberService;

    @Resource
    private DepositCoinService depositCoinService;

//    @ResponseBody
//    @PostMapping("/initData")
//    public MessageResult  initData(){
//        DAppConfig item= dAppConfigService.findOne(1L);
//        String csURL= item.getValue();
//
//        MessageResult messageResult = MessageResult.success();
//        messageResult.setData(csURL);
//        return messageResult;
//    }


    //首页 今日收益等
//    @ResponseBody
//    @PostMapping("/homeBigData")
//    public MessageResult homeBigData(@SessionAttribute(SESSION_MEMBER) AuthMember member) {
//        Long uid = member.getId();
//        System.out.println("homeBigData.uid="+uid);
//        Map<String, Object> data = this.memberService.homeBigData(uid);
//        //
//        Double allAiMoney=this.lockMiningService.getAllAiMoney(uid);
//        if (allAiMoney==null){
//            allAiMoney=0D;
//        }
//        data.put("ai",allAiMoney);
//        MessageResult messageResult = MessageResult.success();
//        messageResult.setData(data);
//        return messageResult;
//
//
//    }

//    @Resource
//    private SettingsService settingsService;
//    @Resource
//    private RechargeRecordService rechargeRecordService;
//    @Resource
//    private MemberService memberService;
//


    @PostMapping("/submitRechargeRecord")
    public MessageResult submitRechargeRecord(@RequestBody DepositCoin po
    ) {
        if (StpUtil.isLogin()) {


            po.setCreatedAt(LocalDateTime.now());
            Long userId = StpUtil.getLoginIdAsLong();
            po.setUserId(userId);
            try {
                Member m = this.memberService.findOne(userId);
                String email = m.getEmail();
                po.setTruename(email);
            } catch (Exception e) {
                e.printStackTrace();
            }
            String orderNo = GeneratorUtil.getOrderId("R");
            po.setOrderNo(orderNo);
            po.setStatus(0);//默认是待审核


            this.depositCoinService.save(po);

//            try {
//                String msg = "您有用户充值,充值金额" + po.getMoney();
//                String url = "http://127.0.0.1:6004/market/binance/stomp/push?cmd=recharge&msg=" + msg;
//                String result = HttpClientUtil.post2024(url);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }

            return MessageResult.success();
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    //  http://127.0.0.1:9999/uc/api/home/getCZAddress?key=ERC20
    @Resource
    private LegalWalletService legalWalletService;

    @ResponseBody
    @PostMapping("/getLegalAddress")
    public MessageResult getLegalAddress(HttpServletRequest request) {
        String key = request.getParameter("key");
        LegalWallet po = legalWalletService.findByCoin(key);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(po);

        return messageResult;

    }


    @Resource
    private BannerService bannerService;

    //    @ApiOperation(value = "首页轮播图列表", notes = "首页轮播图列表http://IP地址/uc/api/home/bannerList")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "x-auth-token", value = "token令牌", dataType = "string", example = "ahwyshshs1t3g3g3", required = false, paramType = "必须放在header"),
//            @ApiImplicitParam(name = "lang", value = "语言", dataType = "string", example = "zh_CN:简体中文,en_US:英文,zh_HK:繁体中文，ja_JP:日语，fr_FR,es_ES,de_DE,it_IT,ko_KR", required = true, paramType = "query")
//    })
    @ResponseBody
    @PostMapping("/bannerList")
    public MessageResult bannerList(@RequestParam(value = "lang", required = false) String lang
    ) {
        if (StringUtils.isBlank(lang)) {
            lang = "en";
        }
        List<Banner> list = bannerService.findList(lang);
        MessageResult result = MessageResult.success();
        result.setData(list);
        return result;
    }


//    @ApiOperation(value = "根据分类来查询首页币种列表", notes = "根据分类来查询首页币种列表http://IP地址/uc/api/home/coinList")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "x-auth-token", value = "token令牌", dataType = "string", example = "ahwyshshs1t3g3g3", required = false, paramType = "必须放在header"),
//            @ApiImplicitParam(name = "category", value = "分类", dataType = "integer", example = "0:USDT 1:web3 2:NFT", required = true, paramType = "query")
//    })
//    @ResponseBody
//    @PostMapping("/coinList")
//    public MessageResult coinList(@RequestParam("category") Integer category,
//                                  @RequestHeader("x-auth-token") String token
//                                  ){
//        List<Map<String,Object>> currencyList=this.coinService.findCoinListByCategory(category);
//
//        MessageResult messageResult = MessageResult.success();
//        messageResult.setData(currencyList);
//        messageResult.setMessage("获取根据分类来查询首页币种列表成功");
//        return messageResult;
//    }
//    @Autowired
//    private ExchangeCoinService exchangeCoinService;
//    @RequestMapping("/v2/currencyQuotationList")
//    public MessageResult currencyQuotationList(){
//        List<ExchangeCoin> coins = exchangeCoinService.findAllVisible();
//        MessageResult messageResult=MessageResult.success();
//        messageResult.setData(coins);
//        return messageResult;
//    }


}