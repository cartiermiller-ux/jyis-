package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("second_orders")
public class SecondOrders implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID
     */
    private Integer memberId;

    /**
     * 交易对ID
     */
    private Integer symbolId;

    /**
     * 币种名称
     */
    private String coinId;

    private Byte type;

    /**
     * ????:0.?,1.???2???
     */
    private Byte isInsurance;

    /**
     * ??
     */
    private Integer seconds;

    /**
     * ????
     */
    private BigDecimal amount;

    /**
     * ???
     */
    private BigDecimal openPrice;

    /**
     * ???
     */
    private BigDecimal endPrice;

    /**
     * ???
     */
    private BigDecimal fee;

    /**
     * ???
     */
    private BigDecimal profitRatio;

    private BigDecimal lossRatio;

    /**
     * ????
     */
    private BigDecimal factProfits;

    /**
     * ??:1.???,2.???,3.???
     */
    private Byte status;

    /**
     * ??????:-1.??,0.???,1.??
     */
    private Byte preProfitResult;

    /**
     * ????:-1.??,0.?,1.??
     */
    private Byte profitResult;

    /**
     * ????
     */
    private LocalDateTime createdAt;

    /**
     * ????
     */
    private LocalDateTime updatedAt;

    /**
     * ????
     */
    private LocalDateTime handledAt;

    /**
     * ????
     */
    private LocalDateTime completeAt;

    /**
     * ????????
     */
    private LocalDateTime returnAt;

    /**
     * ?????
     */
    private String agentPath;

    private BigDecimal u;

    private String lang;

    /**
     * 0:虚拟币 1：股票 2：外汇 3：其他待定
     */
    private Integer category;

    /**
     * 会员账号
     */
    private String account;


    /**
     * 平台币
     */
    private String orignalSymbol;
}
