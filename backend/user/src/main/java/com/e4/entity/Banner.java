package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("banner")
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("serial_number")
    private String serialNumber;

    private String author;

    private String content;

    private LocalDateTime createTime;

    private String endTime;

    private String linkUrl;

    private String name;

    private String remark;

    private Integer sort;

    private String startTime;

    private Integer status;

    private Integer sysAdvertiseLocation;

    private String url;

    private String lang;
}
