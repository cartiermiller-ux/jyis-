package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.e4.dao.CurrencyMapper;
import com.e4.dao.MemberMapper;
import com.e4.dao.MemberWalletOptionMapper;
import com.e4.entity.MemberWalletOption;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberWalletOptionService {
    public MemberWalletOption findWalletByMemberIdV3(Long memberId){
        return memberWalletOptionDao.findUSDTWalletByMemberId(memberId);
    }

    public int deductBalance(MemberWalletOption memberWallet, BigDecimal amount) {


        LambdaUpdateWrapper<MemberWalletOption> memberWalletOptionUpdateWrapper = new LambdaUpdateWrapper<>();
        memberWalletOptionUpdateWrapper.eq(MemberWalletOption::getId, memberWallet.getId()) // 设置更新条件
                .setSql("`balance` = `balance` - " + amount);
        return memberWalletOptionDao.update(memberWalletOptionUpdateWrapper);


    }
    public int increaseBalance(long walletId, BigDecimal amount){
        LambdaUpdateWrapper<MemberWalletOption> memberWalletOptionUpdateWrapper = new LambdaUpdateWrapper<>();
        memberWalletOptionUpdateWrapper.eq(MemberWalletOption::getId, walletId) // 设置更新条件
                .setSql("`balance` = `balance` + " + amount);
        return memberWalletOptionDao.update(memberWalletOptionUpdateWrapper);
    }



    public MemberWalletOption findUSDTWalletByMemberId(Long memberId){
        return memberWalletOptionDao.findUSDTWalletByMemberId(memberId);
    }

    @Resource
    private MemberWalletOptionMapper memberWalletOptionDao;

    public List<MemberWalletOption> findAllByMemberId(Long memberId) {
        LambdaQueryWrapper<MemberWalletOption> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(MemberWalletOption::getMemberId, memberId);
        List<MemberWalletOption> list = memberWalletOptionDao.selectList(wrapper);
        return list;
    }

    @Resource
    private MemberMapper memberDao;

    @Resource
    private CurrencyMapper coinDao;
    @Resource
    private MemberTransactionService transactionService;

    private Logger logger = LoggerFactory.getLogger(MemberWalletOptionService.class);


    public MemberWalletOption save(MemberWalletOption wallet) {
        memberWalletOptionDao.insert(wallet);
        return wallet;
    }

}
