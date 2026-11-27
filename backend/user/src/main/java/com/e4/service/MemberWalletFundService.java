package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.constant.WalletLogEnum;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.dao.WalletLogMapper;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WalletLog;
import com.e4.utils.HttpClientUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class MemberWalletFundService extends ServiceImpl<MemberWalletFundMapper, MemberWalletFund> {
    @Resource
    private WalletLogMapper walletLogMapper;
    public void saveFlashLog(WalletLog fromLog, WalletLog toLog) {
        fromLog.setBusinessType(WalletLogEnum.FLASH_EXCHANGE);
        walletLogMapper.insert(fromLog);

        toLog.setBusinessType(WalletLogEnum.FLASH_EXCHANGE);
        walletLogMapper.insert(toLog);
    }

    public int increaseBalanceV3(long walletId,BigDecimal amount){
        return this.baseMapper.increaseBalanceV3(walletId,amount);
    }

    public int deductBalance(MemberWalletFund memberWallet, BigDecimal amount) {
        return baseMapper.subtractBalanceV3(memberWallet.getId(), amount);
    }

    public MemberWalletFund getMemberWalletFund(Long memberId, String currencyName){
        return this.baseMapper.findByCoinNameAndMemberId(memberId,currencyName);

//        LambdaQueryWrapper<MemberWalletFund> wrapper = new LambdaQueryWrapper<>();
//        //支持链式写法
//        wrapper.eq(MemberWalletFund::getMemberId, memberId).eq(MemberWalletFund::getCoinname,currencyName);
//        List<MemberWalletFund> memberWalletFundList = baseMapper.selectList(wrapper);
//        return memberWalletFundList.get(0);

    }
    public Double getFundWalletBalance(long memberId) {
        List<MemberWalletFund> wallets = baseMapper.findAllByMemberIdAndCoinname(memberId);
        Double all = 0D;
        for (MemberWalletFund wallet : wallets) {
            BigDecimal balance = wallet.getBalance();
            BigDecimal _frozenBalance = wallet.getFrozenBalance();
            if (balance != null && balance.doubleValue() > 0) {
                String coinName = wallet.getCoinname();
                coinName = coinName.toLowerCase();
                if ("usdt".equals(coinName)){
                    all = all + balance.doubleValue();
                }else {
                    try {
                        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + coinName;
                        String result = HttpClientUtil.get(url, null, null);
                        if (StringUtils.isNotBlank(result)) {
                            System.out.println("币种返回=>" + result.toString());
                            try {
                                JSONObject jsonObject = JSONObject.parseObject(result);
                                JSONObject resultCoin = jsonObject.getJSONObject("data");
                                if (resultCoin != null) {
                                    BigDecimal close = resultCoin.getBigDecimal("close");
                                    System.out.println(coinName + "最新价格==>" + close);
                                    BigDecimal val = close.multiply(balance);
                                    all = all + val.doubleValue();
                                }
                            }catch (Exception e){
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            }

        }
        return all;
    }

    public MemberWalletFund findByCoinNameAndMemberId(long memberId,String coinName) {

        return baseMapper.findByCoinNameAndMemberId(memberId,coinName);
    }
}
