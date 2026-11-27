package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MessageMapper;
import com.e4.entity.Message;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MessageService extends ServiceImpl<MessageMapper, Message> {
    public List<Message> selectMessageByUserId(@Param("userId") Long userId){
       return this.baseMapper.selectMessageByUserId(userId);
    }
}
