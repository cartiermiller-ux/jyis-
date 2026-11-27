package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("t_position")
public class Position implements Serializable {
    private Integer traderOrderType;//0:普通订单  1：交易员订单   2：其他跟随的订单
    private Integer digits;//保留几位小数

    private Date updateDate;
    private String comment;
    private String login;//账户

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;


    /**
     * 开仓手续费
     */
    private BigDecimal closeFee;

    private String symbol;//外汇币种

    private Long symbolId;//外汇ID

    private Long createTime;//开仓时间

    /**
     * 当前价
     */
    private BigDecimal currentPrice;

    /**
     * 方向
     */
    private Integer direction;//1:买入 2:卖出

    private BigDecimal entrustPrice;//限价时的价格

    /**
     * 委托订单类型
     */
    private Integer entrustType;//0:市价 1:限价 --2025-02-15测试验证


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
     * 数量
     */
    private BigDecimal principalAmount;



    /**
     * 盈亏
     */
    private BigDecimal profitAndLoss;

    /**
     * 合约面值
     */
    private BigDecimal shareNumber;

    private Integer status;//1：持仓状态  7：已经平仓



    private BigDecimal tradedPrice;

    /**
     * 委托数量
     */
    private BigDecimal tradedVolume;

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

    private Date createDate;

    /**
     * 杠杆倍数
     */
    private Integer leverage;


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
     * 平仓价
     */
    private BigDecimal closePrice;

    /**
     * 过夜费
     */
    private BigDecimal overnightMoney;

    /**
     * 1：已经平仓   0：没有平仓
     */
    private Integer closeStatus;

    /**
     * 原始平台币
     */
    private String orignalSymbol;
}
