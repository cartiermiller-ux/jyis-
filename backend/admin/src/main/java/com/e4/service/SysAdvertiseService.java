package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminAccessLogMapper;
import com.e4.dao.SysAdvertiseMapper;
import com.e4.entity.AdminAccessLog;
import com.e4.entity.SysAdvertise;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SysAdvertiseService {
    @Resource
    private SysAdvertiseMapper sysAdvertiseMapper;

    public void save(SysAdvertise sysAdvertise) {
        this.sysAdvertiseMapper.insert(sysAdvertise);
    }

    public void update(SysAdvertise sysAdvertise) {
        this.sysAdvertiseMapper.updateById(sysAdvertise);
    }



    public List<SysAdvertise> selectPage(@Param("pageNo") Integer pageNo,
                                  @Param("pageSize") Integer pageSize,
                                  @Param("lang") Integer lang,
                                  @Param("location") Integer location
    ){
        return sysAdvertiseMapper.selectPage(pageNo,pageSize,lang,location,null);

    }
    public Integer selectCount(@Param("lang") Integer lang,
                        @Param("location") Integer location
    ){
        return sysAdvertiseMapper.selectCount(lang,location);

    }
}
