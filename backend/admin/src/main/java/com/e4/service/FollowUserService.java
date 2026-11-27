package com.e4.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.dao.CopyTraderMemberMapper;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.CopyTraderMember;
import com.e4.utils.ContractOrderEntrustStatus;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class FollowUserService {
    @Resource
    private CopyTraderMemberMapper copyTraderMemberMapper;
    public IPage<CopyTraderMember> getFollowUserList( int pageNo, int pageSize,Long traderId) {
        IPage<CopyTraderMember> page=new Page<>(pageNo,pageSize);

        IPage iPage= copyTraderMemberMapper.followUserPage(page,traderId);
        return iPage;
    }
}
