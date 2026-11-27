package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
@Getter
@Setter
@TableName("c2c_info")
public class C2cInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer merchantId;

    private BigDecimal minAmount;

    private BigDecimal maxAmount;

    private LocalDateTime createDate;

    private String payMethod;

    private BigDecimal totalAmount;

    private String currency;
}
