package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.e4.dao.MessageMapper;
import com.e4.entity.Message;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MessageService {
    @Resource
    private MessageMapper messageMapper;

    public int del(Long id) {
        return this.messageMapper.deleteById(id);
    }

    public List<Message> selectPage(@Param("pageNo") Integer pageNo,
                             @Param("pageSize") Integer pageSize,
                             @Param("uid") Long uid,
                             @Param("email") String email
    ){
        return messageMapper.selectPage(pageNo,pageSize,uid,email,null);

    }
    public Integer selectCount(@Param("uid") Long uid,
                        @Param("email") String email
    ){
        return messageMapper.selectCount(uid,email);
    }






    public int sendMessage(Message message) {
        message.setSendTime(new Date());
        message.setIsRead(false);
        return messageMapper.insert(message);
    }


    public Message getMessageById(Integer id) {
        return messageMapper.selectMessageById(id);
    }


    public List<Message> getReceivedMessages(Integer receiverId) {
        return messageMapper.selectMessagesByReceiverId(receiverId);
    }


    public List<Message> getSentMessages(Integer senderId) {
        return messageMapper.selectMessagesBySenderId(senderId);
    }


    public int markMessageAsRead(Integer id) {
        return messageMapper.updateMessageStatusToRead(id);
    }
}
