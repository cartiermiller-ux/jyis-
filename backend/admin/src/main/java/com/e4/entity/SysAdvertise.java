package com.e4.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("sys_advertise")
public class SysAdvertise {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String serialNumber;//编
    //系统广告名称
    private String name;

    //系统广告位置
    //广告投放位置,默认是首页轮播图
    private Integer location;//广告位置

    //广告所属语言,zh  en等
    private String lang;//广告语言


    //开始时间
    private String startTime;//开始时间


    //结束时间
    private String endTime;//结束时间

    //轮播图图片地址
    private String url;

    /**
     * 图片链接url
     */
    //点击图片链接地址
    private String linkUrl;


    private String remark;

    //状态不得为空
    private Integer status;

    private Date createTime;

    private String content;

    private String author;

    private int sort = 0 ;
}
