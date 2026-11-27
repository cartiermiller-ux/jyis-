package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("c2c_appeal")
public class C2cAppeal {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String img;
    private String content;
    private Long uid;
    private String account;//申诉人账号
    private Date createDate;
    private Long orderId;//申诉关联的订单id
}
