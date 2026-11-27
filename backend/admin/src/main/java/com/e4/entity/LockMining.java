package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@TableName("lock_mining")
public class LockMining implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;


    private String fromCoinName;


    private Integer toCoinName;

    private String title;

    private BigDecimal money;


    private BigDecimal rate;

    private Integer day;


    private Byte status;


    private String remark;

    private Integer createdAt;

    private Integer updatedAt;

    private String number;


    private BigDecimal minMoney;


    private BigDecimal maxMoney;


    private BigDecimal rateMax;


    private BigDecimal adanceRedeemFalsify;


    private BigDecimal adanceRedeemCredit;

    private String entitle;

    private String hktitle;

    private Integer updateBy;

    private Date createDate;

    private Date updateDate;

    private Integer tranType;

    private Integer createBy;
}
