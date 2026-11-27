package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.MemberApplication;
import com.e4.entity.MemberContractWallet;
import com.e4.service.MemberApplicationService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @description 实名审核单
 * @date 2019/12/26 15:05
 */
@RestController
@RequestMapping("member/member-application")
public class MemberApplicationController {
    //会员MemberApplication认证通过审核
    @PatchMapping("{id}/pass")
    public MessageResult pass(@PathVariable("id") Long id) {
        //校验
        MemberApplication application = memberApplicationService.getById(id);
        //notNull(application, "validate id!");
        //业务
        memberApplicationService.auditPass(application);
        // 发送通知
//        try {
//			smsProvider.sendCustomMessage(application.getMember().getMobilePhone(), "恭喜！您提交的实名认证申请已通过审核！");
//		} catch (Exception e) {
//			return error(e.getMessage());
//		}
        //返回
        return MessageResult.success();
    }


    @Resource
    private MemberApplicationService memberApplicationService;
    //所有会员MemberApplication认证信息
    @PostMapping("page-query")
    public MessageResult all(@RequestParam("pageNo") int pageNo,
                             @RequestParam("pageSize") int pageSize, HttpServletRequest request) {
        String uid=request.getParameter("uid");
        Long memberId=0L;
        if (StringUtils.isNotBlank(uid)) {
            memberId=Long.parseLong(uid);
        }

        String account=request.getParameter("account");
        if (StringUtils.isBlank(account)) {
            account=null;
        }
        String cardNo=request.getParameter("cardNo");
        if (StringUtils.isBlank(cardNo)) {
            cardNo=null;
        }

        List<MemberApplication> list = memberApplicationService.selectPage(pageNo,pageSize,account,memberId,cardNo);



        int count = this.memberApplicationService.selectCount(account,memberId,cardNo);

        Page<MemberApplication> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count %10 == 0 ? count/10 :count/10+1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }
}
