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
 * 消费记录
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2025-01-03
 */
@Getter
@Setter
@TableName("assets_log")
public class AssetsLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 产品类型名称
     */
    private String productType;

    /**
     * 产品类型id
     */
    private Integer productTypeId;

    /**
     * 操作时间
     */
    private Integer actiontime;

    /**
     * 操作原因
     */
    private String reason;

    /**
     * 操作类型
     */
    private String type;

    /**
     * 币币
     */
    private BigDecimal usable;

    /**
     * 币币冻结
     */
    private BigDecimal freeze;

    /**
     * 法币
     */
    private BigDecimal legalTender;

    /**
     * 法币冻结
     */
    private BigDecimal legalTenderFreeze;

    /**
     * 创新
     */
    private BigDecimal contract;

    /**
     * 创新冻结
     */
    private BigDecimal contractFreeze;

    /**
     * defi币
     */
    private BigDecimal defi;

    /**
     * defi冻结
     */
    private BigDecimal defiFreeze;

    /**
     * 关联订单id
     */
    private Integer orderId;

    /**
     * 关联单号
     */
    private String orderno;
}
