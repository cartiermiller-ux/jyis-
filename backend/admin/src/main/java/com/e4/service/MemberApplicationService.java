package com.e4.service;

import com.e4.dao.MemberMapper;
import com.e4.entity.Member;
import com.e4.entity.MemberApplication;
import com.e4.dao.MemberApplicationMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.entity.MemberWalletFund;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class MemberApplicationService extends ServiceImpl<MemberApplicationMapper, MemberApplication> {
    @Resource
    private MemberMapper memberMapper;

    public MemberApplication  getMemberApplicationByMemberId(Long memberId){
        return baseMapper.getMemberApplicationByMemberId(memberId);
    }
    public int queryByIdCard(@Param("idCard") String idCard){
        return baseMapper.queryByIdCard(idCard);
    }

    public List<MemberApplication> selectPage(Integer pageNo, Integer pageSize, String account, Long memberId,String cardNo){
        return this.baseMapper.selectPage(pageNo,pageSize,account,memberId,cardNo,null);
    }
    public Integer selectCount(@Param("account") String account, @Param("memberId") Long memberId, String cardNo){
        return this.baseMapper.selectCount(account,memberId,cardNo);
    }

    @Transactional(rollbackFor = Exception.class)
    public void auditPass(MemberApplication application) {
        Member member = this.memberMapper.selectById(application.getMemberId());
        member.setMemberLevel(1);// 实名会员
        member.setRealName(application.getRealName());// 添加会员真实姓名
        member.setIdNumber(application.getIdCard());// 会员身份证号码
        member.setRealNameStatus(1);// 会员状态修改已认证
        member.setApplicationTime(new Date());
        memberMapper.updateById(member);
        application.setAuditStatus(2);//审核成功
        // 审核通过给奖励
//        if(needRealName==1){
//            if(member.getInviterId() != null) {
//                Member member1 = memberDao.findOne(member.getInviterId());
//                promotion(member1, member);
//            }
//        }
        // 实名奖励
        // 被邀请者本身的奖励
//        RewardPromotionSetting rewardPromotionSetting = rewardPromotionSettingService.findByType(PromotionRewardType.REGISTER);
//        if (rewardPromotionSetting != null) {
//            BigDecimal amount1 = JSONObject.parseObject(rewardPromotionSetting.getInfo()).getBigDecimal("one");
//            MemberWallet memberWallet = memberWalletService.findByCoinAndMember(rewardPromotionSetting.getCoin(), member);
//            memberWallet.setBalance(BigDecimalUtils.add(memberWallet.getBalance(), amount1));
//            memberWalletService.save(memberWallet);
//            RewardRecord rewardRecord = new RewardRecord();
//            rewardRecord.setAmount(amount1);
//            rewardRecord.setCoin(rewardPromotionSetting.getCoin());
//            rewardRecord.setMember(member);
//            rewardRecord.setRemark(rewardPromotionSetting.getType().getCnName());
//            rewardRecord.setType(RewardRecordType.PROMOTION);
//            rewardRecordService.save(rewardRecord);
//            MemberTransaction memberTransactionMember = new MemberTransaction();
//            memberTransactionMember.setFee(BigDecimal.ZERO);
//            memberTransactionMember.setAmount(amount1);
//            memberTransactionMember.setSymbol(rewardPromotionSetting.getCoin().getUnit());
//            memberTransactionMember.setType(TransactionType.PROMOTION_AWARD);
//            memberTransactionMember.setMemberId(member.getId());
//            memberTransactionMember.setRealFee("0");
//            memberTransactionMember.setDiscountFee("0");
//            memberTransactionMember.setCreateTime(new Date());
//            memberTransactionService.save(memberTransactionMember);
//
//            // 发送通知
//            try {
//                //smsProvider.sendCustomMessage(member.getMobilePhone(), "恭喜！您的" + amount1.setScale(2, BigDecimal.ROUND_HALF_DOWN) + "BZB注册实名奖励已到账，邀请好友可享更多奖励哦！" );
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
        baseMapper.updateById(application);
    }
}
