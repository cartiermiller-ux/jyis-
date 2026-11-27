package com.e4.service;

import com.e4.dao.*;
import com.e4.entity.WalletLog;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
public class WalletTransferServiceV3 {
    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;

    @Resource
    private MemberWalletMapper memberWalletMapper;

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    @Resource
    private MemberWalletOptionMapper memberWalletOptionMapper;

    @Resource
    private MemberWalletFinancialMapper memberWalletFinancialMapper;

    @Resource
    private WalletLogMapper walletLogMapper;


    //资金--》现货
    @Transactional
    public void transferFromFund2Spot(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFundMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletMapper.increaseBalanceV3(toWalletId,amount);
        //

        //
    }

    //资金--》合约
    @Transactional
    public void transferFromFund2Swap(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFundMapper.subtractBalanceV3(fromWalletId,amount);
        memberContractWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    //资金--》秒合约
    @Transactional
    public void transferFromFund2Option(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFundMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletOptionMapper.increaseBalanceV3(toWalletId,amount);
    }
    //资金--》理财
    @Transactional
    public void transferFromFund2Earn(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFundMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFinancialMapper.increaseBalanceV3(toWalletId,amount);
    }
    /// ///////////
    @Transactional
    public void transferFromEarn2Option(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFinancialMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletOptionMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromEarn2Swap(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFinancialMapper.subtractBalanceV3(fromWalletId,amount);
        memberContractWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromEarn2Spot(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFinancialMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromEarn2Fund(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletFinancialMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFundMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromOption2Earn(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletOptionMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFinancialMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromOption2Swap(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletOptionMapper.subtractBalanceV3(fromWalletId,amount);
        memberContractWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromOption2Spot(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletOptionMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromOption2Fund(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletOptionMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFundMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromSwap2Earn(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberContractWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFinancialMapper.increaseBalanceV3(toWalletId,amount);
    }

    @Transactional
    public void transferFromSwap2Option(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberContractWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletOptionMapper.increaseBalanceV3(toWalletId,amount);
    }

    @Transactional
    public void transferFromSwap2Spot(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberContractWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletMapper.increaseBalanceV3(toWalletId,amount);
    }

    @Transactional
    public void transferFromSwap2Fund(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberContractWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFundMapper.increaseBalanceV3(toWalletId,amount);
    }

    //现货-->资金账户
    @Transactional
    public void transferFromSpot2Fund(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFundMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromSpot2Swap(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberContractWalletMapper.increaseBalanceV3(toWalletId,amount);
    }
    @Transactional
    public void transferFromSpot2Option(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletOptionMapper.increaseBalanceV3(toWalletId,amount);
    }

    @Transactional
    public void transferFromSpot2Earn(Long fromWalletId, Long toWalletId, BigDecimal amount){
        memberWalletMapper.subtractBalanceV3(fromWalletId,amount);
        memberWalletFinancialMapper.increaseBalanceV3(toWalletId,amount);
    }


}
