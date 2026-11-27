package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Announcement;
import com.e4.entity.C2cOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AnnouncementMapper extends BaseMapper<Announcement> {
    List<Announcement> selectPage(@Param("pageNo") Integer pageNo,
                                  @Param("pageSize") Integer pageSize,
                                  @Param("lang") String lang,//语言
                                  @Param("announcementClassification") String announcementClassification,//分类
                                  @Param("isShow") String isShow,
                                  @Param("keyword") String keyword,


                                  @Param("ew") LambdaQueryWrapper queryWrapper
    );

    Integer selectCount(@Param("lang") String lang,//语言
                        @Param("announcementClassification") String announcementClassification,//分类
                        @Param("isShow") String isShow,
                        @Param("keyword") String keyword);
}
