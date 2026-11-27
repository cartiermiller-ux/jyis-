package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
@Data
@TableName("currency")
public class Currencys implements Serializable {
    private Integer  displayHome;

    private String cloneName;
    private Integer  isDisplay;

    private static final long serialVersionUID = 1L;

    private Long id;

    //private String unit;

    private String logo;


    private Integer canAutoWithdraw;

    private Integer canRecharge;

    private Integer canTransfer;

    private Integer canWithdraw;

    private Double cnyRate;

    private Integer enableRpc;

    private Integer isPlatformCoin;

    private Double maxTxFee;

    /**
     * 最大提币数量
     */
    private BigDecimal maxWithdrawAmount;

    private Double minTxFee;

    /**
     * 最小提币数量
     */
    private BigDecimal minWithdrawAmount;

    private Integer sort;

    private Integer status;


    /**
     * 提现阈值
     */
    //private BigDecimal withdrawThreshold;

    //private Boolean hasLegal;

    //private String coldWalletAddress;

    /**
     * 矿工费
     */
    //private BigDecimal minerFee;

    /**
     * 提币精度
     */
    private Integer withdrawScale;

    //private String information;

    //private String infolink;

    /**
     * 币种账户类型
     */
    //private Integer accountType;

    private String depositAddress;

    /**
     * 最小充值数量
     */
    private BigDecimal minRechargeAmount;

    private Integer category;

    private BigDecimal price;

    private BigDecimal changes;

    @TableId("name")
    private String name;
}
