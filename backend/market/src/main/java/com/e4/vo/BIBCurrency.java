package com.e4.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BIBCurrency {

    private BigDecimal close;
    private BigDecimal   open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal volume;
    private String symbol;

    private String timeStr;
}
