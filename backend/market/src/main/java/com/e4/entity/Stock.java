package com.e4.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;


@Getter
@Setter
@TableName("lc_product")
public class Stock implements Serializable {
    private static final long serialVersionUID = -311520173745891215L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String title;
    private String code;

    private String open;
    private String close;
    private String high;
    private String low;

    private String openCloseYmd;//yyyy-mm-dd

    private String volume;

    private Integer time;

    private String chg;

    private Integer isForex;//0 股票  1：外汇 2：期货

}
