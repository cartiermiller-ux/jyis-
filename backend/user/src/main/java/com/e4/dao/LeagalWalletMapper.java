package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.LegalWallet;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface LeagalWalletMapper extends BaseMapper<LegalWallet> {
    @Select("select * from  legal_wallet  where  coin = #{coin}")
    LegalWallet findByCoin(@Param("coin") String  coin);
}
