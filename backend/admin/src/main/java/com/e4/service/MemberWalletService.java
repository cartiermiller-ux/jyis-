package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.e4.dao.MemberWalletMapper;
import com.e4.entity.Member;
import com.e4.entity.MemberWallet;
import com.e4.utils.HttpClientUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberWalletService {
    @Resource
    private MemberWalletMapper memberWalletMapper;
    /**
     * 根据用户查找所有钱包
     *
     * @param member
     * @return
     */
    public List<MemberWallet> findAllByMemberId(Member member) {
        return memberWalletMapper.findAllByMemberId(member.getId());
    }
    public List<MemberWallet> selectPage(Integer pageNo, Integer pageSize, String coinname, Long memberId){
        return this.memberWalletMapper.selectPage(pageNo,pageSize,coinname,memberId,null);
    }
    public Integer selectCount(@Param("coinname") String coinname,@Param("memberId") Long memberId){
        return this.memberWalletMapper.selectCount(coinname,memberId);
    }

    public BigDecimal getSpotWalletBalance(long memberId) {

        List<MemberWallet> list = this.memberWalletMapper.getSpotWalletBalance(memberId);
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
