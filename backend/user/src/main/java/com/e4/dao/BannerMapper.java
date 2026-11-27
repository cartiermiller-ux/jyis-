package com.e4.dao;

import com.e4.entity.Banner;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BannerMapper extends BaseMapper<Banner> {
    @Select("select *  from  banner  where  1=1 ")
    List<Banner> findList(@Param("lang") String lang);
}
