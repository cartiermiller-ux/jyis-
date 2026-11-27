package com.e4.service;

import com.e4.entity.MemberApplication;
import com.e4.dao.MemberApplicationMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service
public class MemberApplicationService extends ServiceImpl<MemberApplicationMapper, MemberApplication> {

    public MemberApplication  getMemberApplicationByMemberId(Long memberId){
          return baseMapper.getMemberApplicationByMemberId(memberId);
    }
    public int queryByIdCard(@Param("idCard") String idCard){
        return baseMapper.queryByIdCard(idCard);
    }
}
