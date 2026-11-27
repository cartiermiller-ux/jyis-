package com.e4.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("messages")
public class Message {
    private Long id;
    private Long senderId;
    private Long receiverId;
    private String title;
    private String content;
    private Date sendTime;
    private Boolean isRead;

    private String email;
}