package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
@Getter
@Setter
@TableName("withdraw_record")
public class WithdrawRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String address;

    /**
     * 预计到账数量
     */
    private BigDecimal arrivedAmount;

    private Integer canAutoWithdraw;

    private Date createTime;

    private Date dealTime;

    /**
     * 手续费
     */
    private BigDecimal fee;

    private Integer isAuto;

    private Long memberId;

    private String remark;

    private Integer status;

    /**
     * 申请总数量
     */
    private BigDecimal totalAmount;

    private String transactionNumber;

    private Long adminId;

    private String coinId;

    private String memberWallet;

    private String chainName;

    private String coinName;

    private Integer agentId;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 审核人
     */
    private String auditUsername;

    private Integer auditBy;

    private BigDecimal beforeBalance;

    private BigDecimal afterBalance;

    private String currency;

    private String account;
}
