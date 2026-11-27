package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AppConfigMapper;

import com.e4.entity.AppConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class AdminAppConfigService extends ServiceImpl<AppConfigMapper, AppConfig> {
    public List<AppConfig> withdrawSetPage() {
        LambdaQueryWrapper<AppConfig> queryWrapper = Wrappers.<AppConfig>lambdaQuery();
        List<Long> idList = Arrays.asList(3L,6L,61L,71L);
        queryWrapper.in(AppConfig::getId, idList);
        return baseMapper.selectList(queryWrapper);
    }



    public List<AppConfig> selectPage(Integer pageNo, Integer pageSize, String remark) {
        return this.baseMapper.selectPage(pageNo, pageSize, remark, null);
    }

    public Integer selectCount(String remark) {
        return this.baseMapper.selectCount(remark);
    }


    public int updateAppConfig(Long id, String value) {
        UpdateWrapper<AppConfig> updateMemberWrapper = Wrappers.update();
        updateMemberWrapper.set("value", value);
        updateMemberWrapper.eq("id", id);

        return this.baseMapper.update(updateMemberWrapper);
    }
}
