package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.constant.WalletLogEnum;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.dao.WalletLogMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.WalletLog;
import com.e4.utils.DateUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberContractWalletService extends ServiceImpl<MemberContractWalletMapper, MemberContractWallet> {
    public List<MemberContractWallet> findAllByMemberId(Long uid){
         return this.baseMapper.findAllByMemberId(uid);
    }

    public MemberContractWallet findUSDTWalletByMemberId(Long memberId){
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);

        return this.baseMapper.selectOne(wrapper);
    }



    public MemberContractWallet findOne(Long id) {
        return baseMapper.selectById(id);
    }

    public MemberContractWallet findByMemberIdAndContractCoin(Long memberId, String  coinname) {
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);
        wrapper.eq("coinname",coinname);
        return this.baseMapper.selectOne(wrapper);
    }
    public MemberContractWallet saveMemberContractWallet(MemberContractWallet memberContractWallet){
         int result=baseMapper.insert(memberContractWallet);
         if (result>0){
             Long id= memberContractWallet.getId();
             memberContractWallet.setId(id);
         }
         return memberContractWallet;

    }

    public List<MemberContractWallet> findAllByMember(Long memberId) {
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);

        return this.baseMapper.selectList(wrapper);
    }


    /**
     * 增加余额
     * @param walletId
     * @param amount
     */
    public void increaseUsdtBalance(Long walletId, BigDecimal amount){
        LambdaUpdateWrapper<MemberContractWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue()>0) {
            updateWrapper.eq(MemberContractWallet::getId, walletId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` + " + amount);

            this.baseMapper.update(updateWrapper);
        }
    }

    /**
     * 减少余额
     * @param walletId
     * @param amount
     */
    public void decreaseUsdtBalance(Long walletId, BigDecimal amount) {
        LambdaUpdateWrapper<MemberContractWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue()>0) {
            updateWrapper.eq(MemberContractWallet::getId, walletId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` - " + amount);
            this.baseMapper.update(updateWrapper);
        }
    }
    @Resource
    private WalletLogMapper walletLogMapper;
    public void handleFee(Long memberId, BigDecimal fee) {

        WalletLog memberTransaction = new WalletLog();

        memberTransaction.setChangeVal(fee + "");
        memberTransaction.setUserId(memberId);
        memberTransaction.setCoin("USDT");
        memberTransaction.setBusinessType(WalletLogEnum.SWAP_OPEN_FEE);
        memberTransaction.setCreateTime(DateUtil.getCurrentDate());

        walletLogMapper.insert(memberTransaction);

        log.info("处理开仓手续费：{}, 费用：{}", memberId, fee);
    }












}
