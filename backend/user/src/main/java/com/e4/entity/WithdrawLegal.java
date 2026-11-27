package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("withdraw_legal")
public class WithdrawLegal {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String legal;
    private Double minamount;
    private Double maxamount;
    private Double ratio;
    private Double usdratio;
    private Integer status;
    private Date createdate;
    private Date updatedate;
}
