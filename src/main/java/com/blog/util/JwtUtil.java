package com.blog.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JWT工具类
 *
 * @author blog
 * @since 2024-05-04
 */
@Component
public class JwtUtil {

    /**
     * 从配置文件中读取JWT密钥
     */
    @Value("${jwt.secret}")
    private String secret;

    /**
     * 从配置文件中读取JWT过期时间（毫秒）- 后台用户
     */
    @Value("${jwt.expiration}")
    private Long expiration;
    
    /**
     * 从配置文件中读取前台用户JWT过期时间（毫秒）
     */
    @Value("${jwt.frontend-expiration}")
    private Long frontendExpiration;

    /**
     * 生成JWT令牌 - 后台用户（默认过期时间）
     *
     * @param username 用户名
     * @param roles    角色列表
     * @param permissions 权限列表
     * @return JWT令牌
     */
    public String generateToken(String username, List<String> roles, List<String> permissions) {
        return generateTokenWithExpiration(username, roles, permissions, expiration);
    }
    
    /**
     * 生成JWT令牌 - 前台用户（使用前台用户过期时间）
     *
     * @param username 用户名
     * @param roles    角色列表
     * @param permissions 权限列表
     * @return JWT令牌
     */
    public String generateFrontendToken(String username, List<String> roles, List<String> permissions) {
        return generateTokenWithExpiration(username, roles, permissions, frontendExpiration);
    }
    
    /**
     * 生成JWT令牌（指定过期时间）
     *
     * @param username 用户名
     * @param roles    角色列表
     * @param permissions 权限列表
     * @param expireTime 过期时间（毫秒）
     * @return JWT令牌
     */
    private String generateTokenWithExpiration(String username, List<String> roles, List<String> permissions, Long expireTime) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", roles);
        claims.put("permissions", permissions);

        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expireTime))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 解析JWT令牌
     *
     * @param token JWT令牌
     * @return JWT声明
     */
    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secret.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 从JWT令牌中获取用户名
     *
     * @param token JWT令牌
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        return parseToken(token).getSubject();
    }

    /**
     * 从JWT令牌中获取角色列表
     *
     * @param token JWT令牌
     * @return 角色列表
     */
    @SuppressWarnings("unchecked")
    public List<String> getRolesFromToken(String token) {
        return (List<String>) parseToken(token).get("roles");
    }

    /**
     * 从JWT令牌中获取权限列表
     *
     * @param token JWT令牌
     * @return 权限列表
     */
    @SuppressWarnings("unchecked")
    public List<String> getPermissionsFromToken(String token) {
        return (List<String>) parseToken(token).get("permissions");
    }

    /**
     * 验证JWT令牌是否过期
     *
     * @param token JWT令牌
     * @return 是否过期
     */
    public boolean isTokenExpired(String token) {
        return parseToken(token).getExpiration().before(new Date());
    }

    /**
     * 验证JWT令牌
     *
     * @param token    JWT令牌
     * @param username 用户名
     * @return 是否有效
     */
    public boolean validateToken(String token, String username) {
        String tokenUsername = getUsernameFromToken(token);
        return (tokenUsername.equals(username) && !isTokenExpired(token));
    }
}