package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberWalletFinancialMapper;
import com.e4.entity.MemberWalletFinancial;
import com.e4.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberWalletFinancialService extends ServiceImpl<MemberWalletFinancialMapper, MemberWalletFinancial> {
    public BigDecimal getFinancialWalletBalance(long memberId) {
        List<MemberWalletFinancial> wallets = baseMapper.findAllByMemberIdAndCoinname(memberId);
        BigDecimal all = new BigDecimal(0);
        for (MemberWalletFinancial wallet : wallets) {
            BigDecimal balance = wallet.getBalance();
            BigDecimal _frozenBalance = wallet.getFrozenBalance();
            if (balance != null && balance.doubleValue() > 0) {
                String coinName = wallet.getCoinname();
                coinName = coinName.toLowerCase();
                if ("usdt".equals(coinName)){
                    //all = all + balance.doubleValue();
                    all = all.add(balance);
                }
                if ("btc".equals(coinName) || "eth".equals(coinName)) {
                    try {
                        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + coinName;
                        String result = HttpClientUtil.get(url, null, null);
                        System.out.println("币种返回=>" + result.toString());
                        JSONObject jsonObject = JSONObject.parseObject(result);
                        JSONObject resultCoin = jsonObject.getJSONObject("data");
                        if (resultCoin != null) {
                            BigDecimal close = resultCoin.getBigDecimal("close");
                            System.out.println(coinName + "最新价格==>" + close);
                            BigDecimal val = close.multiply(balance);
                            //all = all + val.doubleValue();
                            all = all.add(val);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            }

        }
        return all;
    }

    public MemberWalletFinancial findByCoinUnitAndMemberId(String coinUnit, Long memberId){
        return baseMapper.findByCoinUnitAndMemberId(coinUnit, memberId);
    }
    public int deductBalance(MemberWalletFinancial memberWallet, BigDecimal amount) {
        return baseMapper.subtractBalanceV3(memberWallet.getId(), amount);
    }
    //
    public List<MemberWalletFinancial> selectPage(Integer pageNo, Integer pageSize, String coinname, Long memberId){
        return this.baseMapper.selectPage(pageNo,pageSize,coinname,memberId,null);
    }
    public Integer selectCount(@Param("coinname") String coinname, @Param("memberId") Long memberId){
        return this.baseMapper.selectCount(coinname,memberId);
    }
}
