package com.rbacmanager.service;

import com.rbacmanager.model.Role;

import java.util.List;

/**
 * 角色服务接口
 */
public interface RoleService {

    /**
     * 根据角色ID查询角色
     * @param id 角色ID
     * @return 角色信息
     */
    Role findById(Long id);

    /**
     * 根据角色编码查询角色
     * @param roleCode 角色编码
     * @return 角色信息
     */
    Role findByRoleCode(String roleCode);

    /**
     * 查询所有角色
     * @return 角色列表
     */
    List<Role> findAll();

    /**
     * 查询用户的所有角色
     * @param userId 用户ID
     * @return 角色列表
     */
    List<Role> findRolesByUserId(Long userId);

}