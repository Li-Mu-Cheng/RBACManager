package com.rbacmanager.security;

import com.rbacmanager.model.User;
import com.rbacmanager.service.FilePermissionService;
import com.rbacmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

/**
 * 文件权限校验组件
 * 用于 @PreAuthorize 调用，检查当前登录用户是否对某个文件拥有特定权限
 */
@Component("filePermission")
public class FilePermissionChecker {

    @Autowired
    private FilePermissionService filePermissionService;

    @Autowired
    private UserService userService;

    /**
     * 检查当前登录用户是否对文件拥有特定权限
     * @param fileId 文件ID
     * @param permCode 权限编码
     * @return 是否拥有权限
     */
    public boolean hasPermission(Long fileId, String permCode) {
        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }

        // 获取用户ID
        Long userId = getCurrentUserId(authentication);
        if (userId == null) {
            return false;
        }

        // 调用权限服务检查权限
        return filePermissionService.hasPermission(userId, fileId, permCode);
    }

    /**
     * 从认证信息中获取当前登录用户ID
     * @param authentication 认证信息
     * @return 用户ID
     */
    private Long getCurrentUserId(Authentication authentication) {
        Object principal = authentication.getPrincipal();
        if (principal instanceof UserDetails) {
            // 从 UserDetails 中获取用户名
            String username = ((UserDetails) principal).getUsername();
            // 根据用户名查询用户ID
            User user = userService.findByUsername(username);
            if (user != null) {
                return user.getId();
            }
        }
        return null;
    }

}