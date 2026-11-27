package com.e4.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class ForexVO implements Serializable {
    private String  kline;

    private Integer forex;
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
    private String bidChg;
    private String askChg;

    private Double bidPrice;
    private Double askPrice;

    private Double bidOpen;
    private Double askOpen;


    private Integer spread;
    private Integer digits;
}
