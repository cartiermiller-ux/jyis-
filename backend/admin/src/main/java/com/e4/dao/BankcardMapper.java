package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Bankcard;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface BankcardMapper extends BaseMapper<Bankcard> {
    @Select("select *  from bankcard  where user_id = #{uid}  limit 0,1")
    Bankcard getBankcardByUid(@Param("uid") Long  uid);
}
