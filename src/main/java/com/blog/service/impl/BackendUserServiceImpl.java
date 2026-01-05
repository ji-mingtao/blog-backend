package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.BackendUserCreateDTO;
import com.blog.dto.BackendUserUpdateDTO;
import com.blog.entity.BackendUser;
import com.blog.entity.Permission;
import com.blog.entity.Role;
import com.blog.entity.BackendUserRole;
import com.blog.mapper.BackendUserMapper;
import com.blog.mapper.BackendUserRoleMapper;
import com.blog.service.IBackendUserService;
import com.blog.service.IPermissionService;
import com.blog.service.IRoleService;
import com.blog.util.JwtUtil;
import com.blog.vo.BackendUserVO;
import com.blog.vo.PageResultVO;
import com.blog.vo.PermissionVO;
import com.blog.vo.RoleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 后台用户Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class BackendUserServiceImpl extends ServiceImpl<BackendUserMapper, BackendUser> implements IBackendUserService {
    @Autowired
    private BackendUserRoleMapper backendUserRoleMapper;
    
    @Autowired
    private IRoleService roleService;
    
    @Autowired
    private IPermissionService permissionService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public BackendUserVO getByUsername(String username) {
        LambdaQueryWrapper<BackendUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BackendUser::getUsername, username);
        return convertToVO(this.getOne(queryWrapper));
    }

    @Override
    public List<String> getUserRoles(Long userId) {
        List<RoleVO> roles = roleService.getRolesByBackendUserId(userId);
        return roles.stream()
                .map(RoleVO::getCode)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<String> getUserPermissions(Long userId) {
        List<PermissionVO> permissions = permissionService.getPermissionsByBackendUserId(userId);
        return permissions.stream()
                .map(PermissionVO::getCode)
                .collect(Collectors.toList());
    }

    @Override
    public void saveLoginInfo(Long userId, String ip) {
        BackendUser user = this.getById(userId);
        if (user != null) {
            user.setLastLoginTime(LocalDateTime.now());
            user.setLastLoginIp(ip);
            this.updateById(user);
        }
    }

    @Override
    public BackendUserVO updateUser(BackendUserUpdateDTO backendUserUpdateDTO) {
        // 根据ID获取用户
        BackendUser user = this.getById(backendUserUpdateDTO.getId());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 将DTO转换为实体对象，忽略null值
        BeanUtil.copyProperties(backendUserUpdateDTO, user, true);

        // 不允许直接更新密码
        user.setPassword(null);
        
        this.updateById(user);
        return convertToVO(this.getById(backendUserUpdateDTO.getId()));
    }

    @Override
    public PageResultVO<BackendUserVO> getUserPage(Integer page, Integer pageSize, String keyword) {
        LambdaQueryWrapper<BackendUser> queryWrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like(BackendUser::getUsername, keyword)
                    .or().like(BackendUser::getPhone, keyword);
        }
        // 按创建时间倒序排序
        queryWrapper.orderByDesc(BackendUser::getCreateTime);

        Page<BackendUser> userPage = this.page(new Page<>(page, pageSize), queryWrapper);

        return new PageResultVO<>(
                userPage.getTotal(),
                userPage.getPages(),
                userPage.getCurrent(),
                userPage.getSize(),
                userPage.getRecords().stream()
                        .map(this::convertToVO)
                        .collect(Collectors.toList())
        );
    }

    @Override
    public BackendUserVO getUserById(Long userId) {
        return convertToVO(this.getById(userId));
    }

    @Override
    public BackendUserVO createUser(BackendUserCreateDTO backendUserCreateDTO) {
        // 验证用户名是否已存在
        if (this.getByUsername(backendUserCreateDTO.getUsername()) != null) {
            throw new RuntimeException("用户名已被使用");
        }

        // 将DTO转换为实体对象
        BackendUser user = BeanUtil.copyProperties(backendUserCreateDTO, BackendUser.class);

        // 加密密码
        user.setPassword(passwordEncoder.encode(backendUserCreateDTO.getPassword()));

        // 设置默认状态
        user.setStatus(1);

        this.save(user);
        return convertToVO(user);
    }

    @Override
    public void deleteUser(Long userId) {
        this.removeById(userId);
        // 删除用户角色关联
        backendUserRoleMapper.delete(new LambdaQueryWrapper<BackendUserRole>().eq(BackendUserRole::getUserId, userId));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUsers(List<Long> userIds) {
        this.removeByIds(userIds);
        // 批量删除用户角色关联
        backendUserRoleMapper.delete(new LambdaQueryWrapper<BackendUserRole>().in(BackendUserRole::getUserId, userIds));
    }

    @Override
    public List<Long> getUserRoleIds(Long userId) {
        LambdaQueryWrapper<BackendUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BackendUserRole::getUserId, userId);
        List<BackendUserRole> backendUserRoles = backendUserRoleMapper.selectList(wrapper);
        return backendUserRoles.stream().map(BackendUserRole::getRoleId).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignRoles(Long userId, List<Long> roleIds) {
        // 先删除旧的角色关联
        backendUserRoleMapper.delete(new LambdaQueryWrapper<BackendUserRole>().eq(BackendUserRole::getUserId, userId));

        // 添加新的角色关联
        if (roleIds != null && !roleIds.isEmpty()) {
            List<BackendUserRole> userRoles = roleIds.stream().map(roleId -> {
                return BackendUserRole.builder()
                        .userId(userId)
                        .roleId(roleId)
                        .build();
            }).toList();
            
            // 使用循环逐个插入
            for (BackendUserRole userRole : userRoles) {
                backendUserRoleMapper.insert(userRole);
            }
        }
    }

    @Override
    public List<String> getRoles(Long userId) {
        List<RoleVO> roles = roleService.getRolesByBackendUserId(userId);
        return roles.stream()
                .map(RoleVO::getCode)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getPermissions(Long userId) {
        List<PermissionVO> permissions = permissionService.getPermissionsByBackendUserId(userId);
        return permissions.stream()
                .map(PermissionVO::getCode)
                .collect(Collectors.toList());
    }
    
    /**
     * 生成后台用户JWT令牌
     *
     * @param user        后台用户
     * @param roles       角色列表
     * @param permissions 权限列表
     * @return JWT令牌
     */
    @Override
    public String generateToken(BackendUserVO user, List<String> roles, List<String> permissions) {
        return jwtUtil.generateToken(user.getUsername(), roles, permissions);
    }

    /**
     * 转换为VO
     */
    private BackendUserVO convertToVO(BackendUser user) {
        return BackendUserVO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .realName(user.getRealName())
                .phone(user.getPhone())
                .email(user.getEmail())
                .avatar(user.getAvatar())
                .gender(user.getGender())
                .status(user.getStatus())
                .lastLoginTime(user.getLastLoginTime())
                .lastLoginIp(user.getLastLoginIp())
                .createdAt(user.getCreateTime())
                .updatedAt(user.getUpdateTime())
                .build();
    }
}
