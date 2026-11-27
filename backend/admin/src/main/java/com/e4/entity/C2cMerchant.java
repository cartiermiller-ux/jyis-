package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("c2c_merchant")
public class C2cMerchant implements Serializable {
    private Date  blockDate;//拉黑时间

    @TableField(exist = false)
    private Integer publishCount;//C2C商家发布广告数量

    private Date joinDate;
    private Long uid;
    private String account;
    private String  mobile;
    private String  bankName;
    private String  trueName;

    private String aliAccount;
    private String wechatAccount;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商家名称
     */
    private String name;

    /**
     * 商家头像
     */
    private String logo;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 总成交量
     */
    private String allTradeAmount;

    /**
     * 成交率
     */
    private BigDecimal allTradeRate;

    /**
     * 申请时间
     */
    private Date createDate;

    /**
     * 保证金
     */
    private BigDecimal bond;
}
