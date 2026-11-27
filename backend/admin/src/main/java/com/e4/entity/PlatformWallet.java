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
@TableName("platform_wallet")
public class PlatformWallet implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String name;

    /**
     * ERC20地址
     */
    private String tokenAddress;
    private String chainName;

    private String tokenAddress1;
    private String chainName1;

    private String tokenAddress2;
    private String chainName2;

    private String tokenAddress3;
    private String chainName3;

    private String tokenAddress4;
    private String chainName4;


    private String chainType;



    private String contractAddress;

    private String logo;

    private String qrcode;

    private Date createDate;

    private Long createBy;

    private String remark;

    private Integer status;

    private Integer precisionVal;

    private BigDecimal minVal;
}
