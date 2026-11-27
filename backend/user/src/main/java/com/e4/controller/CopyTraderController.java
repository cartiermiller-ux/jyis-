package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.*;

@RestController
public class CopyTraderController {
    @GetMapping("/copyTrader/checkJoin")
    public MessageResult checkJoin(@RequestParam("traderId") Long traderId,
                                   HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            String lang = request.getParameter("lang");

            Integer hasFollow = this.copyTraderMemberService.hasFollow(userId, traderId);
            if (hasFollow > 0) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, "您已经跟随该交易员");
                } else {
                    return MessageResult.error(500, "You have already followed the trader");
                }

            }else {
                return MessageResult.success();
            }
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    @Resource
    private MemberService memberService;
    //我的跟单交易员
    @PostMapping("/myTraderList")
    public MessageResult myTraderList(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            List<CopyTraderMember> list= this.copyTraderMemberService.myFollowerList(userId);
            MessageResult result = new MessageResult();
            result.setData(list);
            return result;

        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @PostMapping("/initApplyTrader")
    public MessageResult initApplyTrader(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            Map<String, Object> map = new HashMap<>();
            CopyTrader copyTrader= this.copyTraderService.getTraderOne(userId);
            MessageResult messageResult = new MessageResult();
            if (copyTrader!=null){
                Integer status= copyTrader.getStatus();//0:待审核  1：正式交易员
                if (status==0){
                    map.put("auditStatus","AUDITING");//正在审核中
                    messageResult.setData(map);
                    return messageResult;
                }
                if (status==0){
                    map.put("auditStatus","SUCCESS");

                    messageResult.setData(map);
                    return messageResult;
                }
            }


            Config config = configService.getById(16);
            String balance = config.getValue();
            BigDecimal balanceVal = new BigDecimal(balance);

            MemberWalletFund memberWalletFund = memberWalletFundService.getMemberWalletFund(userId, "USDT");
            BigDecimal myBalance = memberWalletFund.getBalance();

            if (myBalance.doubleValue() < balanceVal.doubleValue()) {
                map.put("auditStatus","");
                map.put("enoughMoney", -1);
                map.put("levelMoney", balanceVal);
            } else {
                map.put("auditStatus","");
                map.put("enoughMoney", 1);
                map.put("levelMoney", balanceVal);
            }

            messageResult.setData(map);
            return messageResult;

        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @PostMapping("/applyTrader")
    public MessageResult applyTrader(HttpServletRequest request) {
        String lang = request.getParameter("lang");
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();

            CopyTrader tmp = this.copyTraderService.getTraderOne(userId);
            if (tmp != null) {
                if ("zh".equals(lang)) {
                    Integer status = tmp.getStatus();
                    if (status == 1) {
                        String tip = "您已经是交易员";
                        return MessageResult.error(500, tip);
                    } else {
                        String tip = "您已经申请过交易员,请勿重复申请";
                        return MessageResult.error(500, tip);
                    }
                } else {
                    Integer status = tmp.getStatus();
                    if (status == 1) {
                        String tip = "You are already a trader";
                        return MessageResult.error(500, tip);
                    } else {
                        String tip = "You have already applied to be a trader";
                        return MessageResult.error(500, tip);
                    }
                }
            }

            //查询配置 交易员申请 验资 资产必须大于多少USDT才能申请
            Config config = configService.getById(16);
            String balance = config.getValue();
            BigDecimal balanceVal = new BigDecimal(balance);

            MemberWalletFund memberWalletFund = memberWalletFundService.getMemberWalletFund(userId, "USDT");
            BigDecimal myBalance = memberWalletFund.getBalance();
            if (myBalance.doubleValue() < balanceVal.doubleValue()) {
                return MessageResult.error(500, "Insufficient Balance");
            }


            CopyTrader po = new CopyTrader();
            Member member=this.memberService.getById(userId);
            po.setStatus(0);
            po.setAccount(member.getEmail());
            po.setUid(userId);
            po.setCreateDate(new Date());
            String nickname = request.getParameter("nickname");
            if (StringUtils.isNotBlank(nickname)) {
                po.setNickname(nickname);
            }

            po.setEarningRate(0D);//30天收益率

            po.setWinRate(0D);//30天胜率

            po.setFollowersCount(0);
            po.setJoinTime(new Date().getTime());
            String coins = request.getParameter("coins");//带单币种
            if (StringUtils.isNotBlank(coins)) {
                po.setCoins(coins);
            }
            po.setFollowerLever(1);//级别：  1：初级  2：高级

            po.setTranCount(0);//交易笔数
            /**
            String traderCategory = request.getParameter("traderCategory");
            if (StringUtils.isNotBlank(traderCategory)) {
                po.setTraderCategory(Integer.parseInt(traderCategory));
            }
             **/
            po.setTraderCategory(0);

            String avatar = request.getParameter("avatar");
            if (StringUtils.isNotBlank(avatar)) {
                po.setAvatar(avatar);
            } else {
                po.setAvatar("");
            }
            String introduction = request.getParameter("introduction");//项目描述--向跟单社区介绍自己
            if (StringUtils.isNotBlank(introduction)) {
                po.setIntroduction(introduction);
            } else {
                po.setIntroduction("");
            }
            po.setPledge(balanceVal);
            po.setTotalRate(0d);

            boolean b = this.copyTraderService.save(po);
            //扣除押金
            if (b) {
                int result = memberWalletFundService.deductBalance(memberWalletFund, balanceVal);
                if (result > 0) {
                    return MessageResult.success();
                }
            }
            return MessageResult.error("error");


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @GetMapping("/getFutureTraderList")
    public MessageResult getFutureTraderList() {
        List<CopyTrader> list = this.copyTraderService.getFutureTraderList();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    //查询6个外汇交易员
    @GetMapping("/getForexTraderList")
    public MessageResult getForexTraderList() {
        List<CopyTrader> list = this.copyTraderService.getForexTraderList();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }


    @Resource
    private CopyTraderService copyTraderService;

    @Resource
    private CopyTraderMemberService copyTraderMemberService;

    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private ConfigService configService;

    //查询跟单最低金额
    @GetMapping("/initCopyTrader/param")
    public MessageResult initCopyTraderParam() {
        Config config = configService.getById(15);
        String value = config.getValue();
        Double copyTradeMinAmount = Double.valueOf(value);
        MessageResult messageResult = MessageResult.success();
        Map<String,Object> map = new HashMap<>();
        map.put("copyTradeMinAmount",copyTradeMinAmount);
        //利润分成比例
        config = configService.getById(7);
        String profit_fen = config.getValue();
        map.put("profit_fen",profit_fen);
        messageResult.setData(map);
        return messageResult;
    }

    @GetMapping("/copyTrader/join")
    public MessageResult join(@RequestParam("traderId") Long traderId,
                              @RequestParam("followerCategory") Integer followerCategory,//0:智能跟单 1：自定义跟单
                              HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            String sl = request.getParameter("sl");
            String tp = request.getParameter("tp");
            String lang = request.getParameter("lang");

            Integer hasFollow= this.copyTraderMemberService.hasFollow(userId,traderId);
            if (hasFollow>0){
                if ("zh".equals(lang)){
                    return MessageResult.error(500, "您已经跟随该交易员");
                }else {
                    return MessageResult.error(500, "You have already followed the trader");
                }

            }

            CopyTrader po = this.copyTraderService.getById(traderId);
            Long traderUid= po.getUid();


            if (followerCategory == 0) {//智能跟单
                BigDecimal allInvestAmount = new BigDecimal(request.getParameter("allInvestAmount"));//投资金额
                //检查账户余额
                MemberContractWallet memberContractWallet = memberContractWalletService.getMemberContractWallet(userId, "USDT");
                BigDecimal balance = memberContractWallet.getCoinBalance();
                Config config = configService.getById(15);
                String value = config.getValue();
                Double copyTradeMinAmount = Double.valueOf(value);
                if (balance == null || balance.doubleValue() < copyTradeMinAmount) {
                    return MessageResult.error(500, "Insufficient Balance");
                }
                if (allInvestAmount.doubleValue() < copyTradeMinAmount) {
                    return MessageResult.error(500, "Minimum investment of " + copyTradeMinAmount + " USDT");
                }
                String amountPerOrder = request.getParameter("amountPerOrder");
                CopyTraderMember copyTraderMember = new CopyTraderMember();
                copyTraderMember.setAllInvestAmount(allInvestAmount);

                copyTraderMember.setBalance(allInvestAmount);//可用本金

                copyTraderMember.setUid(userId);
                copyTraderMember.setCreateDate(new Date());
                copyTraderMember.setAmountPerOrder(new BigDecimal(amountPerOrder));
                copyTraderMember.setTraderId(traderId);
                copyTraderMember.setTraderUid(traderUid);

                if (StringUtils.isNotBlank(sl)) {
                    copyTraderMember.setSl(new BigDecimal(sl));
                } else {
                    copyTraderMember.setSl(new BigDecimal(0));
                }
                if (StringUtils.isNotBlank(tp)) {
                    copyTraderMember.setTp(new BigDecimal(tp));
                } else {
                    copyTraderMember.setTp(new BigDecimal(0));
                }


                Integer result = this.copyTraderMemberService.saveFollowers(copyTraderMember, memberContractWallet);
                if (result > 0) {
                    return MessageResult.success();
                } else {
                    return MessageResult.error(500, "Copy order failed");
                }
            } else {//自定义跟单
                String amountPerOrder = request.getParameter("amountPerOrder");

                BigDecimal allInvestAmount = new BigDecimal(request.getParameter("allInvestAmount"));//投资金额
                //检查账户余额
                MemberContractWallet memberContractWallet = memberContractWalletService.getMemberContractWallet(userId, "USDT");
                BigDecimal balance = memberContractWallet.getCoinBalance();
                Config config = configService.getById(15);
                String value = config.getValue();
                Double copyTradeMinAmount = Double.valueOf(value);
                if (balance == null || balance.doubleValue() < copyTradeMinAmount) {
                    return MessageResult.error(500, "Insufficient Balance");
                }
                if (allInvestAmount.doubleValue() < copyTradeMinAmount) {
                    return MessageResult.error(500, "Minimum investment of " + copyTradeMinAmount + " USDT");
                }
                CopyTraderMember copyTraderMember = new CopyTraderMember();
                copyTraderMember.setAllInvestAmount(allInvestAmount);
                copyTraderMember.setAmountPerOrder(new BigDecimal(amountPerOrder));
                copyTraderMember.setUid(userId);
                copyTraderMember.setCreateDate(new Date());

                copyTraderMember.setTraderId(traderId);
                copyTraderMember.setTraderUid(traderUid);

                if (StringUtils.isNotBlank(sl)) {
                    copyTraderMember.setSl(new BigDecimal(sl));
                } else {
                    copyTraderMember.setSl(new BigDecimal(0));
                }


                Integer result = this.copyTraderMemberService.saveFollowers(copyTraderMember, memberContractWallet);
                if (result > 0) {
                    return MessageResult.success();
                } else {
                    return MessageResult.error(500, "Copy order failed");
                }

            }
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }


    @GetMapping("/copyTrader/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request) {
        List<CopyTrader> list = copyTraderService.selectPage(pageNo, pageSize);


        int count = this.copyTraderService.selectCount();

        Page<CopyTrader> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;


    }
}
