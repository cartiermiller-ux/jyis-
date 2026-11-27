package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.constant.WithdrawStatus;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.dao.MemberWalletMapper;
import com.e4.dao.WithdrawRecordMapper;
import com.e4.entity.MemberWallet;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WithdrawRecord;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class WithdrawRecordService extends ServiceImpl<WithdrawRecordMapper, WithdrawRecord> {
    @Resource
    private WithdrawRecordMapper withdrawRecordMapper;
    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;

    public WithdrawRecord insert(WithdrawRecord withdrawApply) {
        int i= baseMapper.insert(withdrawApply);
        if (i>0){
            return withdrawApply;
        }
        return withdrawApply;
    }
    public List<WithdrawRecord> findAll(Long userId) {
        LambdaQueryWrapper<WithdrawRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WithdrawRecord::getMemberId,userId);

        return baseMapper.selectList(wrapper);
    }

    public List<WithdrawRecord> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String account,
                                           @Param("memberId") Long memberId,@Param("orderNo") String orderNo){
        return baseMapper.selectPage(pageNo,pageSize,account,memberId,orderNo,null);
    }
    public Integer selectCount(@Param("account") String account,@Param("memberId") Long memberId,@Param("orderNo") String orderNo){
        return baseMapper.selectCount(account,memberId,orderNo);
    }

    /**
     * 修改 根据withdrawApply.id[]修改withdrawApply的WithdrawStatus
     *
     * @param ids    withdrawApply.id[]
     * @param status WithdrawStatus
     */
    @Transactional(rollbackFor = Exception.class)
    public void audit(Long id,int status) {
        WithdrawRecord withdrawRecord;

            //20	4.70000000	0	2020-02-27 17:47:37		0.30000000	0	28	0	5.00000000			GalaxyChain
            withdrawRecord = withdrawRecordMapper.selectById(id);
            //确认提现申请存在
            //notNull(withdrawRecord, "不存在");
            //确认订单状态是审核中
            //isTrue(withdrawRecord.getStatus() == PROCESSING, "id为" + id + "不是审核状态的提现");
            //确认提现类型不是自动提现
            //isTrue(withdrawRecord.getIsAuto() == IS_FALSE, "id为" + id + "不是人工审核提现");
            //审核
            if (2==status) {
                //审核不通过
                MemberWalletFund wallet = memberWalletFundMapper.findByCoinAndMemberId(withdrawRecord.getCoinName(), withdrawRecord.getMemberId());
                //notNull(wallet, "wallet null!");
                wallet.setBalance(wallet.getBalance().add(withdrawRecord.getTotalAmount()));
                wallet.setFrozenBalance(wallet.getFrozenBalance().subtract(withdrawRecord.getTotalAmount()));
                memberWalletFundMapper.updateById(wallet);
            }
            withdrawRecord.setStatus(status);
            withdrawRecord.setDealTime(new Date());
            withdrawRecordMapper.updateById(withdrawRecord);

    }
}
