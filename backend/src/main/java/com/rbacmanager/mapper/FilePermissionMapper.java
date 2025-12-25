package com.rbacmanager.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 文件权限数据访问接口
 */
@Mapper
public interface FilePermissionMapper {

    /**
     * 检查用户是否直接拥有文件权限
     * @param userId 用户ID
     * @param fileId 文件ID
     * @param permCode 权限编码
     * @return 权限数量
     */
    int checkUserFilePermission(@Param("userId") Long userId, @Param("fileId") Long fileId, @Param("permCode") String permCode);

    /**
     * 检查用户所属角色是否拥有文件权限
     * @param userId 用户ID
     * @param fileId 文件ID
     * @param permCode 权限编码
     * @return 权限数量
     */
    int checkRoleFilePermission(@Param("userId") Long userId, @Param("fileId") Long fileId, @Param("permCode") String permCode);

    /**
     * 检查用户是否拥有文件权限（包括直接权限和角色权限）
     * @param userId 用户ID
     * @param fileId 文件ID
     * @param permCode 权限编码
     * @return 权限数量
     */
    int checkFilePermission(@Param("userId") Long userId, @Param("fileId") Long fileId, @Param("permCode") String permCode);

}