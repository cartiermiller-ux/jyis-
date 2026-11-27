package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("c2c_advertisement")
public class C2cAdvertisement implements Serializable {

    @TableField(exist = false)
    private Bankcard bankcard;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long  uid;
    private Long merchantId;
    private String merchantName;

    private BigDecimal minAmount;

    private BigDecimal maxAmount;

    private Date createDate;

    private Integer payBank;//1:支持银行卡付款 0:不支持
    private Integer payAlipay;
    private Integer payWechat;

    private BigDecimal totalAmount;//出售总量
    private BigDecimal surplusAmount;

    private String currencyName;
    private Long currencyId;
    private Integer  direction;//1:出售   2:购买
    private BigDecimal price;
    private String  paymentCurrency;
    private Integer  dealTime;//付款窗口期: 默认值20分钟

}
