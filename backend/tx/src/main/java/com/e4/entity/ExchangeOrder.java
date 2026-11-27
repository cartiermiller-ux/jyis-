package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
@Getter
@Setter
@TableName("exchange_order")
public class ExchangeOrder implements Serializable {
    private String account;//账号
    private BigDecimal  uamount;//买入时的USDT冻结金额
    private BigDecimal coinamount;//卖出时BTC ETH等冻结金额


    private static final long serialVersionUID = 1L;

    @TableId("order_id")
    private String orderId;

    private BigDecimal amount;

    private BigDecimal amount2;//原始数量

    private String baseSymbol;

    private Long canceledTime;

    private String coinSymbol;

    private Long completedTime;

    private Integer direction;//0:BUY   1:SELL;

    private Long memberId;

    private BigDecimal price;

    private BigDecimal openPrice;

    private Integer status;//0:TRADING,1:COMPLETED,2:CANCELED,3:OVERTIMED;

    private String symbol;

    private Long time;

    private BigDecimal tradedAmount;

    private BigDecimal turnover;

    private Integer type;

    private String useDiscount;

    private Integer orderResource;

    private LocalDateTime createDate;
}
