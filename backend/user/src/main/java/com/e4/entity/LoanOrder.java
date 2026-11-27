package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
@TableName("loan_order")
public class LoanOrder {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer day;

    private Double amount;
    private Date createdate;
    private Date auditdate;

    private String  account;
    private Long uid;

    private Double  totalinterest;

    private Double interestrate;

    private Double repaymentrequired;//需还款

    private String  allowtime;
    private String  repaymentdate;



    private Integer status;//0 待审核 1:审核通过 7：驳回
}
