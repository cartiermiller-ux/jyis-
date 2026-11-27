package com.e4.service;

import com.e4.entity.Banner;
import com.e4.dao.BannerMapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BannerService extends ServiceImpl<BannerMapper, Banner> {
    public List<Banner> findList(@Param("lang") String lang){
        return this.baseMapper.findList(lang);
    }
}
