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
 * 用户余额表
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2025-01-03
 */
@Getter
@Setter
@TableName("user_balance")
public class UserBalance implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * defi余额
     */
    private BigDecimal defi;

    /**
     * 合约币余额
     */
    private BigDecimal contract;

    /**
     * 法币余额
     */
    private BigDecimal legalTender;

    /**
     * 合约 冻结金额
     */
    private BigDecimal contractFreeze;

    /**
     * defi 冻结金额
     */
    private BigDecimal defiFreeze;

    /**
     * 法币 冻结金额
     */
    private BigDecimal legalTenderFreeze;

    /**
     * 产品类型 id
     */
    private Integer productType;

    /**
     * 总余额
     */
    private BigDecimal total;

    /**
     * usdt 余额
     */
    private BigDecimal usable;

    /**
     * usdt 冻结金额
     */
    private BigDecimal freeze;

    /**
     * 创建时间
     */
    private Integer createtime;

    /**
     * 操作时间
     */
    private Integer updatetime;

    /**
     * 定期理财收益
     */
    private BigDecimal storage;
}
