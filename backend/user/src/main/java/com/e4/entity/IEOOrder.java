package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Transient;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@TableName("ieo_order")
public class IEOOrder {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long shengouId;

    private Long memberId;

    private BigDecimal buyCount;
    private BigDecimal price;
    private Date createTime;
    private BigDecimal lockedAmount;

    private Double qz;//权重

    @Transient
    private String projectName;
    @Transient
    BigDecimal allCount;
    @Transient
    private Double alreadySoldCnt;
    private String coin;

    @Transient
    private Integer buyLimit;
    @Transient
    private BigDecimal min;
    @Transient
    private BigDecimal max;
    @Transient
    private String startTime;
    @Transient
    private String endTime;
    @Transient
    private Integer zqMin;
    @Transient
    private Integer zqMax;
    @Transient
    private BigDecimal zqBili;


}
