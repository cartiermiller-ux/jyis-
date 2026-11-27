package com.e4.service;

import com.e4.dao.MemberWalletOptionMapper;
import com.e4.dao.SecondOrdersMapper;
import com.e4.entity.MemberWalletOption;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class UserService {
    @Resource
    private MemberWalletOptionMapper memberWalletOptionMapper;

    @Resource
    private SecondOrdersMapper ordersMapper;


    public MemberWalletOption findUSDTByMemberId(Long uid) {
        return memberWalletOptionMapper.findUSDTWalletByMemberId(uid,"USDT");
    }

    public int increaseBalance(long walletId, BigDecimal amount){
        return memberWalletOptionMapper.increaseBalanceV3(walletId,amount);
    }


    public void updateOrder(Long memberId, Long orderId, Integer  profitResult, BigDecimal factProfits, Long updatedAt,BigDecimal endPrice){
        log.info("更新订单信息==>orderId"+orderId+"  profitResult==>"+profitResult+"  factProfits==>"+factProfits+" updatedAt="+updatedAt);
        this.ordersMapper.updateOrder(orderId,profitResult,factProfits,updatedAt,endPrice);


        //Coin coin = coinDao.findByUnit("USDT");
        //添加账变日志
        //MemberWallet wallet= memberWalletDao.findByCoinAndMemberId(coin,memberId);
        //MemberWalletOption wallet = memberWalletOptionDao.findUSDTWalletByMemberId(memberId);

        MemberWalletOption userBalance=memberWalletOptionMapper.findUSDTWalletByMemberId(memberId,"USDT");

        //memberWalletDao.findByCoinAndMemberId(coin, memberId);

        BigDecimal before = userBalance.getBalance();
        if (before==null){
            before=new BigDecimal(0);
        }
        BigDecimal after = before.add(factProfits);

        /**
        WalletLog log = new WalletLog();

        Member member=this.memberDao.findOne(memberId);

        String account=member.getAddress();
        logger.info("account****==>"+account);
        if (StringUtils.isNotEmpty(account)) {
            log.setAccount(account);
        }
        if (before!=null) {
            String str=before.toString();
            log.setBeforeBalance(str);
        }

        logger.info("before==>"+before);
        if (after!=null) {
            String str=after.toString();
            log.setAfterBalance(str);
            logger.info("after==>" + after);
        }
        log.setUserId(memberId);

        log.setBusinessType(WalletLogEnum.MICROSECOND_PROFIT);//秒合约盈亏
        logger.info("订单类型==>"+WalletLogEnum.MICROSECOND_PROFIT);
        log.setMemo(WalletLogEnum.MICROSECOND_PROFIT);
        log.setEnMemo("Deposit coins");

        BigDecimal change = factProfits;
        logger.info("change==>"+change);
        if (change!=null) {
            String str=change.toString();
            log.setChangeVal(str);
        }


        Date createTime = new Date();
        log.setCreateTime(createTime);

        String orderNo = GeneratorUtil.getOrderId("M");

        log.setOrderNo(orderNo);

        this.walletLogDao.save(log);
         **/


        //
    }
}
