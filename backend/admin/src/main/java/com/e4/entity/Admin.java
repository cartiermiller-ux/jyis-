package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Admin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String avatar;

    private String email;

    private Integer enable;

    private String lastLoginIp;

    private Date lastLoginTime;

    private String mobilePhone;

    private String password;

    private String qq;

    private String realName;

    private Long roleId;

    private Integer status;

    private String username;

    private Long departmentId;

    private String permission;

    private String token;

    private String googleKey;

    private String remark;

    private Date createDate;
}
