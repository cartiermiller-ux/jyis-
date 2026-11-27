package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 创新订单
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2025-01-03
 */
@Getter
@Setter
public class Orders implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 订单编码
     */
    private String orderno;

    /**
     * 所属用户id
     */
    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 产品币种id
     */
    private Integer productId;

    /**
     * 产品币种名称
     */
    private String productName;

    /**
     * 买卖类型 1 借多 2 借空
     */
    private Integer type;

    /**
     * 下单的分钟数
     */
    private Integer times;

    /**
     * 下单数量
     */
    private Integer numbers;

    /**
     * 购买时单价
     */
    private BigDecimal openPrice;

    /**
     * 结束时单价
     */
    private BigDecimal endPrice;

    /**
     * 手续费
     */
    private BigDecimal fee;

    /**
     * 利率
     */
    private BigDecimal ratio;

    /**
     * 购买总价
     */
    private BigDecimal totalPrice;

    /**
     * 购买时余额
     */
    private BigDecimal openBalance;

    /**
     * 结束时余额
     */
    private BigDecimal endBalance;

    /**
     * 最终盈利
     */
    private BigDecimal profit;

    /**
     * 状态 0 交易中 1 已完成
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Integer createtime;

    /**
     * 盈利结果 -1亏损 0 平 1 盈利
     */
    private Integer profitStatus;

    /**
     * 更新时间
     */
    private Integer updatetime;

    /**
     * 到期时间
     */
    private Integer endtime;
}
