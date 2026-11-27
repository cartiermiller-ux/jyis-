package com.e4.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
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
@TableName("admin_role_permission")
public class AdminRolePermission implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long roleId;

    private Long ruleId;
}
