package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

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
@TableName("member_wallet_financial")
public class MemberWalletFinancial implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String address;

    /**
     * 可用余额
     */
    private BigDecimal balance;

    /**
     * 冻结余额
     */
    private BigDecimal frozenBalance;

    /**
     * 钱包不是锁定
     */
    private Integer isLock;

    private Long memberId;

    /**
     * 待释放总量
     */
    private BigDecimal toReleased;

    private Integer version;

    private String coinId;

    private BigDecimal shouyi;

    /**
     * 币种名称：BTC  ETH...
     */
    private String coinname;
}
