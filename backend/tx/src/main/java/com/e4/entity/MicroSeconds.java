package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("micro_seconds")
public class MicroSeconds implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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
    private Double profitRatio;

    /**
     * ????
     */
    private BigDecimal minAmount;

    /**
     * ???
     */
    private Double lossRatio;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private BigDecimal maxAmount;
}
