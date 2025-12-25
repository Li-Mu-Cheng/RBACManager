package com.rbacmanager.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JWT 认证过滤器
 * 用于验证请求中的 JWT Token
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Value("${jwt.prefix}")
    private String jwtPrefix;

    @Value("${jwt.header}")
    private String jwtHeader;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            // 从请求头中获取 Token
            String token = getTokenFromRequest(request);

            // 验证 Token 是否有效
            if (StringUtils.hasText(token) && jwtTokenProvider.validateToken(token)) {
                // 从 Token 中获取用户ID
                Long userId = jwtTokenProvider.getUserIdFromToken(token);

                // 根据用户ID加载用户详情
                UserDetails userDetails = userDetailsService.loadUserById(userId);

                // 创建认证对象
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());

                // 设置认证详情
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // 将认证对象设置到 SecurityContext 中
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception ex) {
            // 认证失败，清空 SecurityContext
            SecurityContextHolder.clearContext();
        }

        // 继续执行过滤链
        filterChain.doFilter(request, response);
    }

    /**
     * 从请求头中获取 Token
     * @param request HTTP 请求
     * @return JWT Token
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        // 从请求头中获取认证信息
        String bearerToken = request.getHeader(jwtHeader);

        // 检查认证信息是否以指定前缀开头
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(jwtPrefix)) {
            // 返回去除前缀后的 Token
            return bearerToken.substring(jwtPrefix.length());
        }

        return null;
    }

}