package com.e4.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class C2cOrderVO  implements Serializable {
    private Long id;
    private Long createTime;
    private double amount;
    private Long endTime;
}
