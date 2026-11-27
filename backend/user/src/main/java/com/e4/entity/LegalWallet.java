package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("legal_wallet")
public class LegalWallet {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String coin;
    private String bankcode;
    private String bankaddress;
    private String swift;
    private String truename;//'收款人',
    private String bankaccount;
    private String memo;
}
