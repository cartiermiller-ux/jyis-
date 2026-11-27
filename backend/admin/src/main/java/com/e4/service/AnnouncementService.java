package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AnnouncementMapper;
import com.e4.dao.C2cOrderMapper;
import com.e4.entity.Announcement;
import com.e4.entity.C2cOrder;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementService extends ServiceImpl<AnnouncementMapper, Announcement> {
    public List<Announcement> selectPage(@Param("pageNo") Integer pageNo,
                                         @Param("pageSize") Integer pageSize,
                                         @Param("lang") String lang,//语言
                                         @Param("announcementClassification") String announcementClassification,//分类
                                         @Param("isShow") String isShow,
                                         String keyword
    ) {
        return this.baseMapper.selectPage(pageNo, pageSize, lang, announcementClassification, isShow,keyword, null);

    }

    public Integer selectCount(@Param("lang") String lang,//语言
                               @Param("announcementClassification") String announcementClassification,//分类
                               @Param("isShow") String isShow,
                               String keyword
                               ) {
        return this.baseMapper.selectCount(lang, announcementClassification, isShow,keyword);

    }
}
