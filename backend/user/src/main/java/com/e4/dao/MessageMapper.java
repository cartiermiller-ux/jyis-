package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Message;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MessageMapper  extends BaseMapper<Message> {
    @Select("select  *   from   messages  where  receiver_id = #{userId} or receiver_id is null  or receiver_id =0 ")
    List<Message> selectMessageByUserId(Long userId);
}
