package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@TableName("wallet_log")
public class WalletLog implements Serializable {
    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long orderId;//关联订单ID
    private String beforeBalance;
    private String changeVal;
    private String afterBalance;
    private String memo;
    private Date createTime;
    private String enMemo;
    private String orderNo;
    private String account;
    private String businessType;//'业务类型',
    private String coin;

    private Integer  catid;//1:资金  2：现货  3：合约  4：秒合约 5：理财
}
