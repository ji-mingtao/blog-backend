package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.blog.entity.FrontendUser;
import com.blog.entity.BackendUser;

import com.blog.service.IBackendUserService;
import com.blog.vo.BackendUserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 自定义UserDetailsService实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {


    @Autowired
    private IBackendUserService backendUserService;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 只查询后台用户（前台已不使用安全框架）
        BackendUserVO backendUser = backendUserService.getByUsername(username);
        
        if (backendUser != null) {
            // 获取后台用户角色和权限
            List<String> roles = backendUserService.getRoles(backendUser.getId());
            List<String> permissions = backendUserService.getPermissions(backendUser.getId());

            // 转换为Spring Security的权限格式
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            
            // 添加角色
            for (String role : roles) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
            }
            
            // 添加权限
            for (String permission : permissions) {
                authorities.add(new SimpleGrantedAuthority(permission));
            }

            // 返回UserDetails对象
            return new User(
                    backendUser.getUsername(),
                    backendUser.getPassword(),
                    backendUser.getStatus() == 1,
                    true,
                    true,
                    true,
                    authorities
            );
        }

        // 如果前后台用户都不存在，抛出异常
        throw new UsernameNotFoundException("用户名不存在");
    }
}