package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class Coin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String unit;

    private String logo;

    private String nameCn;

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

    private Double usdRate;

    /**
     * 提现阈值
     */
    private BigDecimal withdrawThreshold;

    private Boolean hasLegal;

    private String coldWalletAddress;

    /**
     * 矿工费
     */
    private BigDecimal minerFee;

    /**
     * 提币精度
     */
    private Integer withdrawScale;

    private String information;

    private String infolink;

    /**
     * 币种账户类型
     */
    private Integer accountType;

    private String depositAddress;

    /**
     * 最小充值数量
     */
    private BigDecimal minRechargeAmount;

    private Integer category;

    private BigDecimal price;

    private BigDecimal changes;

    private String name;
}
