package com.e4.service;

import com.e4.dao.MemberContractWalletMapper;
import com.e4.entity.MemberContractWallet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MemberContractWalletServiceV3 {
    public MemberContractWallet findUSDTWalletByMemberId(Long memberId){
        return memberContractWalletDao.findUSDTWalletByMemberId(memberId);
    }
    public MemberContractWallet findWalletByMemberIdV3(Long memberId,String coinname){
        return memberContractWalletDao.findWalletByMemberIdV3(memberId,coinname);
    }
    @Autowired
    private MemberContractWalletMapper memberContractWalletDao;
}
