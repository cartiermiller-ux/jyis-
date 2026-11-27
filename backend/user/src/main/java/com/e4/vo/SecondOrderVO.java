package com.e4.vo;

import lombok.Data;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecondOrderVO  implements Serializable{
    private Long orderId;
    private String coinName;//币种  BTC  ETH
    private Integer type;// 1.买涨    2.买跌
    private BigDecimal openPrice;
    private long endTime;
    private Integer category;//0:虚拟币 1：股票外汇
    private Double profitRatio;
    private Double lossRatio;
    private Double amount;
    private Long  memberId;
    private Integer controlVa;//控制输赢 -1:输   0:不控制  1：赢  从member表读取
}
