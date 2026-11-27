package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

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

    private LocalDateTime createDate;

    private Integer updateBy;

    private LocalDateTime updateDate;

    private Integer createBy;
}
