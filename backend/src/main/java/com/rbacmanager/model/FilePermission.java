package com.rbacmanager.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 文件权限实体类
 * 对应数据库表 sys_file_permission
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilePermission {

    /**
     * 文件权限ID
     */
    private Long id;

    /**
     * 文件ID
     */
    private Long fileId;

    /**
     * 主体类型：USER-用户，ROLE-角色
     */
    private String subjectType;

    /**
     * 主体ID（用户ID或角色ID）
     */
    private Long subjectId;

    /**
     * 权限ID
     */
    private Long permissionId;

}