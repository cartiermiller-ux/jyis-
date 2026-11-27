package com.e4.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class BIBCoin implements Serializable {
    private String  kline;



    private Long id;
    private String logo;
    private String currencyName;
    private BigDecimal close;
    private BigDecimal open;
    private double change;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal volume;

    private String cloneName;

    private String symbol;
    private BigDecimal chg = BigDecimal.ZERO.setScale(2);

    private BigDecimal turnover= BigDecimal.ZERO;

    private BigDecimal lastDayClose = BigDecimal.ZERO;

    private BigDecimal usdRate;
    //基币对usd的汇率
    private BigDecimal baseUsdRate;
    // 交易區
    private int zone;


}
