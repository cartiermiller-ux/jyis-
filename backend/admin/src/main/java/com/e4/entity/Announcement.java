package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
public class Announcement implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String content;

    private LocalDateTime createTime;

    private String imgUrl;

    private Boolean isShow;

    private String isTop;

    private Integer sort;

    private String title;

    private String lang;

    private Integer announcementClassification;

    private Integer adminId;

    private LocalDateTime updateTime;

    private String username;

    private Date createDate;

    private Long updateBy;

    private Date updateDate;

    private Long createBy;
}
