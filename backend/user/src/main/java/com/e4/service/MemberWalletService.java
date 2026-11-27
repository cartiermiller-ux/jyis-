package com.e4.service;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.*;
import com.e4.entity.*;
import com.e4.utils.HttpClientUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class MemberWalletService extends ServiceImpl<MemberWalletMapper, MemberWallet> {
    public List<MemberWallet> getSpotWalletAssetsList(@Param("memberId") Long memberId,String targetCoin){
        List<MemberWallet> list = baseMapper.getSpotWalletAssetsList(memberId,targetCoin);
        return list;
    }


    public MemberWallet findOneByCoinNameAndMemberId(String coinName, long memberId) {
        return this.baseMapper.findOneByCoinNameAndMemberId(memberId,coinName);
    }

    public List<MemberWallet> getSpotWalletListV3(@Param("memberId") Long memberId){
        List<MemberWallet> list = baseMapper.getSpotWalletListV3(memberId);
        return list;
    }

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    public List<MemberContractWallet> getSwapWalletListV3(@Param("memberId") Long memberId){
        List<MemberContractWallet> list = memberContractWalletMapper.getSwapWalletListV3(memberId);
        return list;
    }

    @Resource
    private MemberWalletOptionMapper memberWalletOptionMapper;

    public List<MemberWalletOption> getOptionWalletListV3(@Param("memberId") Long memberId){
        List<MemberWalletOption> list = memberWalletOptionMapper.getOptionWalletListV3(memberId);
        return list;
    }

    @Resource
    private MemberWalletFinancialMapper memberWalletFinancialMapper;

    public List<MemberWalletFinancial> getFinancialWalletListV3(@Param("memberId") Long memberId){
        List<MemberWalletFinancial> list = memberWalletFinancialMapper.getFinancialWalletListV3(memberId);
        return list;
    }

    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;

    public List<MemberWalletFund> getFundWalletList(long memberId) {
        List<MemberWalletFund> list = memberWalletFundMapper.findAllByMemberIdAndCoinname(memberId);
        for(MemberWalletFund item : list){
            BigDecimal balance=item.getBalance();
            balance=balance.setScale(6,BigDecimal.ROUND_DOWN);
            item.setBalance(balance);
        }
        return list;

    }




    public BigDecimal getSpotWalletBalance(long memberId) {

        List<MemberWallet> list = this.baseMapper.getSpotWalletBalance(memberId);
        BigDecimal all = new BigDecimal(0);

        if (list != null && list.size() > 0) {
            for (MemberWallet vo : list) {
                BigDecimal balance = vo.getBalance();
                BigDecimal frozenBalance = vo.getFrozenBalance();
                String _coin = vo.getCoinname();
                //获取折合多少USDT
                String coin = _coin.toString();
                coin = coin.toLowerCase();
                log.info("币种V2024==>" + coin);
                if ("usdt".equals(coin)){
                    all = all.add(balance);
                }else {
                    try {
                        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + coin;
                        String result = HttpClientUtil.get(url, null, null);
                        log.info("币种返回=>" + result.toString());
                        JSONObject jsonObject = JSONObject.parseObject(result);
                        JSONObject resultCoin = jsonObject.getJSONObject("data");
                        if (resultCoin != null) {
                            BigDecimal close = resultCoin.getBigDecimal("close");
                            BigDecimal a = balance.multiply(close);
                            //BigDecimal b = frozenBalance.multiply(close);
                            all = all.add(a);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }


            }
        }
        return all;
    }
}
