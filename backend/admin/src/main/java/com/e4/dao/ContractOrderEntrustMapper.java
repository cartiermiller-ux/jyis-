package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ContractOrderEntrustMapper extends BaseMapper<ContractOrderEntrust> {

    IPage<ContractOrderEntrust> selectOrderPageV2(IPage<ContractOrderEntrust> page,
                                           @Param("memberId") Long memberId,
                                           @Param("contractId") Long contractId,
                                           @Param("direction") Integer direction,
                                           @Param("entrustType") Integer entrustType,
                                           @Param("status") Integer status,
                                           @Param("traderOrderType") Integer traderOrderType,
                                                  @Param("account")String account
    );



    //普通用户跟单- 持仓|限价委托
    IPage<ContractOrderEntrust> selectCopyPage(IPage<ContractOrderEntrust> page,
                                               @Param("memberId") Long memberId,
                                               @Param("contractId") Long contractId,
                                               @Param("direction") Integer direction,
                                               @Param("entrustType") Integer entrustType,
                                               @Param("status") Integer status,
                                               @Param("traderOrderType") Integer traderOrderType,
                                               @Param("copyId") Long copyId


    );

    IPage<ContractOrderEntrust> selectPage(IPage<ContractOrderEntrust> page,
                                           @Param("memberId") Long memberId,
                                           @Param("contractId") Long contractId,
                                           @Param("direction") Integer direction,
                                           @Param("entrustType") Integer entrustType,
                                           @Param("status") Integer status,
                                           @Param("traderOrderType") Integer traderOrderType
    );

    @Select("select count(1) as cnt  from  contract_order_entrust  where member_id = #{memberId}  and  contract_id = #{contractCoinId} and status=0 ")
    long queryEntrustingOrdersCountByContractCoinId(@Param("memberId") Long memberId, @Param("contractCoinId") Long contractCoinId);

    @Select("select count(1) as cnt  from  contract_order_entrust  where member_id = #{memberId}  and  contract_id = #{contractCoinId} and status=0 and entrust_type=0 ")
    List<ContractOrderEntrust> queryEntrustOpeningOrdersBySymbol(@Param("memberId") Long memberId, @Param("contractCoinId") Long contractCoinId);

    @Select("select count(1) as cnt  from  contract_order_entrust  where member_id = #{memberId}  and  symbol= #{symbol}  and  direction= #{direction} and   contract_id = #{contractCoinId} and status=0 and entrust_type=1 ")
    List<ContractOrderEntrust> queryEntrustClosingOrdersBySymbolAndDirection(@Param("memberId") Long memberId, @Param("symbol") String symbol,
                                                                             @Param("direction") Integer direction
    );

    @Select("select count(1) as cnt  from  contract_order_entrust  where member_id = #{memberId} and status=0 and entrust_type=0 ")
    List<ContractOrderEntrust> queryAllEntrustOpeningOrders(@Param("memberId") Long memberId);

    @Select("select count(1) as cnt  from  contract_order_entrust  where member_id = #{memberId}  and  contract_id = #{contractCoinId} and patterns= #{patterns} ")
    long queryEntrustingOrdersCountByContractCoinIdAndPattern(@Param("memberId") Long memberId, @Param("contractCoinId") Long contractCoinId, @Param("patterns") Integer patterns);

}