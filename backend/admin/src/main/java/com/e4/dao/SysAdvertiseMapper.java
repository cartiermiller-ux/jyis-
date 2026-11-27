package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cAdvertisement;
import com.e4.entity.Coin;
import com.e4.entity.SysAdvertise;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SysAdvertiseMapper extends BaseMapper<SysAdvertise> {
    @Select("select max(s.sort) from SysAdvertise s")
    int findMaxSort();
    //获得所有广告并通过sort排序,筛选条件 状态：上线，广告位置和sort
    @Select(value = "SELECT * FROM sys_advertise s WHERE s.sort>=:sort AND s.status=0 AND s.location= #{cate} ORDER BY sort ASC ")
    List<SysAdvertise> querySysAdvertise(@Param("sort") int sort,@Param("cate") int cate);


    @Select(value = "SELECT * FROM sys_advertise s WHERE lang = #{lang} AND s.status=0 AND s.sys_advertise_location=0  ORDER BY sort ASC  limit 0,6")
    List<SysAdvertise> findSysAdvertiseByLang(@Param("lang") String lang);


    List<SysAdvertise> selectPage(@Param("pageNo") Integer pageNo,
                                      @Param("pageSize") Integer pageSize,
                                      @Param("lang") Integer lang,
                                      @Param("location") Integer location,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("lang") Integer lang,
                        @Param("location") Integer location
    );

}
