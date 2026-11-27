package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberLoginLogMapper;
import com.e4.entity.MemberLoginLog;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminMemberLoginLogService  extends ServiceImpl<MemberLoginLogMapper, MemberLoginLog> {
    public List<MemberLoginLog> selectPage(Integer pageNo, Integer pageSize, String email,Long useId) {
        return this.baseMapper.selectPage(pageNo,pageSize,email,useId,null);
    }
    public Integer selectCount(@Param("email") String email,Long useId) {
        return this.baseMapper.selectCount(email,useId);
    }
}
