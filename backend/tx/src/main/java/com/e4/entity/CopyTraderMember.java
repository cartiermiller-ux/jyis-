package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

//交易员-用户关联表
@Getter
@Setter
@TableName("copy_trader_member")
public class CopyTraderMember implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long  uid;//普通用户UID

    private Long  traderId;//交易员表ID
    private Long  traderUid;//交易员用户ID
    private Date createDate;//申请跟单时间
    private Integer followerCategory;//0:固定金额 1：固定比例
    private Integer category;//0:虚拟币 1：外汇 2：股票 3：其他待定

    private BigDecimal  allInvestAmount;//投资总金额

    private BigDecimal amountPerOrder;//每笔金额或者比例

    private BigDecimal sl;//止损价
    private BigDecimal tp;

    private String account;//用户账号 比如email


}