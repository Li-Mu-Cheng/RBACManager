package com.rbacmanager.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 权限实体类
 * 对应数据库表 sys_permission
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {

    /**
     * 权限ID
     */
    private Long id;

    /**
     * 权限编码
     */
    private String permCode;

    /**
     * 权限名称
     */
    private String permName;

}