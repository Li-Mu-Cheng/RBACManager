package com.rbacmanager.controller;

import com.rbacmanager.model.Role;
import com.rbacmanager.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 角色控制器
 * 提供角色管理的 RESTful 接口
 */
@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 获取所有角色
     * @return 角色列表
     */
    @GetMapping
    public ResponseEntity<List<Role>> findAll() {
        List<Role> roles = roleService.findAll();
        return ResponseEntity.ok(roles);
    }

    /**
     * 根据角色ID获取角色
     * @param id 角色ID
     * @return 角色信息
     */
    @GetMapping("/{id}")
    public ResponseEntity<Role> findById(@PathVariable Long id) {
        Role role = roleService.findById(id);
        return ResponseEntity.ok(role);
    }

    /**
     * 根据角色编码获取角色
     * @param roleCode 角色编码
     * @return 角色信息
     */
    @GetMapping("/code/{roleCode}")
    public ResponseEntity<Role> findByRoleCode(@PathVariable String roleCode) {
        Role role = roleService.findByRoleCode(roleCode);
        return ResponseEntity.ok(role);
    }

    /**
     * 查询用户的所有角色
     * @param userId 用户ID
     * @return 角色列表
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Role>> findRolesByUserId(@PathVariable Long userId) {
        List<Role> roles = roleService.findRolesByUserId(userId);
        return ResponseEntity.ok(roles);
    }

}