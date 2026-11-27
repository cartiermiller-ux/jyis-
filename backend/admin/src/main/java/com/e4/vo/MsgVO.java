package com.e4.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
@Data
public class MsgVO{
    private Long id;
    private Long senderId;
    private Long receiverId;
    private String title;
    private String content;
    private Date sendTime;
    private Boolean isRead;

    private Integer broadcast;//广播
    private Long receiverId2;
    private Long receiverId3;
    private Long receiverId4;

}
