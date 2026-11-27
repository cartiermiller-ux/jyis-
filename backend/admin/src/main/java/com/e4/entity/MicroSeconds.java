package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@TableName("micro_seconds")
public class MicroSeconds implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * ??
     */
    private Integer seconds;

    /**
     * ??:0.??,1.??
     */
    private Byte status;

    /**
     * ???
     */
    private BigDecimal profitRatio;

    /**
     * ????
     */
    private BigDecimal minAmount;

    /**
     * ???
     */
    private BigDecimal lossRatio;

    private Date createdAt;

    private Date updatedAt;

    private BigDecimal maxAmount;
}
