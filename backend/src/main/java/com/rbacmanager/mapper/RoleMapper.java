package com.rbacmanager.mapper;

import com.rbacmanager.model.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色数据访问接口
 */
@Mapper
public interface RoleMapper {

    /**
     * 根据角色ID查询角色
     * @param id 角色ID
     * @return 角色信息
     */
    Role findById(@Param("id") Long id);

    /**
     * 根据角色编码查询角色
     * @param roleCode 角色编码
     * @return 角色信息
     */
    Role findByRoleCode(@Param("roleCode") String roleCode);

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
    List<Role> findRolesByUserId(@Param("userId") Long userId);

}