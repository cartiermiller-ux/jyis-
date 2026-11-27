package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("c2c_order")
public class C2cOrder implements Serializable {
    private String  orderNo;
    @TableField(exist = false)
    private Bankcard userCashInfo;//卖家的收款账号

    private String account;
    private String merchant;//商家名称

    private BigDecimal  cny;
    @TableField(exist = false)
    private String merchantName;

    @TableField(exist = false)
    private String nickname;//个人用户昵称

    private BigDecimal price;

    private Integer status;//0:刚下单 1:已经付款   7:已经取消  8:已经确认收款
    private Long  advertisementId;
    private Date payTime;
    private Date confirmReceiveTime;//确认收钱时间
    private String currencyName;//币种名称 大写 USDT  BTC  ETH
    private Long  merchantUid;
    private Integer direction;// 1:出售   2:购买

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商家id
     */
    private Long merchantId;

    /**
     * 日期
     */
    private Date createDate;

    /**
     * 交易量
     */
    private BigDecimal amount;

    /**
     * 付款方式
     */
    private Integer payBank;
    private Integer payAlipay;
    private Integer payWechat;

    /**
     * 法币
     */
    private String legalCurrency;
}
