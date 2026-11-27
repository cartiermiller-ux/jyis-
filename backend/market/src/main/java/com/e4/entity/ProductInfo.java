package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("product_info")
public class ProductInfo {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String  productTitle;
    private String  productCode;
    private String  abbr;
    private Integer forex;
}
