package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.constant.WalletLogEnum;
import com.e4.constant.WithdrawStatus;
import com.e4.entity.*;
import com.e4.entity.Currency;
import com.e4.service.*;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

/**
 * app提币申请
 *
 * @date 2025年01月01日
 */
@RestController
@Slf4j
@RequestMapping(value = "/withdraw", method = RequestMethod.POST)
public class WithdrawController extends BaseController {
    @Resource
    private BankcardService bankcardService;

    @GetMapping("getWithdrawLegalList")
    public MessageResult  getWithdrawLegalList(){
        List<WithdrawLegal> list= this.withdrawRecordService.getWithdrawLegalList();
        MessageResult result = new MessageResult();
        result.setData(list);
        return result;
    }
    @GetMapping("getBankcard")
    public MessageResult getBankcard(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            String legal=request.getParameter("legal");
            Bankcard po = this.bankcardService.getBankcardByUid(uid,legal);
            Map<String, Object> data = new HashMap<>();
            if (po != null) {
                data.put("bankcard", po);
                data.put("hasset", "1");
            }else {
                data.put("bankcard",null);
                data.put("hasset","0");
            }
            messageResult.setData(data);
            return messageResult;


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    /**
     * 提币记录

     */
    @GetMapping("record")
    public MessageResult pageWithdraw() {
        if (StpUtil.isLogin()) {
            MessageResult mr = MessageResult.success();
            Long memberId = StpUtil.getLoginIdAsLong();
            List<WithdrawRecord> records = withdrawRecordService.findAll(memberId);
            mr.setData(records);
            return mr;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private AppConfigService appConfigService;

    @ResponseBody
    @RequestMapping("withdrawFee")
    public  MessageResult withdrawFee(
             @RequestBody Map<String, String> params
    ) throws Exception {
        String coin = params.get("coin");
        log.info("传递币种0218==>" + coin);
        AppConfig appConfig = appConfigService.findOne(3L);//平台提币手续费
        if ("ETH".equals(coin)) {
            AppConfig minAppConfig = appConfigService.findOne(61L);//平台提币手续费
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(appConfig.getValue());
            messageResult.setMoney(new BigDecimal(minAppConfig.getValue()));
            return messageResult;
        }
        if ("BTC".equals(coin)) {
            AppConfig minAppConfig = appConfigService.findOne(71L);//平台提币手续费
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(appConfig.getValue());
            messageResult.setMoney(new BigDecimal(minAppConfig.getValue()));
            return messageResult;
        }
        else if ("USDT".equals(coin)) {
            AppConfig minAppConfig = appConfigService.findOne(6L);//平台提币手续费
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(appConfig.getValue());
            messageResult.setMoney(new BigDecimal(minAppConfig.getValue()));
            return messageResult;
        }
        return null;
    }

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @Resource
    private MemberService memberService;

    @Resource
    private CoinService coinService;

    @Resource
    private WithdrawRecordService withdrawRecordService;

    @Resource
    private WalletLogService walletLogService;

    //提币申请2024-08-03
    @RequestMapping("apply/code")
    @Transactional(rollbackFor = Exception.class)
    public MessageResult withdrawCode(
            @RequestParam("unit") String unit, //提币币种
            @RequestParam("address")String address,//客户提币地址
            @RequestParam("amount")BigDecimal amount //提币数量
    ) throws Exception {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            Currency coin = coinService.findByUnit(unit);
            if ("ETH".equals(unit)||"BTC".equals(unit)) {
                amount.setScale(6, BigDecimal.ROUND_DOWN);
            }else if ("USDT".equals(unit)) {
                amount.setScale(2, BigDecimal.ROUND_DOWN);
            }

            AppConfig appConfig = appConfigService.findOne(3L);//平台提币手续费

            BigDecimal fee = amount.multiply(new BigDecimal(appConfig.getValue()));


            MemberWalletFund memberWallet = memberWalletFundService.getMemberWalletFund(memberId, coin.getName());
            BigDecimal dbBalance = memberWallet.getBalance();
            if ("ETH".equals(unit)||"BTC".equals(unit)) {
                dbBalance = dbBalance.setScale(6, BigDecimal.ROUND_DOWN);
            }else if ("USDT".equals(unit)) {
                dbBalance = dbBalance.setScale(2, BigDecimal.ROUND_DOWN);
            }


            log.info("dbBalance=>" + dbBalance + "  amount=>" + amount);

            //
            BigDecimal before = memberWallet.getBalance();
            before = before.setScale(6, BigDecimal.ROUND_DOWN);
            BigDecimal after = before.subtract(amount);
            after = after.setScale(6, BigDecimal.ROUND_DOWN);

            //


            Member member = memberService.findOne(memberId);
//        RealNameStatus realNameStatus = member.getRealNameStatus();
//        if(!"已认证".equals(realNameStatus.getCnName())){
//            return MessageResult.error(sourceService.getMessage("NO_REALNAM"));
//        }


            Integer result = memberWalletFundService.deductBalance(memberWallet, amount);
//        if (result != 0) {
//            throw new InformationExpiredException("Information Expired");
//        }
            WithdrawRecord withdrawApply = new WithdrawRecord();

            log.info("before=>" + before + "  after=>" + after);
            withdrawApply.setBeforeBalance(before);
            withdrawApply.setAfterBalance(after);


            withdrawApply.setCoinName(unit);
            withdrawApply.setFee(fee);
            withdrawApply.setArrivedAmount(sub(amount, fee));
            withdrawApply.setMemberId(memberId);
            withdrawApply.setTotalAmount(amount);
            withdrawApply.setAddress(address);
            //withdrawApply.setRemark(remark);
            withdrawApply.setCanAutoWithdraw(coin.getCanAutoWithdraw());

            String orderNo = GeneratorUtil.getOrderId("W");
            withdrawApply.setOrderNo(orderNo);

            withdrawApply.setStatus(WithdrawStatus.PROCESSING);
            withdrawApply.setIsAuto(0);
            withdrawApply.setAccount(member.getEmail());
            withdrawApply.setCreateTime(new Date());
            if (withdrawRecordService.insert(withdrawApply) != null&&withdrawApply.getId()>0) {

                try {
                    //String msg = "您有用户提现,提现金额" + withdrawApply.getTotalAmount();
                    //String url = "http://127.0.0.1:6004/market/binance/stomp/push?cmd=withdraw&msg=" + msg;
                    //HttpClientUtil.post2024(url);
                    WalletLog walletLog = new WalletLog();
                    walletLog.setOrderNo(orderNo);
                    walletLog.setBusinessType(WalletLogEnum.WITHDRAW);
                    walletLog.setUserId(memberId);
                    walletLog.setCreateTime(new Date());
                    walletLog.setOrderId(withdrawApply.getId());
                    walletLog.setCatid(1);
                    walletLog.setBeforeBalance(before+"");
                    walletLog.setAfterBalance(after+"");
                    walletLog.setChangeVal(amount+"");
                    walletLog.setAccount(member.getEmail());
                    walletLog.setCoin(unit);

                    walletLogService.save(walletLog);



                } catch (Exception e) {
                    e.printStackTrace();
                }

                return MessageResult.success(sourceService.getMessage("APPLY_AUDIT"));
            }
            return MessageResult.error("error");
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    @Resource
    private LocaleMessageSourceService sourceService;
}
