package com.e4.dao;

import com.e4.entity.MicroSeconds;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MicroSecondsMapper extends BaseMapper<MicroSeconds> {
    @Select("select * from  micro_seconds")
   List<MicroSeconds>  findAll();
}
