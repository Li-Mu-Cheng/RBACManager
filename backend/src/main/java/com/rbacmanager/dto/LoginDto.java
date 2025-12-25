package com.rbacmanager.dto;

import lombok.Data;

/**
 * 登录请求数据传输对象
 */
@Data
public class LoginDto {

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

}