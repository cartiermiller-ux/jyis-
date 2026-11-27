package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@TableName("member_application")
public class MemberApplication implements Serializable {
    @TableField(exist = false)
    private Member member;

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer auditStatus;

    private Date createTime;

    private String idCard;

    private String identityCardImgFront;

    private String identityCardImgInHand;

    private String identityCardImgReverse;

    private String realName;

    private String rejectReason;

    private LocalDateTime updateTime;

    private Long memberId;
    private String account;
}
