package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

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
@TableName("exchange_coin")
public class ExchangeCoin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("symbol")
    private String symbol;

    private Integer baseCoinScale;

    private String baseSymbol;

    private Integer coinScale;

    private String coinSymbol;

    private Integer enable;

    /**
     * 交易手续费
     */
    private BigDecimal fee;

    private Integer sort;

    /**
     * 是否启用市价买
     */
    private Integer enableMarketBuy;

    /**
     * 是否启用市价卖
     */
    private Integer enableMarketSell;

    /**
     * 最低挂单卖价
     */
    private BigDecimal minSellPrice;

    /**
     * 默认为0，1表示推荐
     */
    private Integer flag;

    /**
     * 最大允许同时交易的订单数，0表示不限制
     */
    private Integer maxTradingOrder;

    /**
     * 委托超时自动下架时间，单位为秒，0表示不过期
     */
    private Integer maxTradingTime;

    /**
     * 交易类型，B2C2特有
     */
    private String instrument;

    /**
     * 最小挂单成交额
     */
    private BigDecimal minTurnover;

    /**
     * 最大下单量
     */
    private BigDecimal maxVolume;

    /**
     * 最小下单量
     */
    private BigDecimal minVolume;

    private Integer zone;

    /**
     * 清盘时间
     */
    private String clearTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     *  分摊发行价格
     */
    private BigDecimal publishPrice;

    /**
     * 发行活动类型 1:无活动,2:抢购发行,3:分摊发行
     */
    private Integer publishType;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     *  是否可交易
     */
    private Integer exchangeable;

    /**
     *  活动发行数量
     */
    private BigDecimal publishAmount;

    /**
     *  前台可见状态
     */
    private Integer visible;

    /**
     * 最高买单价
     */
    private BigDecimal maxBuyPrice;

    /**
     * 机器人类型
     */
    private Integer robotType;

    /**
     * 是否允许买
     */
    private Integer enableBuy;

    /**
     * 是否允许卖
     */
    private Integer enableSell;

    private String logo;

    private BigDecimal price;

    private BigDecimal open;

    private BigDecimal chg;

//    @TableField(value = "change1")
//    private BigDecimal change;

    @TableField(value = "volume1")
    private BigDecimal volume;

    private BigDecimal close;

    private Integer currencyId;
}
