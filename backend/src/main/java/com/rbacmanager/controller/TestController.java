package com.rbacmanager.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 * 提供测试接口
 */
@RestController
@RequestMapping("/test")
public class TestController {

    /**
     * 测试登录状态接口
     * 用于验证登录状态
     * @return 包含当前登录用户信息的响应
     */
    @GetMapping("/auth")
    public ResponseEntity<Map<String, Object>> testAuth() {
        // 获取当前认证信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // 获取用户详情
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 构建响应
        Map<String, Object> response = new HashMap<>();
        response.put("message", "登录状态验证成功！");
        response.put("username", userDetails.getUsername());
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }

}