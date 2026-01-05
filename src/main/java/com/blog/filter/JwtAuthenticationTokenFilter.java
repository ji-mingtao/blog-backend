package com.blog.filter;

import com.blog.util.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * JWT认证过滤器
 * 用于拦截请求并验证JWT令牌
 *
 * @author blog
 * @since 2024-05-04
 */
@Slf4j
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 获取请求头中的Authorization字段
        String authorizationHeader = request.getHeader("Authorization");

        // 检查是否存在Bearer令牌
        if (StringUtils.hasText(authorizationHeader) && authorizationHeader.startsWith("Bearer ")) {
            // 提取JWT令牌
            String token = authorizationHeader.substring(7);

            try {
                // 解析JWT令牌
                Claims claims = jwtUtil.parseToken(token);

                // 从JWT中获取用户名、角色和权限
                String username = claims.getSubject();
                
                // 安全地获取角色列表并进行类型检查
                List<String> roles = new ArrayList<>();
                Object rolesObj = claims.get("roles");
                if (rolesObj instanceof List<?>) {
                    for (Object roleObj : (List<?>) rolesObj) {
                        if (roleObj instanceof String) {
                            roles.add((String) roleObj);
                        }
                    }
                }
                
                // 安全地获取权限列表并进行类型检查
                List<String> permissions = new ArrayList<>();
                Object permissionsObj = claims.get("permissions");
                if (permissionsObj instanceof List<?>) {
                    for (Object permissionObj : (List<?>) permissionsObj) {
                        if (permissionObj instanceof String) {
                            permissions.add((String) permissionObj);
                        }
                    }
                }

                // 构建权限列表
                List<SimpleGrantedAuthority> authorities = new ArrayList<>();
                
                // 添加角色权限
                if (roles != null && !roles.isEmpty()) {
                    authorities.addAll(roles.stream()
                            .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                            .collect(Collectors.toList()));
                }
                
                // 添加功能权限
                if (permissions != null && !permissions.isEmpty()) {
                    authorities.addAll(permissions.stream()
                            .map(SimpleGrantedAuthority::new)
                            .collect(Collectors.toList()));
                }

                // 创建认证对象并设置到SecurityContext中
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        username, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } catch (Exception e) {
                log.error("JWT验证失败: {}", e.getMessage());
                SecurityContextHolder.clearContext();
            }
        }

        // 继续执行过滤器链
        filterChain.doFilter(request, response);
    }
}