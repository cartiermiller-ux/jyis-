package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@TableName("bankcard")
public class Bankcard  implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String bankName;
    private String bankAccount;
    private String realName;
    private String alipayAccount;
    private String alipay_collect;
    private String wechatNickname;
    private String wechatAccount;

    private String whatsapp;
    private Long createTime;
    private String lineAccount;
    private String email;
    private String address;

    private String  swift;
    private String  legal;
}
