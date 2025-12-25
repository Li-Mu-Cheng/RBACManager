package com.rbacmanager.security;

import com.rbacmanager.model.Permission;
import com.rbacmanager.model.User;
import com.rbacmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户详情服务实现类
 * 用于从数据库中加载用户信息
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 根据用户名查询用户
        User user = userService.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在：" + username);
        }

        // 获取用户的所有权限
        List<Permission> permissions = userService.findPermissionsByUserId(user.getId());

        // 构建权限列表
        List<GrantedAuthority> authorities = buildAuthorities(permissions);

        // 构建 UserDetails 对象
        return org.springframework.security.core.userdetails.User.builder()
                // 设置用户名
                .username(user.getUsername())
                // 设置密码
                .password(user.getPassword())
                // 设置账号是否启用
                .disabled(user.getStatus() == 0)
                // 设置账号是否过期
                .accountExpired(false)
                // 设置账号是否锁定
                .accountLocked(false)
                // 设置凭证是否过期
                .credentialsExpired(false)
                // 设置权限列表
                .authorities(authorities)
                // 构建 UserDetails 对象
                .build();
    }

    /**
     * 根据用户ID加载用户详情
     * @param userId 用户ID
     * @return UserDetails 对象
     */
    public UserDetails loadUserById(Long userId) {
        // 根据用户ID查询用户
        User user = userService.findById(userId);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在：" + userId);
        }

        // 获取用户的所有权限
        List<Permission> permissions = userService.findPermissionsByUserId(user.getId());

        // 构建权限列表
        List<GrantedAuthority> authorities = buildAuthorities(permissions);

        // 构建 UserDetails 对象
        return org.springframework.security.core.userdetails.User.builder()
                // 设置用户名
                .username(user.getUsername())
                // 设置密码
                .password(user.getPassword())
                // 设置账号是否启用
                .disabled(user.getStatus() == 0)
                // 设置账号是否过期
                .accountExpired(false)
                // 设置账号是否锁定
                .accountLocked(false)
                // 设置凭证是否过期
                .credentialsExpired(false)
                // 设置权限列表
                .authorities(authorities)
                // 构建 UserDetails 对象
                .build();
    }

    /**
     * 构建权限列表
     * @param permissions 权限列表
     * @return 权限列表
     */
    private List<GrantedAuthority> buildAuthorities(List<Permission> permissions) {
        List<GrantedAuthority> authorities = new ArrayList<>();
        for (Permission permission : permissions) {
            // 将权限编码作为权限
            authorities.add(new SimpleGrantedAuthority(permission.getPermCode()));
        }
        return authorities;
    }

}