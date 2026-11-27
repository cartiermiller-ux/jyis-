package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Member;
import com.e4.entity.Message;
import com.e4.service.MemberService;
import com.e4.service.MessageService;
import com.e4.utils.MessageResult;
import com.e4.vo.MsgVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/message")
public class AdminMessageController {
    @Resource
    private MessageService messageService;

    @Resource
    private MemberService memberService;

    @PostMapping("delMessage")
    public MessageResult  delMessage(@RequestParam("id")Long id){

        this.messageService.del(id);

        return MessageResult.success();
    }

    @PostMapping("saveMessage")
    public MessageResult saveMessage(@RequestBody MsgVO vo) {
        Integer broadcast = vo.getBroadcast();//广播
        String title = vo.getTitle();
        String content = vo.getContent();
        if (broadcast == 1) {
            List<Member> list = memberService.findAll();
            if (list != null && list.size() > 0) {
                for (Member member : list) {
                    Message message = new Message();
                    message.setIsRead(false);
                    message.setReceiverId(member.getId());
                    message.setTitle(title);
                    message.setContent(content);
                    message.setSendTime(new Date());
                    String email=member.getEmail();
                    message.setEmail(email);
                    messageService.sendMessage(message);
                }

            }
        } else {
            Long receiverId=vo.getReceiverId();
            if(receiverId!=null&&receiverId>0){
                Member member= this.memberService.findOne(receiverId);
                Message message = new Message();
                message.setIsRead(false);
                message.setReceiverId(receiverId);
                message.setTitle(title);
                message.setContent(content);
                message.setSendTime(new Date());
                String email=member.getEmail();
                message.setEmail(email);
                messageService.sendMessage(message);
            }
            Long receiverId2=vo.getReceiverId2();
            if(receiverId2!=null&&receiverId2>0){
                Member member= this.memberService.findOne(receiverId2);
                Message message = new Message();
                message.setIsRead(false);
                message.setReceiverId(receiverId);
                message.setTitle(title);
                message.setContent(content);
                message.setSendTime(new Date());
                String email=member.getEmail();
                message.setEmail(email);
                messageService.sendMessage(message);
            }
            Long receiverId3=vo.getReceiverId3();
            if(receiverId3!=null&&receiverId3>0){
                Member member= this.memberService.findOne(receiverId3);
                Message message = new Message();
                message.setIsRead(false);
                message.setReceiverId(receiverId);
                message.setTitle(title);
                message.setContent(content);
                message.setSendTime(new Date());
                String email=member.getEmail();
                message.setEmail(email);
                messageService.sendMessage(message);
            }
            Long receiverId4=vo.getReceiverId4();
            if(receiverId4!=null&&receiverId4>0){
                Member member= this.memberService.findOne(receiverId4);
                Message message = new Message();
                message.setIsRead(false);
                message.setReceiverId(receiverId);
                message.setTitle(title);
                message.setContent(content);
                message.setSendTime(new Date());
                String email=member.getEmail();
                message.setEmail(email);
                messageService.sendMessage(message);
            }
            Long receiverId5=vo.getReceiverId4();
            if(receiverId5!=null&&receiverId5>0){
                Member member= this.memberService.findOne(receiverId5);
                Message message = new Message();
                message.setIsRead(false);
                message.setReceiverId(receiverId);
                message.setTitle(title);
                message.setContent(content);
                message.setSendTime(new Date());
                String email=member.getEmail();
                message.setEmail(email);
                messageService.sendMessage(message);
            }

        }
        return MessageResult.success();
    }

    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              @RequestParam(value = "uid", required = false) Long uid,
                              @RequestParam(value = "email", required = false) String email,
                              HttpServletRequest request) {


        List<Message> list = messageService.selectPage(pageNo, pageSize, uid, email);


        int count = this.messageService.selectCount(uid, email);

        Page<Message> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }


}
