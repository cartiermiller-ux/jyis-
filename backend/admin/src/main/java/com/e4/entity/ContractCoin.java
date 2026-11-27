package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@TableName("contract_coin")
public class ContractCoin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer baseCoinScale;

    private String baseSymbol;

    /**
     * 平仓手续费
     */
    private BigDecimal closeFee;

    private Integer coinScale;

    private String coinSymbol;

    /**
     * 状态
     */
    private Integer enable;

    /**
     * 是否启用市价开仓做多
     */
    private Integer enableMarketBuy;

    /**
     * 是否启用市价开仓做空
     */
    private Integer enableMarketSell;

    /**
     * 是否允许开仓做多
     */
    private Integer enableOpenBuy;

    /**
     * 是否允许开仓做空
     */
    private Integer enableOpenSell;

    /**
     * 是否启用开仓计划委托
     */
    private Integer enableTriggerEntrust;

    /**
     * 是否可交易
     */
    private Integer exchangeable;

    /**
     * 隔夜费率
     */
    private BigDecimal feePercent;

    /**
     * 点差类型
     */
    private Integer intervalHour;

    private String leverage;

    /**
     * 点差类型
     */
    private Integer leverageType;

    /**
     * 维持保证金率
     */
    private BigDecimal maintenanceMarginRate;

    /**
     * 平多手续费
     */
    private BigDecimal makerFee;

    /**
     * 最大手数
     */
    private BigDecimal maxShare;

    /**
     * 最小手数
     */
    private BigDecimal minShare;

    private String name;

    /**
     * 开仓手续费
     */
    private BigDecimal openFee;

    /**
     * 单位手数
     */
    private BigDecimal shareNumber;

    private Integer sort;

    /**
     * 点差
     */
    private BigDecimal spread;

    /**
     * 点差类型
     */
    private Integer spreadType;

    private String symbol;

    /**
     * 平空手续费
     */
    private BigDecimal takerFee;

    /**
     * 合约总平仓手续费
     */
    private BigDecimal totalCloseFee;

    /**
     * 合约平台亏损
     */
    private BigDecimal totalLoss;

    /**
     * 合约总开仓手续费
     */
    private BigDecimal totalOpenFee;

    /**
     * 合约平台盈利
     */
    private BigDecimal totalProfit;

    /**
     * 合约类型
     */
    private Integer type;

    /**
     * 前台可见状态
     */
    private Integer visible;
}
