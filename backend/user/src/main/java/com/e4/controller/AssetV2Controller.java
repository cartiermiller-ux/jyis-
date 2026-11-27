package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v2/asset")
@Slf4j
public class AssetV2Controller extends BaseController {
    //闪兑
    @RequestMapping("flashExchange")
    public MessageResult flashExchange(HttpServletRequest request){
        if (StpUtil.isLogin()) {
            Long memberId=StpUtil.getLoginIdAsLong();
            String from_field = request.getParameter("from_field");
            String to_field = request.getParameter("to_field");
            String amountStr = request.getParameter("amount");
            //
            String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=btc";
            String result = HttpClientUtil.get(url, null, null);
            log.info("币种返回=>" + result.toString());
            JSONObject jsonObject = JSONObject.parseObject(result);
            JSONObject resultCoin = jsonObject.getJSONObject("data");
            BigDecimal btcPrice = null;
            if (resultCoin != null) {
                btcPrice = resultCoin.getBigDecimal("close");
            }
            //
            String ethUrl = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=eth";
            String ethResult = HttpClientUtil.get(ethUrl, null, null);
            log.info("ETH币种返回=>" + ethResult);
            jsonObject = JSONObject.parseObject(ethResult);
            resultCoin = jsonObject.getJSONObject("data");
            BigDecimal ethPrice = null;
            if (resultCoin != null) {
                ethPrice = resultCoin.getBigDecimal("close");
            }

            MemberWalletFund btcWallet = this.memberWalletFundService.getMemberWalletFund(memberId, "BTC");
            MemberWalletFund ethWallet = this.memberWalletFundService.getMemberWalletFund(memberId,"ETH");
            MemberWalletFund usdtWallet = this.memberWalletFundService.getMemberWalletFund(memberId,"USDT");

            log.info("from_field==>"+from_field+"  amountStr==>"+amountStr+"  btcWallet余额===>"+btcWallet.getBalance());

            if ("BTC".equals(from_field)) {
                Double amount = Double.valueOf(amountStr);
                if (amount.doubleValue() > btcWallet.getBalance().doubleValue()) {
                    return MessageResult.error(502, "Insufficient BTC balance");
                }

                if ("USDT".equals(to_field)) {
                    //1.


                    Double uAmount = amount * btcPrice.doubleValue();
                    //2.
                    memberWalletFundService.deductBalance(btcWallet, new BigDecimal(amount));//减去BTC
                    memberWalletFundService.increaseBalanceV3(usdtWallet.getId(), new BigDecimal(uAmount));
                    //添加日志
                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(btcWallet.getBalance()+"");

                    BigDecimal afterBalance = btcWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");
                    fromLog.setChangeVal("-"+amount);
                    fromLog.setMemo("BTC闪兑USDT");
                    fromLog.setCoin("BTC");
                    fromLog.setEnMemo("BTC flash exchange to USDT");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(usdtWallet.getBalance()+"");

                    afterBalance = usdtWallet.getBalance().add(BigDecimal.valueOf(uAmount));
                    toLog.setAfterBalance(afterBalance+"");
                    toLog.setChangeVal(""+uAmount);
                     toLog.setCoin("USDT");
                    toLog.setMemo("BTC闪兑USDT");
                    toLog.setEnMemo("BTC flash exchange to USDT");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);



                    //
                }
                if ("ETH".equals(to_field)) {
                    //1.

                    Double uAmount = amount * btcPrice.doubleValue();
                    Double ethAmount = uAmount / ethPrice.doubleValue();
                    //2.
                    memberWalletFundService.deductBalance(btcWallet, new BigDecimal(amount));//减去BTC
                    memberWalletFundService.increaseBalanceV3(ethWallet.getId(), new BigDecimal(ethAmount));
                    //
                    //添加日志
                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(btcWallet.getBalance()+"");

                    BigDecimal afterBalance = btcWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");
                    fromLog.setChangeVal("-"+amount);
                    fromLog.setCoin("BTC");

                    fromLog.setMemo("BTC闪兑ETH");
                    fromLog.setEnMemo("BTC flash exchange to ETH");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(ethAmount+"");

                    afterBalance = ethWallet.getBalance().add(BigDecimal.valueOf(ethAmount));
                    toLog.setAfterBalance(afterBalance+"");

                    toLog.setChangeVal(""+ethAmount);
                    toLog.setCoin("ETH");

                    toLog.setMemo("BTC闪兑ETH");
                    toLog.setEnMemo("BTC flash exchange to ETH");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);
                }
            }
            //============================
            if ("ETH".equals(from_field)) {
                Double amount = Double.valueOf(amountStr);
                if (amount.doubleValue() > ethWallet.getBalance().doubleValue()) {
                    return MessageResult.error(502, "Insufficient ETH balance");
                }
                if ("USDT".equals(to_field)) {
                    //1.

                    Double uAmount = amount * ethPrice.doubleValue();
                    //2.
                    memberWalletFundService.deductBalance(ethWallet, new BigDecimal(amount));//减去ETH
                    memberWalletFundService.increaseBalanceV3(usdtWallet.getId(), new BigDecimal(uAmount));
                    //
                    //添加日志
                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(amount+"");
                    fromLog.setChangeVal("-"+amount);
                    fromLog.setCoin("ETH");

                    BigDecimal afterBalance = ethWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");

                    fromLog.setMemo("ETH闪兑USDT");
                    fromLog.setEnMemo("ETH flash exchange to USDT");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(usdtWallet+"");

                    toLog.setCoin("USDT");
                    toLog.setChangeVal(""+uAmount);

                    afterBalance = usdtWallet.getBalance().add(BigDecimal.valueOf(uAmount));
                    toLog.setAfterBalance(afterBalance+"");

                    toLog.setMemo("ETH闪兑USDT");
                    toLog.setEnMemo("ETH flash exchange to USDT");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);
                }
                if ("BTC".equals(to_field)) {
                    //1.

                    Double uAmount = amount * ethPrice.doubleValue();
                    Double btcAmount = uAmount / btcPrice.doubleValue();
                    //2.
                    memberWalletFundService.deductBalance(ethWallet, new BigDecimal(amount));//减去BTC
                    memberWalletFundService.increaseBalanceV3(btcWallet.getId(), new BigDecimal(btcAmount));
                    //
                    //添加日志
                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(amount+"");

                    BigDecimal afterBalance = ethWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");
                    fromLog.setChangeVal("-"+amount);
                    fromLog.setCoin("ETH");

                    fromLog.setMemo("ETH闪兑BTC");
                    fromLog.setEnMemo("ETH flash exchange to BTC");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(usdtWallet+"");

                    toLog.setCoin("BTC");
                    toLog.setChangeVal(""+btcAmount);

                    afterBalance = btcWallet.getBalance().add(BigDecimal.valueOf(btcAmount));
                    toLog.setAfterBalance(afterBalance+"");

                    toLog.setMemo("ETH闪兑BTC");
                    toLog.setEnMemo("ETH flash exchange to BTC");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);
                }
            }
            ///=======================
            if ("USDT".equals(from_field)) {
                Double amount = Double.valueOf(amountStr);
                if (amount.doubleValue() > usdtWallet.getBalance().doubleValue()) {
                    return MessageResult.error(502, "Insufficient USDT balance");
                }
                if ("BTC".equals(to_field)) {
                    //1.

                    Double btcAmount = amount / btcPrice.doubleValue();
                    //2.
                    memberWalletFundService.deductBalance(usdtWallet, new BigDecimal(amount));//减去USDT
                    memberWalletFundService.increaseBalanceV3(btcWallet.getId(), new BigDecimal(btcAmount));

                    //
                    //添加日志
                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(amount+"");

                    fromLog.setCoin("USDT");
                    fromLog.setChangeVal("-"+amount);

                    BigDecimal afterBalance = usdtWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");

                    fromLog.setMemo("USDT闪兑BTC");
                    fromLog.setEnMemo("USDT flash exchange to BTC");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(usdtWallet.getBalance()+"");
                    toLog.setCoin("BTC");
                    toLog.setChangeVal(""+btcAmount);

                    afterBalance = btcWallet.getBalance().add(BigDecimal.valueOf(btcAmount));
                    toLog.setAfterBalance(afterBalance+"");

                    toLog.setMemo("USDT闪兑BTC");
                    toLog.setEnMemo("USDT flash exchange to BTC");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);
                }
                if ("ETH".equals(to_field)) {
                    //1.

                    Double ethAmount = amount / ethPrice.doubleValue();

                    //2.
                    memberWalletFundService.deductBalance(usdtWallet, new BigDecimal(amount));//减去BTC
                    memberWalletFundService.increaseBalanceV3(ethWallet.getId(), new BigDecimal(ethAmount));

                    WalletLog fromLog=new WalletLog();
                    fromLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    fromLog.setCreateTime(new Date());
                    fromLog.setUserId(memberId);
                    fromLog.setBeforeBalance(usdtWallet.getBalance()+"");

                    fromLog.setCoin("USDT");
                    fromLog.setChangeVal("-"+amount);

                    BigDecimal afterBalance = usdtWallet.getBalance().subtract(BigDecimal.valueOf(amount));
                    fromLog.setAfterBalance(afterBalance+"");

                    fromLog.setMemo("USDT闪兑BTC");
                    fromLog.setEnMemo("USDT flash exchange to BTC");
                    //
                    WalletLog toLog=new WalletLog();
                    toLog.setCatid(1);////1:资金  2：现货  3：合约  4：秒合约 5：理财
                    toLog.setCreateTime(new Date());
                    toLog.setUserId(memberId);
                    toLog.setBeforeBalance(ethWallet.getBalance()+"");

                    toLog.setCoin("ETH");
                    toLog.setChangeVal(""+ethAmount);

                    afterBalance = ethWallet.getBalance().add(BigDecimal.valueOf(ethAmount));
                    toLog.setAfterBalance(afterBalance+"");

                    toLog.setMemo("USDT闪兑ETH");
                    toLog.setEnMemo("USDT flash exchange to ETH");

                    this.memberWalletFundService.saveFlashLog(fromLog, toLog);
                }
            }
            return MessageResult.success();
        }else {
            return MessageResult.error(4000, "Not Login");
        }









    }

    @Resource
    private MemberWalletService memberWalletService;

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    MemberWalletFinancialService memberWalletFinancialService;

    @Resource
    private MemberWalletOptionService memberWalletOptionService;

    @Resource
    private CurrencyService currencyService;

    //体现界面使用 查询每个币种(USDT BTC ETH)可用体现余额
    @RequestMapping("getFundWalletList")
    public MessageResult getFundWalletList(HttpServletRequest request) {
        String walletType= request.getParameter("walletType");
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();

            if ("change".equals(walletType)) {
                List<MemberWallet> list = this.memberWalletService.getSpotWalletListV3(uid);
                if (list!=null&&list.size()>0) {
                    for (MemberWallet item:list){
                        String coinname = item.getCoinname();
                        String logo= currencyService.findLogoByUnit(coinname);
                        if (StringUtils.isNotBlank(logo)) {
                            item.setLogo(logo);
                        }


                        if (!"USDT".equals(coinname)) {
                            BigDecimal close= this.getCoinPrice(coinname);
                            BigDecimal balance = item.getBalance();
                            if (balance==null){
                                balance=new BigDecimal(0);
                            }
                            if (close!=null&&close.doubleValue()>0) {
                                BigDecimal ubalance = close.multiply(balance);
                                item.setUbalance(ubalance);
                            }else {
                                item.setUbalance(new BigDecimal(0));
                            }
                            balance=balance.setScale(6,BigDecimal.ROUND_HALF_DOWN);
                            item.setBalance(balance);

                        }else {
                            BigDecimal balance = item.getBalance();
                            if (balance==null){
                                balance=new BigDecimal(0);
                            }
                            item.setUbalance(balance);
                        }


                    }
                }
                messageResult.setData(list);
                return messageResult;
            } else if ("lever".equals(walletType)) {
                List<MemberContractWallet> list = this.memberWalletService.getSwapWalletListV3(uid);
                //
                if (list!=null&&list.size()>0) {
                    for (MemberContractWallet item:list){
                        String coinname = item.getCoinname();
                        if (!"USDT".equals(coinname)) {
                            BigDecimal close= this.getCoinPrice(coinname);
                            BigDecimal balance = item.getCoinBalance();
                            if (balance==null){
                                balance=new BigDecimal(0);
                            }
                            BigDecimal ubalance= close.multiply(balance);
                            item.setUbalance(ubalance);

                            balance=balance.setScale(6,BigDecimal.ROUND_HALF_DOWN);
                            item.setCoinBalance(balance);

                        }else {
                            BigDecimal balance = item.getCoinBalance();
                            item.setUbalance(balance);
                        }


                    }
                }
                //
                messageResult.setData(list);
                return messageResult;
            } else if ("micro".equals(walletType)) {
                List<MemberWalletOption> list = this.memberWalletService.getOptionWalletListV3(uid);
                for (MemberWalletOption item:list){
                    String coinname = item.getCoinname();
                    String logo= currencyService.findLogoByUnit(coinname);
                    if (StringUtils.isNotBlank(logo)) {
                        item.setLogo(logo);
                    }
                }
                messageResult.setData(list);
                return messageResult;
            } else if ("earn".equals(walletType)) {
                List<MemberWalletFinancial> list = this.memberWalletService.getFinancialWalletListV3(uid);
                for (MemberWalletFinancial item:list){
                    String coinname = item.getCoinname();
                    String logo= currencyService.findLogoByUnit(coinname);
                    if (StringUtils.isNotBlank(logo)) {
                        item.setLogo(logo);
                    }
                }
                messageResult.setData(list);
                return messageResult;
            } else {
                List<MemberWalletFund> list = this.memberWalletService.getFundWalletList(uid);
                if (list!=null&&list.size()>0) {
                    for (MemberWalletFund item:list){
                        String coinname = item.getCoinname();
                        String logo= currencyService.findLogoByUnit(coinname);
                        if (StringUtils.isNotBlank(logo)) {
                            item.setLogo(logo);
                        }
                        if (!"USDT".equals(coinname)) {
                            BigDecimal close= this.getCoinPrice(coinname);
                            if (close==null){
                                close=BigDecimal.ZERO;
                            }
                            BigDecimal balance = item.getBalance();
                            if (balance==null){
                                balance=new BigDecimal(0);
                            }
                            BigDecimal ubalance= close.multiply(balance);
                            item.setUbalance(ubalance);

                            balance=balance.setScale(6,BigDecimal.ROUND_HALF_DOWN);
                            item.setBalance(balance);
                        }else {
                            BigDecimal balance = item.getBalance();
                            item.setUbalance(balance);
                        }


                    }
                }
                messageResult.setData(list);
                return messageResult;
            }


        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @RequestMapping("bigData")
    public MessageResult bigData() {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();

            Double fundBalance = memberWalletFundService.getFundWalletBalance(uid);


            BigDecimal spotBalance = memberWalletService.getSpotWalletBalance(uid);
            if (spotBalance != null) {
                spotBalance = spotBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
            }
            BigDecimal swapBalance = memberContractWalletService.getSwapWalletBalance(uid);
            if (swapBalance != null) {
                swapBalance = swapBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
            }
            BigDecimal financialBalance = memberWalletFinancialService.getFinancialWalletBalance(uid);
            if (financialBalance != null) {
                financialBalance = financialBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
            }

            //
            BigDecimal optionsBalance = memberWalletOptionService.getOptionsWalletBalance(uid);
            if (optionsBalance != null) {
                optionsBalance = optionsBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
            } else {
                optionsBalance = new BigDecimal(0);
            }


            Map<String, Object> data = new HashMap<>();
            data.put("fundBalance", fundBalance);
            data.put("spotBalance", spotBalance);
            data.put("swapBalance", swapBalance);
            data.put("financialBalance", financialBalance);
            data.put("optionsBalance", optionsBalance);

            MessageResult result = MessageResult.success("success");
            result.setData(data);
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private WalletTransferServiceV3 walletTransferServiceV3;

    @Resource
    private MemberContractWalletServiceV3 memberContractWalletServiceV3;

    @Resource
    private WalletLogService walletLogService;

    @RequestMapping("changev3")
    public MessageResult transWallet(
            @RequestParam(value = "currency_id") String currency_id,// 划转币种单位
            @RequestParam(value = "from_field") String from_field,// 从那个类型的钱包转出
            @RequestParam(value = "to_field") String to_field,// 转入那个类型的钱包
            @RequestParam(value = "amount") BigDecimal amount,// 划转数量
            HttpServletRequest request

    ) {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            String lang=request.getParameter("lang");

            String coinName = "USDT";
            if ("32".equals(currency_id)) {
                coinName = "BTC";
            }
            if ("35".equals(currency_id)) {
                coinName = "ETH";
            }
            if ("0".equals(currency_id)) {
                coinName=request.getParameter("currency_name");


            }


            if ("legal".equals(from_field)) {
                if ("change".equals(to_field)) { //1.资金--》现货
                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    if (memberWalletFund.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFund.getId();
                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    Long toWalletId = spotWallet.getId();
                    walletTransferServiceV3.transferFromFund2Spot(fromWalletId, toWalletId, amount);
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().subtract(amount);

                        log.setMemo("资金资产转现货资产");
                        log.setEnMemo("Conversion of capital assets to spot assets");

                        log.setMemo("" + afterBalance);
                        log.setUserId(memberId);


                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().add(amount);

                        log.setMemo("资金资产转现货资产");
                        log.setEnMemo("Conversion of capital assets to spot assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                //
                if ("lever".equals(to_field)) { //1.资金--》合约
                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    if (memberWalletFund.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFund.getId();
                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findUSDTWalletByMemberId(memberId);
                    Long toWalletId = memberContractWallet.getId();
                    walletTransferServiceV3.transferFromFund2Swap(fromWalletId, toWalletId, amount);
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().subtract(amount);

                        log.setMemo("资金资产转合约资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setMemo("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().add(amount);

                        log.setMemo("资金资产转合约资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                if ("micro".equals(to_field)) { //1.资金--》秒合约
                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    if (memberWalletFund.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFund.getId();
                    MemberWalletOption walletOption = memberWalletOptionService.findUSDTWalletByMemberId(memberId);
                    Long toWalletId = walletOption.getId();
                    walletTransferServiceV3.transferFromFund2Option(fromWalletId, toWalletId, amount);
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().subtract(amount);

                        log.setMemo("资金资产转合约资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setMemo("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + walletOption.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = walletOption.getBalance().add(amount);

                        log.setMemo("资金资产转秒合约资产");
                        log.setEnMemo("Conversion of capital assets into option assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                if ("earn".equals(to_field)) { //1.资金--》理财
                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    if (memberWalletFund.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFund.getId();
                    MemberWalletFinancial walletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    Long toWalletId = walletFinancial.getId();
                    walletTransferServiceV3.transferFromFund2Earn(fromWalletId, toWalletId, amount);
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().subtract(amount);

                        log.setMemo("资金资产转合约资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setMemo("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + walletFinancial.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = walletFinancial.getBalance().add(amount);

                        log.setMemo("资金资产转秒合约资产");
                        log.setEnMemo("Conversion of capital assets into option assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

            }

            if ("change".equals(from_field)) {
                if ("legal".equals(to_field)) { //现货-->资金
                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    if (spotWallet.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = spotWallet.getId();
                    //
                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    Long toWalletId = memberWalletFund.getId();

                    walletTransferServiceV3.transferFromSpot2Fund(fromWalletId, toWalletId, amount);
                    //
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().subtract(amount);
                        log.setAfterBalance("" + afterBalance);

                        log.setMemo("现货资产转资金资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().add(amount);

                        log.setMemo("资金资产转秒合约资产");
                        log.setEnMemo("Conversion of capital assets into option assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                //
                if ("lever".equals(to_field)) { //现货--》合约
                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    Long fromWalletId = spotWallet.getId();
                    if (spotWallet.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }

                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findUSDTWalletByMemberId(memberId);
                    Long toWalletId = memberContractWallet.getId();
                    walletTransferServiceV3.transferFromSpot2Swap(fromWalletId, toWalletId, amount);

                    //
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().subtract(amount);

                        log.setMemo("现货资产转资金资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().add(amount);

                        log.setMemo("现货资产转合约资产");
                        log.setEnMemo("Conversion of spot assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                if ("micro".equals(to_field)) { //现货--》秒合约
                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    if (spotWallet.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    MemberWalletOption memberWalletOption = memberWalletOptionService.findUSDTWalletByMemberId(memberId);
                    Long toWalletId = memberWalletOption.getId();
                    walletTransferServiceV3.transferFromSpot2Option(spotWallet.getId(), toWalletId, amount);
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().subtract(amount);

                        log.setMemo("现货资产转资金资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().add(amount);
                        log.setMemo("现货资产转秒合约资产");
                        log.setEnMemo("Spot assets converted to second contract assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                if ("earn".equals(to_field)) { //1.资金--》理财
                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    if (spotWallet.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = spotWallet.getId();
                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    Long toWalletId = memberWalletFinancial.getId();
                    walletTransferServiceV3.transferFromSpot2Earn(fromWalletId, toWalletId, amount);
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().subtract(amount);

                        log.setMemo("现货资产转资金资产");
                        log.setEnMemo("Transfer of capital assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().add(amount);
                        log.setMemo("现货资产转理财资产");
                        log.setEnMemo("Conversion of spot assets to financial assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

            }

            if ("lever".equals(from_field)) {
                if ("legal".equals(to_field)) { //合约-->资金
                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    if (memberContractWallet.getCoinBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberContractWallet.getId();

                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    Long toWalletId = memberWalletFund.getId();
                    walletTransferServiceV3.transferFromSwap2Fund(fromWalletId, toWalletId, amount);
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().subtract(amount);

                        log.setMemo("合约资产转资金资产");
                        log.setEnMemo("Contract assets converted into capital assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().add(amount);
                        log.setMemo("合约资产转资金资产");
                        log.setEnMemo("Contract assets converted into capital assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                //
                if ("change".equals(to_field)) { //合约--》现货
                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    if (memberContractWallet.getCoinBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberContractWallet.getId();

                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    Long toWalletId = spotWallet.getId();
                    walletTransferServiceV3.transferFromSwap2Spot(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().subtract(amount);

                        log.setMemo("合约资产转资金资产");
                        log.setEnMemo("Contract assets converted into capital assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal balance= spotWallet.getBalance();
                        if (balance==null){
                            balance=BigDecimal.ZERO;
                        }
                        BigDecimal afterBalance = balance.add(amount);
                        log.setMemo("合约资产转现货资产");
                        log.setEnMemo("Conversion of contract assets to spot assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                if ("micro".equals(to_field)) { //合约--》秒合约
                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    if (memberContractWallet.getCoinBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberContractWallet.getId();

                    MemberWalletOption memberWalletOption = memberWalletOptionService.findUSDTWalletByMemberId(memberId);
                    Long toWalletId = memberWalletOption.getId();
                    walletTransferServiceV3.transferFromSwap2Option(fromWalletId, toWalletId, amount);
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().subtract(amount);

                        log.setMemo("合约资产转秒合约资产");
                        log.setEnMemo("Conversion of contract assets to seconds contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().add(amount);
                        log.setMemo("合约资产转秒合约资产");
                        log.setEnMemo("Conversion of contract assets to seconds contract assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }


                }
                if ("earn".equals(to_field)) { //1.合约--》理财
                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    if (memberContractWallet.getCoinBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberContractWallet.getId();

                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    Long toWalletId = memberWalletFinancial.getId();

                    walletTransferServiceV3.transferFromSwap2Earn(fromWalletId, toWalletId, amount);

                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().subtract(amount);

                        log.setMemo("合约资产转理财资产");
                        log.setEnMemo("Conversion of contract assets to financial assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().add(amount);
                        log.setMemo("合约资产转理财资产");
                        log.setEnMemo("Conversion of contract assets to financial assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

            }

            if ("micro".equals(from_field)) {
                if ("legal".equals(to_field)) { //秒合约-->资金
                    MemberWalletOption memberWalletOption = memberWalletOptionService.findWalletByMemberIdV3(memberId, coinName);
                    if (memberWalletOption.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletOption.getId();

                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    Long toWalletId = memberWalletFund.getId();
                    walletTransferServiceV3.transferFromOption2Fund(fromWalletId, toWalletId, amount);
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().subtract(amount);

                        log.setMemo("秒合约资产转资金资产");
                        log.setEnMemo("Conversion of contract assets to financial assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().add(amount);
                        log.setMemo("秒合约资产转资金资产");
                        log.setEnMemo("Conversion of contract assets to financial assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

                if ("change".equals(to_field)) { //秒合约--》现货
                    MemberWalletOption memberWalletOption = memberWalletOptionService.findWalletByMemberIdV3(memberId, coinName);
                    if (memberWalletOption.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletOption.getId();

                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    Long toWalletId = spotWallet.getId();
                    walletTransferServiceV3.transferFromOption2Spot(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().subtract(amount);

                        log.setMemo("秒合约资产转现货资产");
                        log.setEnMemo("Second contract asset to spot asset conversion");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(2);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().add(amount);
                        log.setMemo("秒合约资产转现货资产");
                        log.setEnMemo("Second contract asset to spot asset conversion");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                //
                if ("lever".equals(to_field)) { //秒合约--》现货
                    MemberWalletOption memberWalletOption = memberWalletOptionService.findWalletByMemberIdV3(memberId, coinName);
                    if (memberWalletOption.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletOption.getId();

                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    Long toWalletId = memberContractWallet.getId();
                    walletTransferServiceV3.transferFromOption2Swap(fromWalletId, toWalletId, amount);
                    //
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().subtract(amount);

                        log.setMemo("秒合约资产转合约资产");
                        log.setEnMemo("Conversion of second contract assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().add(amount);
                        log.setMemo("秒合约资产转合约资产");
                        log.setEnMemo("Conversion of second contract assets to contract assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

                if ("earn".equals(to_field)) { //1.秒合约--》理财
                    MemberWalletOption memberWalletOption = memberWalletOptionService.findWalletByMemberIdV3(memberId, coinName);
                    if (memberWalletOption.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletOption.getId();

                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    Long toWalletId = memberWalletFinancial.getId();

                    walletTransferServiceV3.transferFromOption2Earn(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().subtract(amount);

                        log.setMemo("秒合约资产转理财资产");
                        log.setEnMemo("Conversion of second contract assets to financial assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().add(amount);
                        log.setMemo("秒合约资产转理财资产");
                        log.setEnMemo("Conversion of second contract assets to financial assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

            }

            if ("earn".equals(from_field)) {
                if ("legal".equals(to_field)) { //理财-->资金
                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    if (memberWalletFinancial.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFinancial.getId();

                    MemberWalletFund memberWalletFund = memberWalletFundService.findByCoinNameAndMemberId(memberId, coinName);
                    Long toWalletId = memberWalletFund.getId();
                    walletTransferServiceV3.transferFromEarn2Fund(fromWalletId, toWalletId, amount);
                    //

                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().subtract(amount);

                        log.setMemo("理财资产转资金资产");
                        log.setEnMemo("Conversion of financial assets to capital assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFund.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFund.getBalance().add(amount);
                        log.setMemo("理财资产转资金资产");
                        log.setEnMemo("Conversion of financial assets to capital assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }

                }

                if ("change".equals(to_field)) { //理财--》现货
                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    if (memberWalletFinancial.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFinancial.getId();

                    MemberWallet spotWallet = memberWalletService.findOneByCoinNameAndMemberId(coinName, memberId);
                    Long toWalletId = spotWallet.getId();
                    walletTransferServiceV3.transferFromEarn2Spot(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().subtract(amount);

                        log.setMemo("理财资产转现货资产");
                        log.setEnMemo("Conversion of financial assets to spot assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(1);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + spotWallet.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = spotWallet.getBalance().add(amount);
                        log.setMemo("理财资产转现货资产");
                        log.setEnMemo("Conversion of financial assets to spot assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }
                //
                if ("lever".equals(to_field)) { //理财--》合约
                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    if (memberWalletFinancial.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFinancial.getId();

                    MemberContractWallet memberContractWallet = memberContractWalletServiceV3.findWalletByMemberIdV3(memberId, coinName);
                    Long toWalletId = memberContractWallet.getId();
                    walletTransferServiceV3.transferFromEarn2Swap(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().subtract(amount);

                        log.setMemo("理财资产转合约资产");
                        log.setEnMemo("Conversion of financial assets to contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(3);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberContractWallet.getCoinBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberContractWallet.getCoinBalance().add(amount);
                        log.setMemo("理财资产转合约资产");
                        log.setEnMemo("Conversion of financial assets to contract assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

                if ("micro".equals(to_field)) { //理财->秒合约
                    MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId(coinName, memberId);
                    if (memberWalletFinancial.getBalance().doubleValue() < amount.doubleValue()) {
                        return MessageResult.error("Insufficient Balance");
                    }
                    Long fromWalletId = memberWalletFinancial.getId();

                    MemberWalletOption memberWalletOption = memberWalletOptionService.findWalletByMemberIdV3(memberId, coinName);
                    Long toWalletId = memberWalletOption.getId();

                    walletTransferServiceV3.transferFromEarn2Option(fromWalletId, toWalletId, amount);

                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(5);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletFinancial.getBalance());
                        log.setChangeVal("-" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletFinancial.getBalance().subtract(amount);

                        log.setMemo("理财资产转秒合约资产");
                        log.setEnMemo("Conversion of financial assets to second contract assets");

                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                    //
                    {
                        WalletLog log = new WalletLog();
                        log.setCatid(4);//1:资金  2：现货  3：合约  4：秒合约 5：理财
                        log.setBeforeBalance("" + memberWalletOption.getBalance());
                        log.setChangeVal("" + amount);
                        log.setCreateTime(new Date());
                        BigDecimal afterBalance = memberWalletOption.getBalance().add(amount);
                        log.setMemo("理财资产转秒合约资产");
                        log.setEnMemo("Conversion of financial assets to second contract assets");
                        log.setAfterBalance("" + afterBalance);
                        log.setUserId(memberId);

                        walletLogService.save(log);
                    }
                }

            }

            return MessageResult.success();


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

}
