package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.dao.MicroSecondsMapper;
import com.e4.dao.SecondOrdersMapper;
import com.e4.entity.MicroSeconds;
import com.e4.entity.SecondOrders;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class SecondContractService {
    @Resource
    private MicroSecondsMapper microSecondsDao;
    @Resource
    private SecondOrdersMapper secondOrderDao;

    public List<MicroSeconds> findAllSecondList() {
        return microSecondsDao.findAll();
    }

    public SecondOrders findOne(Long orderId) {
        return this.secondOrderDao.selectById(orderId);
    }

    public MicroSeconds saveMicroSeconds(MicroSeconds po) {
        if (po.getId() != null && po.getId() > 0) {
            this.microSecondsDao.updateById(po);
        } else {
            this.microSecondsDao.insert(po);
        }
        return po;
    }

    public List<SecondOrders> selectPage(@Param("pageNo") Integer pageNo,
                                         @Param("pageSize") Integer pageSize,
                                         @Param("category") String category,
                                         @Param("symbol") String symbol,
                                         @Param("profitResult") Integer profitResult,
                                         @Param("uid") Long uid,
                                         @Param("account") String account
    ) {
        return this.secondOrderDao.selectPage(pageNo, pageSize, category, symbol, profitResult, uid, account, null);
    }

    public Integer selectCount(@Param("pageNo") Integer pageNo,
                               @Param("pageSize") Integer pageSize,
                               @Param("category") String category,
                               @Param("symbol") String symbol,
                               @Param("profitResult") Integer profitResult,
                               @Param("uid") Long uid,
                               @Param("account") String account) {
        return this.secondOrderDao.selectCount(pageNo, pageSize, category, symbol, profitResult, uid, account);

    }


}
