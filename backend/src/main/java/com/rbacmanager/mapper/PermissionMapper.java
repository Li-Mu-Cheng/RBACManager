package com.rbacmanager.mapper;

import com.rbacmanager.model.Permission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 权限数据访问接口
 */
@Mapper
public interface PermissionMapper {

    /**
     * 根据权限ID查询权限
     * @param id 权限ID
     * @return 权限信息
     */
    Permission findById(@Param("id") Long id);

    /**
     * 根据权限编码查询权限
     * @param permCode 权限编码
     * @return 权限信息
     */
    Permission findByPermCode(@Param("permCode") String permCode);

    /**
     * 查询所有权限
     * @return 权限列表
     */
    List<Permission> findAll();

    /**
     * 查询角色的所有权限
     * @param roleId 角色ID
     * @return 权限列表
     */
    List<Permission> findPermissionsByRoleId(@Param("roleId") Long roleId);

    /**
     * 查询用户的所有权限
     * @param userId 用户ID
     * @return 权限列表
     */
    List<Permission> findPermissionsByUserId(@Param("userId") Long userId);

}