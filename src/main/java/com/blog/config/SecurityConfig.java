package com.blog.config;

import com.blog.filter.JwtAuthenticationTokenFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security配置类
 *
 * @author blog
 * @since 2024-05-04
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF保护
                .csrf(AbstractHttpConfigurer::disable)
                // 禁用表单登录
                .formLogin(AbstractHttpConfigurer::disable)
                // 禁用HTTP Basic认证
                .httpBasic(AbstractHttpConfigurer::disable)
                // 设置会话管理为无状态
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 配置授权规则
                .authorizeHttpRequests(authorize -> authorize
                        // 允许匿名访问接口文档地址
                        .requestMatchers("/doc.html", "/swagger-ui.html", "/swagger-ui/**","/swagger-resources/**", "/v3/api-docs/**").permitAll()
                        // 允许匿名访问的路径 - 前台
                        .requestMatchers("/api/frontend/login", "/api/frontend/register", "/api/frontend/forgot", "/api/frontend/reset", "/api/frontend/sms/code").permitAll()
                        // 允许匿名访问的路径 - 后台
                        .requestMatchers("/api/users/login", "/api/users/register").permitAll()
                        // 允许匿名访问的公共接口
                        .requestMatchers("/api/public/**").permitAll()
                        // 允许静态资源访问
                        .requestMatchers("/static/**", "/favicon.ico").permitAll()
                        // 前台接口不需要认证，不使用安全框架
                        .requestMatchers("/api/frontend/**").permitAll()
                        // 文件预览接口允许匿名访问
                        .requestMatchers("/api/files/preview").permitAll()
                        // 后台接口需要认证，具体权限由@RequiresPermission注解控制
                        .requestMatchers("/api/**").authenticated()
                        // 其他所有请求都需要认证
                        .anyRequest().authenticated()
                )
                // 添加JWT认证过滤器
                .addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}