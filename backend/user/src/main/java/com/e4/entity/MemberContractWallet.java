package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("member_contract_wallet")
public class MemberContractWallet implements Serializable {
    @TableField(exist=false)
    private String  logo;

    private String account;
    private BigDecimal ubalance;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 币种余额
     */
    private BigDecimal coinBalance;

    /**
     * 做多杠杆倍数
     */
    private BigDecimal coinBuyLeverage;

    /**
     * 开多仓位
     */
    private BigDecimal coinBuyPosition;

    /**
     * 多仓均价
     */
    private BigDecimal coinBuyPrice;

    /**
     * 多仓保证金
     */
    private BigDecimal coinBuyPrincipalAmount;

    /**
     * 冻结余额
     */
    private BigDecimal coinFrozenBalance;

    /**
     * 开多仓位
     */
    private BigDecimal coinFrozenBuyPosition;

    /**
     * 开空仓位
     */
    private BigDecimal coinFrozenSellPosition;

    /**
     * 币本位仓位模式
     */
    private Integer coinPattern;

    /**
     * 做空杠杆倍数
     */
    private BigDecimal coinSellLeverage;

    /**
     * 开空仓位
     */
    private BigDecimal coinSellPosition;

    /**
     * 空仓均价
     */
    private BigDecimal coinSellPrice;

    /**
     * 空仓保证金
     */
    private BigDecimal coinSellPrincipalAmount;

    /**
     * 开空仓位
     */
    private BigDecimal coinShareNumber;

    private Long memberId;

    /**
     * USDT余额
     */
    private BigDecimal usdtBalance;

    /**
     * 做多杠杆倍数
     */
    private BigDecimal usdtBuyLeverage;

    /**
     * 开多仓位
     */
    private BigDecimal usdtBuyPosition;

    /**
     * 多仓均价
     */
    private BigDecimal usdtBuyPrice;

    /**
     * 多仓保证金
     */
    private BigDecimal usdtBuyPrincipalAmount;

    /**
     * 冻结余额
     */
    private BigDecimal usdtFrozenBalance;

    /**
     * 开多仓位
     */
    private BigDecimal usdtFrozenBuyPosition;

    /**
     * 开空仓位
     */
    private BigDecimal usdtFrozenSellPosition;

    /**
     * USDT亏损
     */
    private BigDecimal usdtLoss;

    /**
     * 金本位仓位模式
     */
    private Integer usdtPattern;

    /**
     * USDT盈利
     */
    private BigDecimal usdtProfit;

    /**
     * 做空杠杆倍数
     */
    private BigDecimal usdtSellLeverage;

    /**
     * 开空仓位
     */
    private BigDecimal usdtSellPosition;

    /**
     * 空仓均价
     */
    private BigDecimal usdtSellPrice;

    /**
     * 空仓保证金
     */
    private BigDecimal usdtSellPrincipalAmount;

    /**
     * 开空仓位
     */
    private BigDecimal usdtShareNumber;

    private Long contractId;

    /**
     * 币种名称
     */
    private String coinname;
}
