package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("lock_mining_order")
public class LockMiningOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long memberId;

    private Integer productId;


    private String fromCoinName;


    private String toCoinName;


    private Integer day;

    private BigDecimal rate;


    private BigDecimal money;

    /**
     * 累加利息总额
     */
    private BigDecimal profit;


    private Byte status;


    private Long updatedAt;


    private Long createdAt;


    private Long completeAt;

    private String level;

    private LocalDateTime createDate;

    /**
     * 上级用户
     */
    private Integer parentId;

    private String parentAccount;

    private String hash;

    private Integer tranType;

    private LocalDateTime completeDate;

    private Short isReward;

    private Short settlement;

    private String remark;

    private String memberAccount;

    /**
     * 已经获得的利息
     */
    private BigDecimal interest;

    private String userName;
}
