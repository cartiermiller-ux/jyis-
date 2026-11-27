package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.constant.AuditStatus;
import com.e4.constant.RealNameStatus;
import com.e4.entity.Member;
import com.e4.entity.MemberApplication;
import com.e4.service.LocaleMessageSourceService;
import com.e4.service.MemberApplicationService;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * 用户中心认证
 *
 *
 *
 */
@RestController
@RequestMapping("/approve")
public class ApproveController {
    @Resource
    private MemberService memberService;

    @Resource
    private MemberApplicationService memberApplicationService;
    @Resource
    private LocaleMessageSourceService msService;

    /**
     * 实名认证
     *
     * @param realName
     * @param idCard
     * @param user
     * @return
     */
    @RequestMapping("/real/name")
    @Transactional(rollbackFor = Exception.class)
    public MessageResult realApprove(@RequestParam("realName") String realName, @RequestParam("idCard") String idCard, @RequestParam("idCardFront") String idCardFront,
                                     @RequestParam("idCardBack") String idCardBack, @RequestParam("handHeldIdCard") String handHeldIdCard) {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
//        hasText(realName, msService.getMessage("MISSING_REAL_NAME"));
//        hasText(idCard, msService.getMessage("MISSING_ID_CARD"));
//        hasText(idCardFront, msService.getMessage("MISSING_ID_CARD_FRONT"));
//        hasText(idCardBack, msService.getMessage("MISSING_ID_CARD_BACK"));
            //hasText(handHeldIdCard, msService.getMessage("MISSING_ID_CARD_HAND"));
            Member member = memberService.findOne(uid);
            //  if ("China".equals(member.getCountry().getEnName())) {
            //       isTrue(ValidateUtil.isChineseName(realName), msService.getMessage("REAL_NAME_ILLEGAL"));
            //       isTrue(IdcardValidator.isValidate18Idcard(idCard), msService.getMessage("ID_CARD_ILLEGAL"));
            //    }
            //isTrue(member.getRealNameStatus() == RealNameStatus.NOT_CERTIFIED, msService.getMessage("REPEAT_REAL_NAME_REQUEST"));
            int count = memberApplicationService.queryByIdCard(idCard);
            if (count > 0) {
                return MessageResult.error(msService.getMessage("ONLY_AUTHENTICATE_ONCE"));
            }
            MemberApplication memberApplication = this.memberApplicationService.getMemberApplicationByMemberId(uid);
            if (memberApplication == null) {
                memberApplication = new MemberApplication();
            }
            memberApplication.setMemberId(uid);
            memberApplication.setAuditStatus(AuditStatus.AUDIT_ING);
            memberApplication.setRealName(realName);
            memberApplication.setIdCard(idCard);
            memberApplication.setAccount(member.getEmail());
            memberApplication.setIdentityCardImgFront(idCardFront);
            memberApplication.setIdentityCardImgInHand(handHeldIdCard);
            memberApplication.setIdentityCardImgReverse(idCardBack);
            memberApplication.setCreateTime(new Date());
            memberApplicationService.save(memberApplication);
            member.setRealNameStatus(RealNameStatus.AUDITING);
            memberApplication.setRejectReason("");
            return MessageResult.success(msService.getMessage("REAL_APPLY_SUCCESS"));
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }



    /**
     * 查询实名认证情况
     *
     * @param user
     * @return
     */
    @PostMapping("/real/detail")
    @Transactional(rollbackFor = Exception.class)
    public MessageResult realNameApproveDetail() {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            //Member member = memberService.findOne(uid);
            MemberApplication memberApplication= memberApplicationService.getMemberApplicationByMemberId(uid);
            MessageResult result = MessageResult.success();
            result.setData(memberApplication);
            return result;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
