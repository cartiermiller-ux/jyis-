package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
@Getter
@Setter
@TableName("c2c_currency")
public class C2cCurrency implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String currency;

    private Short status;

    private LocalDateTime createDate;
}
