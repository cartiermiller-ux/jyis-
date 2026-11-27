package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.entity.Announcement;
import com.e4.dao.AnnouncementMapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.entity.Forex;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnnouncementService extends ServiceImpl<AnnouncementMapper, Announcement> {

    public List<Announcement> page(Integer pageNo,Integer pageSize,String lang,String catId){
        LambdaQueryWrapper<Announcement> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Announcement::getIsShow,true);
        wrapper.eq(Announcement::getLang,lang);
        try {
            if (StringUtils.isNotBlank(catId)) {
                wrapper.eq(Announcement::getAnnouncementClassification, Integer.valueOf(catId));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

         wrapper.orderByAsc(Announcement::getCreateTime);

        return this.baseMapper.selectList(wrapper);
    }
}
