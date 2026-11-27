package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.IEO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface IEOMapper  extends BaseMapper<IEO> {
    @Select(value = "select sum(buy_count)  from ieo_order as u where u.shengou_id = #{activityId}")
    Double getParticipateOrderCount(@Param("activityId") Long activityId);
}
