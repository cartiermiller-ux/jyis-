package com.e4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UOrderVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long copyId;//跟随哪个订单的Id

    private Long traderUid;//交易员UID
    private Integer traderOrderType;//0:普通订单  1：交易员订单   2：其他跟随的订单


    private Long id;

    private String baseSymbol;//USDT


    private String coinSymbol;//BTC

    private Long contractId;

    private String contractOrderEntrustId;

    private Long createTime;

    /**
     * 当前价
     */
    private BigDecimal currentPrice;

    /**
     * 方向
     */
    private Integer direction;

    private BigDecimal entrustPrice;

    /**
     * 委托订单类型
     */
    private Integer entrustType;


    private Long memberId;

    /**
     * 开仓手续费
     */
    private BigDecimal openFee;

    /**
     * 仓位模式
     */
    private Integer patterns;

    /**
     * 本金数量
     */
    private BigDecimal principalAmount;

    private String principalUnit;

    /**
     * 盈亏
     */
    private BigDecimal profitAndLoss;

    /**
     * 合约面值
     */
    private BigDecimal shareNumber;

    private Integer status;// 0:委托中  1:已撤销 2:委托失败 3:委托成功  4:已平仓

    private String symbol;

    private BigDecimal tradedPrice;


    private BigDecimal triggerPrice;

    private Long triggeringTime;

    private Integer type;

    /**
     * 委托数量
     */
    private BigDecimal volume;


    /**
     * 是否已返佣
     */
    private Integer isReward;

    private LocalDateTime createDate;

    /**
     * 杠杆倍数
     */
    private Integer leverage;

    /**
     * 0:虚拟币 1：外汇 2：股票 3：其他待定
     */
    private Integer category;

    /**
     * 止盈价
     */
    private BigDecimal targetProfitPrice;

    /**
     * 止损价
     */
    private BigDecimal stopLossPrice;

    /**
     * 开仓价
     */
    private BigDecimal openPrice;


    /**
     * 1：已经平仓   0：没有平仓
     */
    private Integer closeStatus;

    /**
     * 原始平台币
     */
    private String orignalSymbol;
}
