package com.rbacmanager.service;

/**
 * 文件权限服务接口
 */
public interface FilePermissionService {

    /**
     * 检查用户是否对文件拥有特定权限
     * @param userId 用户ID
     * @param fileId 文件ID
     * @param permCode 权限编码
     * @return 是否拥有权限
     */
    boolean hasPermission(Long userId, Long fileId, String permCode);

}