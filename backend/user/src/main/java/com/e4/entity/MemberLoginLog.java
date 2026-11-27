package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@TableName("t_member_login_log")
public class MemberLoginLog implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Date createDate;
    private Long uid;
    private String ip;
    private String account;
}
