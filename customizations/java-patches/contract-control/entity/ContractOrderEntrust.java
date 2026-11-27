package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("contract_order_entrust")
public class ContractOrderEntrust implements Serializable {
    private Long  copyId;//跟随哪个订单的Id

    private String account;
    private Long traderUid;//交易员UID
    private Integer traderOrderType;//0:普通订单  1：交易员订单   2：其他跟随的订单

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String baseSymbol;

    /**
     * 开仓手续费
     */
    private BigDecimal closeFee;

    private String coinSymbol;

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

    /**
     * 是否是计划委托的委托单
     */
    private Integer isBlast;

    /**
     * 是否是计划委托的委托单
     */
    private Integer isFromSpot;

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
     * 是否同意协议
     */
    private Integer isAgree;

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

    // ---------- 永续合约单控（非数据库字段） ----------
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal controlTargetPrice;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal controlTargetRate;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.Long controlEndMs;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlTrend;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.lang.String controlStatus;
}
