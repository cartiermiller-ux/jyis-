package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.PositionMapper;
import com.e4.entity.Position;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminPositionService extends ServiceImpl<PositionMapper, Position> {
    public List<Position> selectPage(Integer pageNo, Integer pageSize, String login,String winLose) {
        return this.baseMapper.selectPage(pageNo, pageSize, login,winLose, null);
    }

    public Integer selectCount(String login,String winLose) {
        return this.baseMapper.selectCount(login,winLose);
    }
}
