package com.rbacmanager.controller;

import com.rbacmanager.model.Permission;
import com.rbacmanager.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 权限控制器
 * 提供权限管理的 RESTful 接口
 */
@RestController
@RequestMapping("/permissions")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 获取所有权限
     * @return 权限列表
     */
    @GetMapping
    public ResponseEntity<List<Permission>> findAll() {
        List<Permission> permissions = permissionService.findAll();
        return ResponseEntity.ok(permissions);
    }

    /**
     * 根据权限ID获取权限
     * @param id 权限ID
     * @return 权限信息
     */
    @GetMapping("/{id}")
    public ResponseEntity<Permission> findById(@PathVariable Long id) {
        Permission permission = permissionService.findById(id);
        return ResponseEntity.ok(permission);
    }

    /**
     * 根据权限编码获取权限
     * @param permCode 权限编码
     * @return 权限信息
     */
    @GetMapping("/code/{permCode}")
    public ResponseEntity<Permission> findByPermCode(@PathVariable String permCode) {
        Permission permission = permissionService.findByPermCode(permCode);
        return ResponseEntity.ok(permission);
    }

    /**
     * 查询角色的所有权限
     * @param roleId 角色ID
     * @return 权限列表
     */
    @GetMapping("/role/{roleId}")
    public ResponseEntity<List<Permission>> findPermissionsByRoleId(@PathVariable Long roleId) {
        List<Permission> permissions = permissionService.findPermissionsByRoleId(roleId);
        return ResponseEntity.ok(permissions);
    }

    /**
     * 查询用户的所有权限
     * @param userId 用户ID
     * @return 权限列表
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Permission>> findPermissionsByUserId(@PathVariable Long userId) {
        List<Permission> permissions = permissionService.findPermissionsByUserId(userId);
        return ResponseEntity.ok(permissions);
    }

}