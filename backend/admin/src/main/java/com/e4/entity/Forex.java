package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@TableName("t_forex")
public class Forex implements Serializable {
    private Date createDate;
    private Integer spread;//点差
    private Integer digits;//保留几位小数

    private String openCloseYmd;

    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     *  产品代码
     */
    private String code;

    /**
     * 标题
     */
    private String title;

    private String close;

    private String volume;

    private Integer recommend;

    /**
     * 各种货币的图片
     */
    private String img;

    /**
     * 波动最小值
     */
    //private String pointLow;

    /**
     * 波动最大值
     */
    //private String pointTop;

    /**
     * 随机波动范围
     */
    private String rands;

    private BigDecimal protime1;

    private BigDecimal protime2;

    private BigDecimal protime3;

    private BigDecimal protime4;

    private String proscale1;

    private String proscale2;

    private String proscale3;

    private String proscale4;

    private String lossrate1;

    private String lossrate2;

    private String lossrate3;

    private String lossrate4;

    /**
     * 开启交易时间
     */
    private String opentime1;

    private String opentime2;

    private String opentime3;

    private String opentime4;

    private String opentime5;

    private String opentime6;

    private String opentime7;

    /**
     * 备注
     */
    private String content;

    private String price;

    private String open;

    private String high;

    private String low;

    private String diff;

    private String diffRate;

    private Integer updateTime;

    /**
     * 是否开启
     */
    private Integer isDeal;

    private Integer isopen;

    private Integer sort;

    /**
     * 添加时间
     */
    private Integer time;

    private Integer isdelete;

    /**
     * 1：开启，0关闭
     */
    private Integer iskq;

    /**
     * 前台显示盈亏比
     */
    private Integer showps;

    private Integer showps2;

    private String upps;

    private String downps;

    private Integer category;

    private String chg;

    private String cloneName;

    private Short isForex;
}
