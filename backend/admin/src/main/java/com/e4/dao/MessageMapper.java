package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.AdminAccessLog;
import com.e4.entity.C2cAdvertisement;
import com.e4.entity.Message;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
    int insertMessage(Message message);

    Message selectMessageById(Integer id);

    List<Message> selectMessagesByReceiverId(Integer receiverId);

    List<Message> selectMessagesBySenderId(Integer senderId);

    int updateMessageStatusToRead(Integer id);

    List<Message> selectPage(@Param("pageNo") Integer pageNo,
                                      @Param("pageSize") Integer pageSize,
                                      @Param("uid") Long uid,
                                      @Param("email") String email,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("uid") Long uid,
                        @Param("email") String email
    );
}