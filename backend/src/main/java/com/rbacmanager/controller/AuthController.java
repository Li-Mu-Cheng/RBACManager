package com.rbacmanager.controller;

import com.rbacmanager.dto.LoginDto;
import com.rbacmanager.model.User;
import com.rbacmanager.security.JwtTokenProvider;
import com.rbacmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器
 * 处理登录请求和测试登录状态
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserService userService;

    /**
     * 用户登录接口
     * @param loginDto 登录请求参数
     * @return 包含 JWT Token 的响应
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginDto loginDto) {
        // 创建认证令牌
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                loginDto.getUsername(), loginDto.getPassword());

        // 进行认证
        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        // 将认证信息设置到 SecurityContext 中
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 获取用户详情
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 根据用户名查询用户信息
        User user = userService.findByUsername(userDetails.getUsername());

        // 生成 JWT Token
        String token = jwtTokenProvider.generateToken(user.getId());

        // 构建响应
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("username", userDetails.getUsername());

        return ResponseEntity.ok(response);
    }

    /**
     * 测试登录状态接口
     * @return 包含当前登录用户信息的响应
     */
    @GetMapping("/test")
    public ResponseEntity<Map<String, Object>> testAuth() {
        // 获取当前认证信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // 获取用户详情
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 构建响应
        Map<String, Object> response = new HashMap<>();
        response.put("message", "认证成功！");
        response.put("username", userDetails.getUsername());
        response.put("authorities", userDetails.getAuthorities());

        return ResponseEntity.ok(response);
    }

}