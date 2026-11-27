package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.MemberWalletFund;
import com.e4.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class AdminMemberWalletFundService extends ServiceImpl<MemberWalletFundMapper, MemberWalletFund> {
    public MemberWalletFund getMemberWalletFund(Long memberId, String currencyName){
        LambdaQueryWrapper<MemberWalletFund> wrapper = new LambdaQueryWrapper<>();
        //支持链式写法
        wrapper.eq(MemberWalletFund::getMemberId, memberId).eq(MemberWalletFund::getCoinname,currencyName);
        List<MemberWalletFund> memberWalletFundList = baseMapper.selectList(wrapper);
        return memberWalletFundList.get(0);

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
                            all = all + val.doubleValue();
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            }

        }
        return all;
    }

    public void increaseBalance(Long walletId,BigDecimal amount){
        baseMapper.increaseBalance(walletId,amount);
    }

    public List<MemberWalletFund> selectPage(Integer pageNo, Integer pageSize, String coinname, Long memberId){
        return this.baseMapper.selectPage(pageNo,pageSize,coinname,memberId,null);
    }
    public Integer selectCount(@Param("coinname") String coinname, @Param("memberId") Long memberId){
        return this.baseMapper.selectCount(coinname,memberId);
    }
}
