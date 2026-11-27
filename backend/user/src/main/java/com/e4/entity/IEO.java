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
@TableName("ieo")
public class IEO {
    private String  content;
    private Integer day;

    private Integer timeStatus;

    private Double surplus2;
    private Double percentage2;

    @Transient
    private BigDecimal userBalance;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer  full;

    private String projectName;
    BigDecimal allCount;
    private BigDecimal price;
    private Integer buyLimit;
    private BigDecimal min;
    private BigDecimal max;
    private String startTime;
    private String endTime;

    private Integer zqMin;
    private Integer zqMax;
    private BigDecimal zqBili;
    private Date createTime;

    @Transient
    private Double alreadySoldCnt;
    private String coin;
    private Integer hasJiesuan;
}
