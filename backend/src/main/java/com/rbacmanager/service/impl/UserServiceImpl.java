package com.rbacmanager.service.impl;

import com.rbacmanager.mapper.UserMapper;
import com.rbacmanager.model.Permission;
import com.rbacmanager.model.Role;
import com.rbacmanager.model.User;
import com.rbacmanager.service.PermissionService;
import com.rbacmanager.service.RoleService;
import com.rbacmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public List<Role> findRolesByUserId(Long userId) {
        return roleService.findRolesByUserId(userId);
    }

    @Override
    public List<Permission> findPermissionsByUserId(Long userId) {
        return permissionService.findPermissionsByUserId(userId);
    }

}