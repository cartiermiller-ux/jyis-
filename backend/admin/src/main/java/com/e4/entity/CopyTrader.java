package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


//交易员表
@Getter
@Setter
@TableName("copy_trader")
public class CopyTrader implements Serializable {
    @TableField(exist = false)
    private Long followerCount;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Integer status;//0:待审核  1：正式交易员
    private Long uid;
    private Date createDate;
    private String nickname;
    private Double earningRate;//30天收益率
    private Double winRate;//30天胜率
    private Integer  followersCount;//跟单人数
    private Long joinTime;//入驻时间 =》入驻天数
    private Date joinDate;

    private String coins;//带单币种
    private Integer followerLever;//级别：  1：初级  2：高级
    private Integer tranCount;//交易笔数
    private Integer traderCategory;//0：合约跟单   1：外汇股票等衍生品跟单
    private String  avatar;
    private String  introduction;//项目描述--向跟单社区介绍自己
    private String  account;
    private BigDecimal  pledge;//押金

    private String  remarks;//备注

    private Date  blockDate;//拉黑时间


}
