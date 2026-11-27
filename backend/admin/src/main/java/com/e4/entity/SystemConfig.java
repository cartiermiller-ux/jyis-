package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("system_config")
public class SystemConfig {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String logo;

    private String title;

}