package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("loan_product")
public class LoanProduct {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer day;
    private Integer freeday;
    private Double interestrate;
    private Double penaltyrate;
    private Double minamount;
    private Double maxamount;
    private Date createdate;

    private Integer isdel;
}
