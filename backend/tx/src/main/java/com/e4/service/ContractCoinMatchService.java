package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.e4.constant.WalletLogEnum;
import com.e4.dao.AppConfigMapper;
import com.e4.dao.WalletLogMapper;
import com.e4.entity.*;
import com.e4.utils.ContractOrderDirection;
import com.e4.utils.ContractOrderEntrustStatus;
import com.e4.utils.DateUtil;
import com.e4.utils.HttpClientUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Currency;

@Slf4j
@Service
public class ContractCoinMatchService {
    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private CoinService coinService;

    @Resource
    private AppConfigMapper appConfigMapper;

    @Resource
    private ContractOrderEntrustService contractOrderEntrustService;

    /**
     * 成交平仓委托
     *
     * @param order
     */
    public void dealCloseOrder(ContractOrderEntrust order) {
        System.out.println("成交平仓委托==>2024-08-15");
        AppConfig appConfig = appConfigMapper.selectById(14L);
        String val = appConfig.getValue();

        BigDecimal closeFee = new BigDecimal(0);
        if (StringUtils.isNoneBlank(val)) {
            closeFee = new BigDecimal(appConfig.getValue());
        }
        closeFee = closeFee.multiply(order.getPrincipalAmount());//平仓手续费


        MemberContractWallet memberContractWallet = memberContractWalletService.findUSDTWalletByMemberId(order.getMemberId());
        // 计算滑点成交价（市价下单时用此价格）
        String currency_name = order.getCoinSymbol();
        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + currency_name.toLowerCase();
        String result = HttpClientUtil.get(url, null, null);
        log.info("币种返回=>" + result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin = jsonObject.getJSONObject("data");
        BigDecimal currentPrice = null;//下单时价格
        if (resultCoin != null) {
            currentPrice = resultCoin.getBigDecimal("close");
        }
        //

        //Coin _contractCoin = this.coinService.findByUnit(order.getCoinSymbol());
        /**
         if (order.getDirection() == ContractOrderDirection.BUY) { // 买入平空，滑点计算，更低价格
         if (_contractCoin.getSpreadType() == 1) { // 滑点类型：百分比
         dealPrice = currentPrice.add(currentPrice.multiply(_contractCoin.getSpread())); // 已当前价成交（或滑点价成交）
         } else { // 滑点类型：固定额
         dealPrice = currentPrice.add(_contractCoin.getSpread());
         }
         } else { // 卖出，滑点计算，做空，更低价格成交
         if (_contractCoin.getSpreadType() == 1) { // 滑点类型：百分比
         dealPrice = currentPrice.subtract(currentPrice.multiply(_contractCoin.getSpread())); // 已当前价成交（或滑点价成交）
         } else { // 滑点类型：固定额
         dealPrice = currentPrice.subtract(_contractCoin.getSpread());
         }
         }
         **/

        if (order.getDirection() == ContractOrderDirection.BUY) { // 买
            // 平空 - 空仓收益计算方法：（1 - 当前价格 / 开仓均价）* （可用仓位 + 冻结仓位） * 合约面值
            // 计算盈亏

            BigDecimal a=currentPrice.divide(order.getOpenPrice(), 8, BigDecimal.ROUND_DOWN);

            BigDecimal pL = a.subtract(BigDecimal.ONE)
                    .multiply(order.getPrincipalAmount()).multiply(new BigDecimal(order.getLeverage()));

            //BigDecimal pL = currentPrice.subtract(order.getOpenPrice()).divide(order.getPrincipalAmount()).multiply(new BigDecimal(order.getLeverage()));
            //未实现盈亏 = 合约数量 × 合约乘数 × (标记价格 - 开仓价格) × 方向因子



            // 计算保证金该扣除多少(平仓数量 / 总持仓 * 保证金总量)
            BigDecimal principalAmount = order.getPrincipalAmount();
            // 计算平仓手续费

            System.out.println("平仓手续费==>" + closeFee);

            // 扣除用户空仓持仓冻结和相应的保证金
            //memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount);
            // 增加用户余额 退还合约金额-手续费到用户U本位 USDT账户
            memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount.add(pL).subtract(closeFee));
            // 平台增加平仓手续费
            //contractCoinService.increaseTotalCloseFee(contractCoin.getId(), closeFee);
            // 统一处理手续费
            handleFee(memberContractWallet.getMemberId(), closeFee);
            // 委托单设置状态
            order.setStatus(ContractOrderEntrustStatus.ENTRUST_CLOSE);
            order.setCloseStatus(1);//设置订单已经平仓
            order.setTradedVolume(order.getVolume());
            order.setTradedPrice(order.getOpenFee());
            order.setProfitAndLoss(pL);

            contractOrderEntrustService.updateById(order);

            // 更新合约交易对平台盈亏 / 更新用户账户盈亏
            if (pL.compareTo(BigDecimal.ZERO) > 0) {
                //memberContractWalletService.increaseUsdtProfit(memberContractWallet.getId(), pL);
                //contractCoinService.increaseTotalLoss(contractCoin.getId(), pL); // 用户赚钱，则平台亏损
            }
            if (pL.compareTo(BigDecimal.ZERO) < 0) {
                //memberContractWalletService.increaseUsdtLoss(memberContractWallet.getId(), BigDecimal.ZERO.subtract(pL));
                //contractCoinService.increaseTotalProfit(_contractCoin.getId(), BigDecimal.ZERO.subtract(pL)); // 用户亏损，则平台盈利
            }

            // 统一处理用户盈亏
            handlePl(memberContractWallet.getMemberId(), pL);

        } else { // 卖出平多
            // 平多 - 多仓收益计算方法：（当前价格 / 开仓均价 - 1）* 订单金额(U)*杠杆倍数
            BigDecimal openPrice = order.getOpenPrice();
            BigDecimal principalAmount = order.getPrincipalAmount();



//            BigDecimal pL = openPrice.divide(openPrice, 8, BigDecimal.ROUND_DOWN).subtract(BigDecimal.ONE)
//                    .multiply(principalAmount).multiply(new BigDecimal(order.getLeverage()));

            BigDecimal a=openPrice.divide(currentPrice, 8, BigDecimal.ROUND_DOWN);

            BigDecimal pL = a.subtract(BigDecimal.ONE)
                    .multiply(order.getPrincipalAmount()).multiply(new BigDecimal(order.getLeverage()));



            // 计算盈亏


            // 计算保证金该扣除多少(平仓数量 / 总持仓 * 保证金总量)

            // 计算平仓手续费


            // 增加用户余额
            memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount.add(pL).subtract(closeFee));

            // 平台增加平仓手续费
            //contractCoinService.increaseTotalCloseFee(contractCoin.getId(), closeFee);
            // 统一处理手续费
            handleFee(memberContractWallet.getMemberId(), closeFee);

//            if(memberContractWallet.getUsdtShareNumber().compareTo(order.getShareNumber()) != 0) {
//                memberContractWalletService.updateShareNumber(memberContractWallet.getId(), order.getShareNumber());
//            }

            // 委托单设置状态
            order.setCloseStatus(1);//已平仓
            order.setStatus(ContractOrderEntrustStatus.ENTRUST_CLOSE);
            order.setTradedVolume(order.getVolume());
            order.setTradedPrice(order.getOpenFee());
            order.setProfitAndLoss(pL);

            contractOrderEntrustService.updateById(order);

            // 更新用户账户盈亏
            if (pL.compareTo(BigDecimal.ZERO) > 0) {
                //memberContractWalletService.increaseUsdtProfit(memberContractWallet.getId(), pL);
                //contractCoinService.increaseTotalLoss(contractCoin.getId(), pL); // 用户赚钱，则平台亏损
            }
            if (pL.compareTo(BigDecimal.ZERO) < 0) {
                //memberContractWalletService.increaseUsdtLoss(memberContractWallet.getId(), BigDecimal.ZERO.subtract(pL));
                //contractCoinService.increaseTotalProfit(contractCoin.getId(), BigDecimal.ZERO.subtract(pL)); // 用户亏损，则平台盈利
            }

            // 统一处理用户盈亏
            handlePl(memberContractWallet.getMemberId(), pL);
        }

    }

    public void handleFee(Long memberId, BigDecimal fee) {
        log.info("处理手续费，用户：{}, 手续费：{}", memberId, fee);
    }
    @Resource
    private WalletLogMapper walletLogMapper;

    /**
     * 处理盈亏
     */
    public void handlePl(Long memberId, BigDecimal pL) {

        WalletLog memberTransaction = new WalletLog();

        memberTransaction.setChangeVal(pL + "");
        memberTransaction.setUserId(memberId);
        memberTransaction.setCoin("USDT");
        memberTransaction.setBusinessType(pL.compareTo(BigDecimal.ZERO) > 0 ? WalletLogEnum.CONTRACT_PROFIT : WalletLogEnum.CONTRACT_LOSS);
        memberTransaction.setCreateTime(DateUtil.getCurrentDate());

        walletLogMapper.insert(memberTransaction);

        log.info("处理盈亏，用户：{}, 实际盈亏：{}", memberId, pL);
    }
}
