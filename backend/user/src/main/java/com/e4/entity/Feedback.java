package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@TableName("feedback")
public class Feedback  implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;


    private Date createTime;
    private String remark;

    private String title;

    private String  imgUrl;

    private String  contact;

    private Long memberId;

}
