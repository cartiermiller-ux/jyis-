package com.e4.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class BIBKline {
    private long time;
    private BigDecimal close;
    private BigDecimal   open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal volume;
    private String symbol;
    private Date  createDate;

    private Integer control;

    private String period;

    private String timeStr;

    private String  controlType;


}
