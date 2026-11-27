package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@TableName(value = "currency")
public class Currencys implements Serializable {
    private String  cloneName;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;



    private String name;


    /**
     * 商家二维码
     */
    private String qrcode;

    /**
     * 商家地址
     */
    private String address;

    private String getAddress;

    private Integer sort;

    private String logo;

    private Integer makeWallet;

    private Integer createTime;

    private Integer isDisplay;



    /**
     * 是否提现 1是 0 否
     */
    private Integer canWithdraw;



    /**
     * 是否划转
     */
    private Integer canRecharge;

    /**
     * 最小充币数量
     */
    private Byte minRechargeNumber;

    private BigDecimal decimalScale;

    /**
     * 最小提币数量
     */
    private BigDecimal minRechargeAmount;

    /**
     * 最大提币数量
     */
    private BigDecimal minWithdrawAmount;




    private String openMicrotrade;

    private BigDecimal price;

    private Integer parentId;

    /**
     * 是否可买保险
     */
    private Byte insurancable;

    /**
     * 微交易手续费%
     */
    private BigDecimal microTradeFee;

    /**
     * 最小下单数量
     */
    private BigDecimal microMin;

    /**
     * 最大下单数量
     */
    private BigDecimal microMax;

    /**
     * 最大持仓笔数
     */
    private Integer microHoldtradeMax;


    private Short isnew;

    private Short isEarn;

    /**
     * 1：显示在首页  0：不显示在首页
     */
    private Integer displayHome;

    private BigDecimal spread;

    private Integer spreadType;
}
