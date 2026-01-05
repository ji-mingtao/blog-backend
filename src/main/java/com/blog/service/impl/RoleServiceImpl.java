package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.RoleCreateDTO;
import com.blog.dto.RoleUpdateDTO;
import com.blog.entity.BackendUserRole;
import com.blog.entity.Role;
import com.blog.entity.RolePermission;
import com.blog.mapper.BackendUserRoleMapper;
import com.blog.mapper.RoleMapper;
import com.blog.mapper.RolePermissionMapper;
import com.blog.service.IRoleService;
import com.blog.vo.PageResultVO;
import com.blog.vo.RoleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 角色服务实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {
    @Autowired
    private RolePermissionMapper rolePermissionMapper;
    @Autowired
    private BackendUserRoleMapper backendUserRoleMapper;


    @Override
    public List<RoleVO> getRoleList() {
        List<Role> roles = this.list(new LambdaQueryWrapper<Role>().orderByAsc(Role::getId));
        return roles.stream().map(this::convertToVO).toList();
    }

    @Override
    public PageResultVO<RoleVO> getRolePage(Integer page, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Role> queryWrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like(Role::getName, keyword).or().like(Role::getDescription, keyword);
        }
        queryWrapper.orderByDesc(Role::getId);
        Page<Role> rolePage = this.page(new Page<>(page, pageSize), queryWrapper);

        return new PageResultVO<>(
                rolePage.getTotal(),
                rolePage.getPages(),
                rolePage.getCurrent(),
                rolePage.getSize(),
                rolePage.getRecords()
                        .stream()
                        .map(this::convertToVO)
                        .toList()
        );
    }

    @Override
    public RoleVO getRoleById(Long roleId) {
        return convertToVO(this.getById(roleId));
    }

    @Override
    public RoleVO createRole(RoleCreateDTO roleCreateDTO) {
        // 角色名称不能重复
        if (this.count(new LambdaQueryWrapper<Role>().eq(Role::getName, roleCreateDTO.getName())) > 0) {
            throw new RuntimeException("角色名称已存在");
        }
        Role role = BeanUtil.copyProperties(roleCreateDTO, Role.class);
        this.save(role);
        return convertToVO(role);
    }

    @Override
    public RoleVO updateRole(RoleUpdateDTO roleUpdateDTO) {
        Role role = BeanUtil.copyProperties(roleUpdateDTO, Role.class);
        // 不允许更新code
        role.setCode(null);
        this.updateById(role);
        return convertToVO(role);
    }

    @Override
    @Transactional
    public void deleteRole(Long roleId) {
        // 删除角色-权限关联
        LambdaQueryWrapper<RolePermission> rp = new LambdaQueryWrapper<RolePermission>().eq(RolePermission::getRoleId, roleId);
        rolePermissionMapper.delete(rp);
        // 删除用户-角色关联
        LambdaQueryWrapper<BackendUserRole> ru = new LambdaQueryWrapper<BackendUserRole>().eq(BackendUserRole::getRoleId, roleId);
        backendUserRoleMapper.delete(ru);
        // 删除角色
        this.removeById(roleId);
    }

    @Override
    public void deleteRoles(List<Long> roleIds) {
        roleIds.forEach(this::deleteRole);
    }

    @Override
    @Transactional
    public void assignPermissions(Long roleId, List<Long> permissionIds) {

        // 前端没传，按空处理
        if (permissionIds == null) {
            permissionIds = List.of();
        }

        // 查询当前角色已有的权限
        LambdaQueryWrapper<RolePermission> queryWrapper = new LambdaQueryWrapper<RolePermission>().eq(RolePermission::getRoleId, roleId);
        List<RolePermission> dbList = rolePermissionMapper.selectList(queryWrapper);

        Set<Long> dbPermissionIds = dbList.stream()
                .map(RolePermission::getPermissionId)
                .collect(Collectors.toSet());

        Set<Long> newPermissionIds = new HashSet<>(permissionIds);

        // 删除：数据库有，但前端没传的
        for (RolePermission rp : dbList) {
            if (!newPermissionIds.contains(rp.getPermissionId())) {
                rolePermissionMapper.deleteById(rp.getId());
            }
        }

        // 新增：前端有，但数据库没有的
        for (Long permissionId : newPermissionIds) {
            if (!dbPermissionIds.contains(permissionId)) {
                RolePermission rp = RolePermission.builder()
                        .roleId(roleId)
                        .permissionId(permissionId)
                        .build();
                rolePermissionMapper.insert(rp);
            }
        }
    }

    @Override
    public List<Long> getRolePermissionIds(Long roleId) {
        LambdaQueryWrapper<RolePermission> queryWrapper = new LambdaQueryWrapper<RolePermission>().eq(RolePermission::getRoleId, roleId);
        return rolePermissionMapper.selectList(queryWrapper)
                .stream()
                .map(RolePermission::getPermissionId)
                .collect(Collectors.toList());
    }


    @Override
    public List<RoleVO> getRolesByBackendUserId(Long userId) {
        LambdaQueryWrapper<BackendUserRole> wq = new LambdaQueryWrapper<BackendUserRole>().eq(BackendUserRole::getUserId, userId);
        List<Long> roleIds = backendUserRoleMapper.selectList(wq)
                .stream()
                .map(BackendUserRole::getRoleId)
                .toList();

        return this.listByIds(roleIds)
                .stream()
                .map(this::convertToVO)
                .toList();
    }

    /**
     * 转换角色实体为VO
     */
    private RoleVO convertToVO(Role role) {
        return RoleVO.builder()
                .id(role.getId())
                .name(role.getName())
                .code(role.getCode())
                .description(role.getDescription())
                .status(role.getStatus())
                .createdTime(role.getCreateTime())
                .updatedTime(role.getUpdateTime())
                .build();
    }

}
