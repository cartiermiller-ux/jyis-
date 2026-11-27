package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("wallet_address")
public class WalletAddress implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String coin;

    private String address;

    private Date createTime;

    private Long uid;

    private String uploadPic;

    private Date updatedAt;

    private Date createdAt;

    private String lianType;

    private String notes;

}
