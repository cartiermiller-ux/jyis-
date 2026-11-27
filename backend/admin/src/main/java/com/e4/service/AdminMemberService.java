package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.constant.WalletLogEnum;
import com.e4.dao.*;
import com.e4.entity.*;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminMemberService extends ServiceImpl<MemberMapper, Member> {
    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;
    @Resource
    private MemberWalletMapper memberWalletMapper;

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    @Resource
    private MemberWalletFinancialMapper mapper;

    @Resource
    private MemberWalletOptionMapper walletOptionMapper;

    @Transactional
    public boolean updateOptionBalance(Long entityId, BigDecimal amount) {
        MemberWalletOption walletOption = this.walletOptionMapper.selectById(entityId);

        Member member = this.baseMapper.selectById(walletOption.getMemberId());
        LambdaUpdateWrapper<MemberWalletOption> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
            updateWrapper.eq(MemberWalletOption::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
        }
        if (amount.doubleValue() < 0) {
            BigDecimal tmp = new BigDecimal(0).subtract(amount);
            updateWrapper.eq(MemberWalletOption::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` - " + tmp);
        }

        BigDecimal beforeVal = member.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(member.getId());
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.ADMIN_RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.ADMIN_WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USD");

        walletLogMapper.insert(log);

        return walletOptionMapper.update(updateWrapper) > 0; // 执行更新
    }

    @Transactional
    public boolean updateFinanceBalance(Long entityId, BigDecimal amount) {
        MemberWalletFinancial memberContractWallet = this.mapper.selectById(entityId);

        Member member = this.baseMapper.selectById(memberContractWallet.getMemberId());
        LambdaUpdateWrapper<MemberWalletFinancial> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
            updateWrapper.eq(MemberWalletFinancial::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
        }
        if (amount.doubleValue() < 0) {
            BigDecimal tmp = new BigDecimal(0).subtract(amount);
            updateWrapper.eq(MemberWalletFinancial::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` - " + tmp);
        }

        BigDecimal beforeVal = member.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(member.getId());
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.ADMIN_RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.ADMIN_WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USD");

        walletLogMapper.insert(log);

        return mapper.update(updateWrapper) > 0; // 执行更新
    }

    @Transactional
    public boolean updateSwapBalance(Long entityId, BigDecimal amount) {
        MemberContractWallet memberContractWallet = this.memberContractWalletMapper.selectById(entityId);

        Member member = this.baseMapper.selectById(memberContractWallet.getMemberId());
        LambdaUpdateWrapper<MemberContractWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
            updateWrapper.eq(MemberContractWallet::getId, entityId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` + " + amount);
        }
        if (amount.doubleValue() < 0) {
            BigDecimal tmp = new BigDecimal(0).subtract(amount);
            updateWrapper.eq(MemberContractWallet::getId, entityId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` - " + tmp);
        }

        BigDecimal beforeVal = member.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(member.getId());
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.ADMIN_RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.ADMIN_WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USD");

        walletLogMapper.insert(log);

        return memberContractWalletMapper.update(updateWrapper) > 0; // 执行更新
    }


    @Transactional
    public boolean updateFundBalance(Long entityId, BigDecimal amount) {
        MemberWalletFund memberWalletFund = this.memberWalletFundMapper.selectById(entityId);
        Member member = this.baseMapper.selectById(memberWalletFund.getMemberId());
        LambdaUpdateWrapper<MemberWalletFund> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
            updateWrapper.eq(MemberWalletFund::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
        }
        if (amount.doubleValue() < 0) {
            BigDecimal tmp = new BigDecimal(0).subtract(amount);
            updateWrapper.eq(MemberWalletFund::getId, entityId) // 设置更新条件
                    .setSql("`balance` = `balance` - " + tmp);
        }

        BigDecimal beforeVal = member.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(member.getId());
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.ADMIN_RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.ADMIN_WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USD");

        walletLogMapper.insert(log);


        return memberWalletFundMapper.update(updateWrapper) > 0; // 执行更新
    }
    @Transactional
    public boolean updateSpotBalance(Long walletId, BigDecimal amount) {
        MemberWallet memberWallet = this.memberWalletMapper.selectById(walletId);
        Member member = this.baseMapper.selectById(memberWallet.getMemberId());

        LambdaUpdateWrapper<MemberWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
            updateWrapper.eq(MemberWallet::getId, walletId) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
        }
        if (amount.doubleValue() < 0) {
            BigDecimal tmp = new BigDecimal(0).subtract(amount);
            updateWrapper.eq(MemberWallet::getId, walletId) // 设置更新条件
                    .setSql("`balance` = `balance` - " + tmp);
        }

        BigDecimal beforeVal = memberWallet.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(member.getId());
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.ADMIN_RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.ADMIN_WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USD");

        walletLogMapper.insert(log);


        return memberWalletMapper.update(updateWrapper) > 0; // 执行更新
    }

    public Member findOne(Long uid) {
        return this.baseMapper.selectById(uid);
    }

    public int setC2CMerchant(Long uid) {
        LambdaUpdateWrapper<Member> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Member::getC2cMerchant, 1);
        return this.baseMapper.update(wrapper);
    }

    public int setFututeTrader(Long uid) {
        LambdaUpdateWrapper<Member> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Member::getFutureTrader, 1);
        return this.baseMapper.update(wrapper);
    }

    public int setForexTrader(Long uid) {
        LambdaUpdateWrapper<Member> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Member::getForexTrader, 1);
        return this.baseMapper.update(wrapper);
    }

    public List<Member> selectPage(Integer pageNo, Integer pageSize, String email,String memberType) {
        return this.baseMapper.selectPage(pageNo, pageSize, email,memberType, null);
    }

    public Integer selectCount(@Param("email") String email,String memberType) {
        return this.baseMapper.selectCount(email,memberType);
    }


//    public List<Member> selectPage(int pageNo, int pageSize,String email) {
//          Page<Member> page = new Page<>(pageNo, pageSize);
//          QueryWrapper<Member> queryWrapper = new QueryWrapper<>(); // 可选，添加查询条件
//          if (StringUtils.isNotBlank(email)) {
//              queryWrapper.apply("email LIKE {0}", "%" + email + "%"); // email LIKE '%@example.com%'
//          }
//
//          this.baseMapper.selectPage(page, queryWrapper);
//          return page.getRecords();
//      }


    @Resource
    private WalletLogMapper walletLogMapper;

    @Transactional
    public boolean updateBalance(Long memberId, BigDecimal amount) {
        Integer  result =0;
        Member member = this.baseMapper.selectById(memberId);
        MemberWalletFund memberWalletFund = this.memberWalletFundMapper.findByCoinAndMemberId("USDT", memberId);

        LambdaUpdateWrapper<MemberWalletFund> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue() > 0) {
//            updateWrapper.eq(MemberWalletFund::getMemberId, memberId).eq(MemberWalletFund::getCoinname,"USDT")
//                    .setSql("`balance` = `balance` + " + amount);
//            result = memberWalletFundMapper.update(updateWrapper);
            //
            result= memberWalletFundMapper.increaseBalance(memberWalletFund.getId(),amount);
        }
        if (amount.doubleValue() < 0) {
//            BigDecimal tmp = new BigDecimal(0).subtract(amount);
//            updateWrapper.eq(MemberWalletFund::getMemberId, memberId).eq(MemberWalletFund::getCoinname,"USDT")
//                    .setSql("`balance` = `balance` - " + tmp);
//            result = memberWalletFundMapper.update(updateWrapper);

            result= memberWalletFundMapper.subtractBalanceV3(memberWalletFund.getId(),amount);
        }

        BigDecimal beforeVal = memberWalletFund.getBalance();
        if (beforeVal == null) {
            beforeVal = new BigDecimal(0);
        }
        WalletLog log = new WalletLog();
        log.setBeforeBalance(beforeVal + "");
        BigDecimal afterVal = beforeVal.add(amount);
        log.setAfterBalance(afterVal + "");

        log.setChangeVal(amount + "");
        log.setUserId(memberId);
        log.setCreateTime(new Date());
        if (amount.doubleValue() > 0) {
            log.setBusinessType(WalletLogEnum.RECHARGE);
        } else {
            log.setBusinessType(WalletLogEnum.WITHDRAW);
        }
        log.setAccount(member.getEmail());
        log.setCoin("USDT");

        if (amount.doubleValue() > 0) {
            log.setMemo("后台充币");
            log.setEnMemo("Deposit coins");
        }else {
            log.setMemo("后台下分");
            log.setEnMemo("Withdraw coins");
        }

        walletLogMapper.insert(log);

        return result>0;

    }


}

