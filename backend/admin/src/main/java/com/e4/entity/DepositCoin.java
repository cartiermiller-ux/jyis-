package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("deposit_coin")
public class DepositCoin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Long userId;

    private String phone;


    private String address;


    private BigDecimal money;


    private Integer state;


    private String voucher;


    private Integer currency;


    private BigDecimal twd;

    private LocalDateTime createdAt;

    private String updatedAt;

    private Short dianhui;

    private String cashtype;

    private String truename;

    private String usdtType;

    private Integer status;

    private String orderNo;

    private String lang;

    /**
     * 审核人
     */
    private String auditUser;

    private String hash6;

    /**
     * 账变前
     */
    private BigDecimal beforeval;

    /**
     * 账变后
     */
    private BigDecimal afterval;

    private String memo;
}
