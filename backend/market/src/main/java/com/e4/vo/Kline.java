package com.e4.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class Kline implements Serializable {
    private String kline;
    private String symbol;
}
