package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class Follow implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long userId;//关联用户表id

    private Integer tranNumber;//累计交易笔数
    private Integer followersNumber;//跟随人数
    private Integer type;
    private BigDecimal incomeAmount;//盈亏
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
    private Double singleOpeningAmount;
    private Double total_investment_amount;
    private Double daily_investment_limit;
    private Integer lever_type;
    private Double lever_num;
    private BigDecimal balance;
    private BigDecimal gains_losses;
    private BigDecimal pre_deducted_profit;
    private BigDecimal dividend_settled;
}
