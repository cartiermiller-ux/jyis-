package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.ForexMapper;
import com.e4.entity.Forex;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AdminForexService extends ServiceImpl<ForexMapper, Forex> {
    public List<Forex> selectPage(Integer pageNo,Integer pageSize,String code) {
        return this.baseMapper.selectPage(pageNo,pageSize,code,null);
    }
    public Integer selectCount(@Param("code") String code){
        return this.baseMapper.selectCount(code);
    }

    public int update(Forex forex){
        if (forex.getId()!=null&&forex.getId()>0) {
            UpdateWrapper<Forex> updateWrapper = Wrappers.update();
            updateWrapper.set("spread", forex.getSpread());
            updateWrapper.set("digits", forex.getDigits());
            updateWrapper.eq("id", forex.getId());
            int result = baseMapper.update(updateWrapper);
            return result;
        }else {
            forex.setProtime1(new BigDecimal(0));
            forex.setProtime2(new BigDecimal(0));
            forex.setProtime3(new BigDecimal(0));
            //protime4
            forex.setProtime4(new BigDecimal(0));
            forex.setClose("0");
            int result = this.baseMapper.insert(forex);
            return result;
        }

    }
}
