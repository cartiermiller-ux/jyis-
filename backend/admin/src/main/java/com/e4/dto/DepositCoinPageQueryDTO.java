package com.e4.dto;

import lombok.Data;

@Data
public class DepositCoinPageQueryDTO {
    private long page;
    private long pageSize;
    private String orderNo;
    private String account;

    private String fromDate;
    private String endDate;

    private Integer status;
}
