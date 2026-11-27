package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberWalletFinancialMapper;
import com.e4.dao.MemberWalletOptionMapper;
import com.e4.entity.MemberWalletFinancial;
import com.e4.entity.MemberWalletOption;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberWalletOptionService extends ServiceImpl<MemberWalletOptionMapper, MemberWalletOption> {

    public List<MemberWalletOption> selectPage(Integer pageNo, Integer pageSize, String coinname, Long memberId){
        return this.baseMapper.selectPage(pageNo,pageSize,coinname,memberId,null);
    }
    public Integer selectCount(@Param("coinname") String coinname, @Param("memberId") Long memberId){
        return this.baseMapper.selectCount(coinname,memberId);
    }

    public BigDecimal getOptionsWalletBalance(long memberId) {
        MemberWalletOption wallet = baseMapper.findUSDTWalletByMemberId(memberId,"USDT");
        BigDecimal all = new BigDecimal(0);

        BigDecimal balance = wallet.getBalance();
        if (balance != null && balance.doubleValue() > 0) {
            String coinName = wallet.getCoinname();
            coinName = coinName.toLowerCase();

            if ("usdt".equals(coinName)) {
                all = all.add(balance);
            }


        }

        return all;
    }
}
