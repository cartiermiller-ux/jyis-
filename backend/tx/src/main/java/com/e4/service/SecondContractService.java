package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.*;
import com.e4.entity.*;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.WalletLogEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Slf4j
@Service
public class SecondContractService {
    public SecondOrders  findOne(Long orderId) {
        return this.secondOrderDao.selectById(orderId);
    }
    public List<SecondOrders> findAll(Map<String,Object> params) {
        QueryWrapper<SecondOrders> queryWrapper = new QueryWrapper<>();
        queryWrapper.allEq(params);
        queryWrapper.orderByDesc("id");
        return secondOrderDao.selectList(queryWrapper);
    }


    private Logger logger = LoggerFactory.getLogger(SecondContractService.class);

    @Autowired
    private CurrencyMapper coinDao;

    @Autowired
    private MemberMapper memberDao;

    @Autowired
    private MemberWalletOptionMapper memberWalletOptionDao;

    @Autowired
    private WalletLogMapper walletLogDao;

    public void updateOrder(Long memberId, Long orderId, @Param("profitResult") Integer profitResult, @Param("factProfits") BigDecimal factProfits, @Param("updatedAt") Date updatedAt) {
        logger.info("更新订单信息==>orderId" + orderId + "  profitResult==>" + profitResult + "  factProfits==>" + factProfits + " updatedAt=" + updatedAt);
        this.secondOrderDao.updateOrder(orderId, profitResult, factProfits, updatedAt);


        Currencys coin = coinDao.findByUnit("USDT");
        //添加账变日志
        MemberWalletOption wallet = memberWalletOptionDao.findUSDTWalletByMemberId(memberId);


        BigDecimal before = wallet.getBalance();
        if (before == null) {
            before = new BigDecimal(0);
        }
        BigDecimal after = before.add(factProfits);

        WalletLog log = new WalletLog();

        Member member = this.memberDao.findOne(memberId);

        String account = member.getAddress();
        logger.info("account****==>" + account);
        if (StringUtils.isNotEmpty(account)) {
            log.setAccount(account);
        }
        if (before != null && before.doubleValue() > 0) {
            String str = before.toString();
            log.setBeforeBalance(str);
        } else {
            log.setBeforeBalance("0");
        }

        logger.info("before==>" + before);
        if (after != null) {
            String str = after.toString();
            log.setAfterBalance(str);
            logger.info("after==>" + after);
        }
        log.setUserId(memberId);

        log.setBusinessType(WalletLogEnum.MICROSECOND_PROFIT);//秒合约盈亏
        logger.info("订单类型==>" + WalletLogEnum.MICROSECOND_PROFIT);
        log.setMemo(WalletLogEnum.MICROSECOND_PROFIT);
        log.setEnMemo("Deposit coins");

        BigDecimal change = factProfits;
        logger.info("change==>" + change);
        if (change != null) {
            String str = change.toString();
            log.setChangeVal(str);
        }


        Date createTime = new Date();
        log.setCreateTime(createTime);

        String orderNo = GeneratorUtil.getOrderId("M");

        log.setOrderNo(orderNo);

        this.walletLogDao.insert(log);

    }

    @Resource
    private MicroSecondsMapper microSecondsDao;
    @Resource
    private SettingsMapper settingsDao;

    @Resource
    private SecondOrdersMapper secondOrderDao;

    public List<MicroSeconds> findAllSecondList() {
        return microSecondsDao.findAll();
    }

    public MicroSeconds findBySeconds(Integer seconds) {
        QueryWrapper<MicroSeconds> wrapper = new QueryWrapper<>();
        wrapper.eq("seconds",seconds);
        return microSecondsDao.selectOne(wrapper);
    }


    public Settings findSettingsByKey(String key) {
        QueryWrapper<Settings> wrapper = new QueryWrapper<>();
        wrapper.eq("key",key);
        return this.settingsDao.selectOne(wrapper);
    }

    public SecondOrders saveOrder(SecondOrders po) {
         this.secondOrderDao.insert(po);
         return po;
    }

    //admin
    public IPage<SecondOrders> findAll(IPage page, Map<String,Object> params) {
        return secondOrderDao.selectPage(page, params);
    }

    //秒合约盈亏统计
    public BigDecimal getSecondProfitLost(Long memberId) {
        return this.secondOrderDao.getSecondProfitLost(memberId);
    }

    //合约盈亏统计
    public BigDecimal getSwapProfitLost(@Param("memberId") Long memberId) {
        return this.secondOrderDao.getSwapProfitLost(memberId);
    }


}
