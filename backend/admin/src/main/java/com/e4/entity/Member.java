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

/**
 * <p>
 * 
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-29
 */
@Getter
@Setter
@TableName("t_member")
public class Member implements Serializable {
    private BigDecimal totalProfitLoss;//累计盈亏

    private Integer  futureTrader;//合约交易员
    private Integer  forexTrader;//外汇交易员
    private Integer  c2cMerchant;

    private String  familyName;
    private String  givenName;
    private String  country;
    private String accountType;
    private String postalcode;
    private String income;//收入来源
    private String job;
    private String netassets;
    private String  tranType;
    private String currency;
    private String reference;
    private String idType;

    private Integer leverage;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String qrCodeUrl;

    private Integer appealSuccessTimes;

    private Integer appealTimes;

    private Date applicationTime;

    private String avatar;

    private String bank;

    private String branch;

    private String cardNo;

    private LocalDateTime certifiedBusinessApplyTime;

    private LocalDateTime certifiedBusinessCheckTime;

    private Integer certifiedBusinessStatus;

    private String email;

    private Integer firstLevel;

    private LocalDateTime googleDate;

    private String googleKey;

    private Integer googleState;

    private String idNumber;

    private Long inviterId;

    private String jyPassword;

    private LocalDateTime lastLoginTime;

    private String city;

    private String district;

    private String province;

    private Integer loginCount;

    private String margin;

    private Integer memberLevel;

    private String mobilePhone;

    private String password;

    private String promotionCode;

    private Integer publishAdvertise;

    private String realName;

    private Integer realNameStatus;

    private LocalDateTime registrationTime;

    private String salt;

    private Integer secondLevel;

    private Boolean signInAbility;

    private Integer status;

    private String superPartner;

    private Integer thirdLevel;

    private String token;

    private LocalDateTime tokenExpireTime;

    private Integer transactionStatus;

    private Integer transactions;

    private String username;

    private String qrWeCodeUrl;

    private String local;

    private Integer jifen;

    private Short qd7;

    private Short qd30;

    private Integer level;

    private Integer isTrader;

    private String ip;

    private String memo;

    private BigDecimal balance;

    private String wechat;

    private String address;

    /**
     * 今日收益,0点后自动清0
     */
    private BigDecimal todayProfit;

    private Integer controlVal;

}
