package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.e4.constant.WalletLogEnum;
import com.e4.dao.*;
import com.e4.entity.*;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class LockMiningService{
    public void earlyRedemptionOrder(LockMiningOrder order, Double fakuan){
        //1.修改订单状态
        this.lockMiningOrderDao.updateByStatus(2,order.getId());
        //2.退款本金+利息
        Long memberId=order.getMemberId();
        MemberWalletFinancial wallet = walletService.findByCoinUnitAndMemberId("USDT", memberId);
        BigDecimal amount= order.getMoney();
        BigDecimal interest= order.getInterest();
        if (interest==null){
            interest=new BigDecimal(0);
        }
        amount= amount.add(interest);
        BigDecimal change= amount.subtract(new BigDecimal(fakuan));
        memberWalletFinancialDao.increaseBalanceV3(wallet.getId(),change);

        Member member=this.memberDao.selectById(memberId);

        String account=member.getAddress();

        //3.添加日志
        WalletLog log = new WalletLog();
        //
        BigDecimal before = wallet.getBalance();
        if (before==null){
            before=new BigDecimal(0);
        }
        BigDecimal after = before.add(change);
        //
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


        logger.info("change==>"+change);
        if (change!=null) {
            String str=change.toString();
            log.setChangeVal(str);
        }


        Date createTime = new Date();
        log.setCreateTime(createTime);

        String orderNo = GeneratorUtil.getOrderId("F");

        log.setOrderNo(orderNo);

        this.walletLogDao.insert(log);

    }
    private Logger logger = LoggerFactory.getLogger(LockMiningService.class);

    @Resource
    private MemberWalletFinancialMapper memberWalletFinancialDao;
    @Resource
    private WalletLogMapper walletLogDao;

    @Transactional
    public void settlementOrder(LockMiningOrder order){
          //1.修改订单状态
        this.lockMiningOrderDao.updateByStatus(2,order.getId());
        //2.退款本金+利息
        Long memberId=order.getMemberId();
        MemberWalletFinancial wallet = walletService.findByCoinUnitAndMemberId("USDT", memberId);
        BigDecimal amount= order.getMoney();
        BigDecimal interest= order.getInterest();
        if (interest==null){
            interest=new BigDecimal(0);
        }
        amount= amount.add(interest);
        memberWalletFinancialDao.increaseBalanceV3(wallet.getId(),amount);

        Member member=this.memberDao.selectById(memberId);

        String account=member.getAddress();

        //3.添加日志
        WalletLog log = new WalletLog();
        //
        BigDecimal before = wallet.getBalance();
        if (before==null){
            before=new BigDecimal(0);
        }
        BigDecimal after = before.add(amount);
        //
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

        BigDecimal change = amount;
        logger.info("change==>"+change);
        if (change!=null) {
            String str=change.toString();
            log.setChangeVal(str);
        }


        Date createTime = new Date();
        log.setCreateTime(createTime);

        String orderNo = GeneratorUtil.getOrderId("M");

        log.setOrderNo(orderNo);

        this.walletLogDao.insert(log);

    }
    public void updateLockMiningOrderInterest(Long orderId,BigDecimal interest){
        this.lockMiningOrderDao.updateLockMiningOrderInterest(orderId,interest);
    }
    public List<LockMiningOrder>  findAllOrderList(){
        return this.lockMiningOrderDao.findAllByStatus(0);
    }

    public Integer getOrderCount(@Param("memberId") Long memberId){
        return this.lockMiningOrderDao.getOrderCount(memberId);
    }
    public Double getAllInterest(@Param("memberId") Long memberId){
        return this.lockMiningOrderDao.getAllInterest(memberId);
    }
    @Autowired
    private MemberMapper memberDao;
    //每天0时收益清零
    public void  clearOrderTaskFn(){
        List<LockMiningOrder> orderList=this.lockMiningOrderDao.findAll();
        if (orderList!=null&&orderList.size()>0){
            for (LockMiningOrder order:orderList){
                Long memberId=order.getMemberId();



                //this.memberDao.clearMemberAi(memberId);


            }



        }
    }


    public void  startorderProfitTaskFn(){
        List<LockMiningOrder> orderList=this.lockMiningOrderDao.findAll();
        if (orderList!=null&&orderList.size()>0){
            for (LockMiningOrder order:orderList){
                Long memberId=order.getMemberId();
                //计算利息
                BigDecimal rate=order.getRate();//每天利息
                BigDecimal money=order.getMoney();//锁仓金额
                BigDecimal profit=money.multiply(rate);

                this.memberDao.updateMemberAi(memberId,profit);


            }



        }
    }


    public Double getAllAiMoney(Long memberId){
        return this.lockMiningOrderDao.getAllAiMoney(memberId);
    }
    public void  updateLockMiningOrder(Long orderId){
        this.lockMiningOrderDao.updateLockMiningOrder(orderId,new Date().getTime());
    }
    public LockMiningOrder getOneOrder(Long id) {
        return lockMiningOrderDao.selectById(id);
    }

    @Autowired
    private LockMiningMapper lockMiningDao;
    @Autowired
    private LockMiningOrderMapper lockMiningOrderDao;

    public List<LockMining> queryByParams(int pageNo, int pageSize, int tranType) {

        LambdaQueryWrapper<LockMining> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LockMining::getStatus, 1);
        wrapper.orderByAsc(LockMining::getMoney);
        if(tranType == 0) {//活期
            wrapper.eq(LockMining::getTranType, 0);
        }
        if(tranType == 1) {//活期
            wrapper.eq(LockMining::getTranType, 1);
        }

        return lockMiningDao.selectList(wrapper);
    }
    public LockMining findOne(Long id) {
        return lockMiningDao.selectById(id);
    }

    @Autowired
    private MemberWalletFinancialService walletService;
    @Autowired
    private LocaleMessageSourceService msService;

    @Autowired
    private WalletLogService walletLogService;

    @Transactional(rollbackFor = Exception.class)
    public MessageResult submitOrder(Member member, LockMiningOrder order) {
        MemberWalletFinancial wallet = walletService.findByCoinUnitAndMemberId("USDT", member.getId());
        BigDecimal before = wallet.getBalance();

        int result = walletService.deductBalance(wallet, order.getMoney());

        int resultVal = lockMiningOrderDao.insert(order);
        if (resultVal >0 ) {
            //添加日志
            try{
                //添加账变日志
                if (before==null){
                    before=new BigDecimal(0);
                }
                BigDecimal after = before.add(order.getMoney());

                WalletLog log = new WalletLog();
                //

                System.out.println("setFromUserId==>"+member.getId());

                //
                String account=member.getEmail();
                System.out.println("account==>"+account);
                if (StringUtils.isNotEmpty(account)) {
                    log.setAccount(account);
                }
                if (before!=null) {
                    String str=before.toString();
                    log.setBeforeBalance(str);
                }

                System.out.println("before==>"+before);
                if (after!=null) {
                    String str=after.toString();
                    log.setAfterBalance(str);
                    System.out.println("after==>" + after);
                }
                log.setUserId(member.getId());
                System.out.println("memberId==>"+member.getId());
                log.setBusinessType(WalletLogEnum.FINANCIAL);
                System.out.println("FINANCIAL==>"+WalletLogEnum.FINANCIAL);
                log.setMemo("购买理财产品");
                log.setEnMemo("Purchase financial products");

                BigDecimal change = order.getMoney();
                System.out.println("change==>"+change);
                if (change!=null) {
                    String str=change.toString();
                    log.setChangeVal(str);
                }


                Date createTime = new Date();
                log.setCreateTime(createTime);

                String orderNo = GeneratorUtil.getOrderId("R");
                System.out.println("orderNo==>"+orderNo);
                log.setOrderNo(orderNo);



                log.setCoin("USDT");


                this.walletLogService.save(log);
            }catch (Exception e){
                e.printStackTrace();
            }
            return MessageResult.success("success");
        } else {
            return MessageResult.error(500, "error");
        }


    }

    public List<LockMiningOrder> finaAllByMemberId(Long memberId, int pageNo, int pageSize){
        LambdaQueryWrapper<LockMiningOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LockMiningOrder::getMemberId, memberId);
        wrapper.orderByDesc(LockMiningOrder::getId);

        return lockMiningOrderDao.selectList(wrapper);


    }

    public LockMining saveProduct(LockMining po){
        lockMiningDao.insert(po);
        return po;
    }


    public List<LockMining> findAll(){
        LambdaQueryWrapper<LockMining> wrapper = new LambdaQueryWrapper<>();
        return lockMiningDao.selectList(wrapper);
    }


}
