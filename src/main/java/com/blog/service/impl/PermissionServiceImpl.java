package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.PermissionCreateDTO;
import com.blog.dto.PermissionUpdateDTO;
import com.blog.entity.BackendUserRole;
import com.blog.entity.Permission;
import com.blog.entity.RolePermission;
import com.blog.mapper.BackendUserRoleMapper;
import com.blog.mapper.PermissionMapper;
import com.blog.mapper.RolePermissionMapper;
import com.blog.service.IPermissionService;
import com.blog.vo.PageResultVO;
import com.blog.vo.PermissionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 权限服务实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements IPermissionService {
    @Autowired
    private PermissionMapper permissionMapper;
    @Autowired
    private RolePermissionMapper rolePermissionMapper;
    @Autowired
    private BackendUserRoleMapper backendUserRoleMapper;


    @Override
    public List<PermissionVO> getPermissionTree() {
        // 获取所有权限
        List<Permission> permissions = this.list(new LambdaQueryWrapper<Permission>().orderByAsc(Permission::getSort));
        List<PermissionVO> permissionVos = permissions.stream().map(this::convertToVO).toList();
        // 构建树形结构
        return buildPermissionTree(permissionVos, 0L);
    }

    @Override
    public PageResultVO<PermissionVO> getPermissionPage(Integer page, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Permission> queryWrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like( Permission::getName, keyword).or().like( Permission::getCode, keyword);
        }
        queryWrapper.orderByAsc(Permission::getSort);
        Page<Permission> permissionPage = this.page(new Page<>(page, pageSize), queryWrapper);

        return new PageResultVO<>(
                permissionPage.getRecords().stream().map(this::convertToVO).toList(),
                permissionPage.getTotal(),
                pageSize,
                page
        );
    }

    @Override
    public PermissionVO getPermissionById(Long permissionId) {
        return convertToVO(this.getById(permissionId));
    }

    @Override
    public PermissionVO createPermission(PermissionCreateDTO permissionCreateDTO) {
        // 查询编码是否存在
        if (this.count(new LambdaQueryWrapper<Permission>().eq(Permission::getCode, permissionCreateDTO.getCode())) > 0) {
            throw new RuntimeException("权限编码已存在");
        }
        Permission permission = BeanUtil.copyProperties(permissionCreateDTO, Permission.class);
        this.save(permission);
        return convertToVO(permission);
    }

    @Override
    public PermissionVO updatePermission(PermissionUpdateDTO permissionUpdateDTO) {
        Permission permission = BeanUtil.copyProperties(permissionUpdateDTO, Permission.class);
        // 不能更新编码
        permission.setCode(null);
        this.updateById(permission);
        return convertToVO(permission);
    }

    @Override
    @Transactional
    public void deletePermission(Long permissionId) {
        // 检查是否有子权限
        List<Permission> children = this.list(new LambdaQueryWrapper<Permission>().eq(Permission::getParentId, permissionId));
        if (children != null && !children.isEmpty()) {
            // 如果有子权限，递归删除
            children.forEach(child -> deletePermission(child.getId()));
        }
        // 删除权限
        this.removeById(permissionId);
    }

    @Override
    @Transactional
    public void deletePermissions(List<Long> permissionIds) {
        permissionIds.forEach(this::deletePermission);
    }

    @Override
    public List<PermissionVO> getPermissionsByRoleId(Long roleId) {
        LambdaQueryWrapper<RolePermission> queryWrapper = new LambdaQueryWrapper<RolePermission>().eq(RolePermission::getRoleId, roleId);
        List<Long> permissionIds = rolePermissionMapper.selectList(queryWrapper).stream()
                .map(RolePermission::getPermissionId)
                .toList();

        return permissionMapper.selectByIds(permissionIds)
                .stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PermissionVO> getPermissionsByBackendUserId(Long userId) {
        // 获取用户-角色信息
        LambdaQueryWrapper<BackendUserRole> queryWrapper = new LambdaQueryWrapper<BackendUserRole>().eq(BackendUserRole::getUserId, userId);
        List<Long> roleIds = backendUserRoleMapper.selectList(queryWrapper).stream()
                .map(BackendUserRole::getRoleId)
                .toList();
        // 获取角色-权限信息
        List<Long> permissionIds = rolePermissionMapper.selectList(new LambdaQueryWrapper<RolePermission>().in(RolePermission::getRoleId, roleIds))
                .stream()
                .map(RolePermission::getPermissionId)
                .toList();

        return permissionMapper.selectByIds(permissionIds)
                .stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getPermissionCodesByBackendUserId(Long userId) {
        List<PermissionVO> permissions = getPermissionsByBackendUserId(userId);
        return permissions.stream().map(PermissionVO::getCode).collect(Collectors.toList());
    }

    @Override
    public void deleteRolePermissions(Long roleId) {
        rolePermissionMapper.delete(new LambdaQueryWrapper<RolePermission>().eq(RolePermission::getRoleId, roleId));
    }

    /**
     * 递归构建权限树
     */
    private List<PermissionVO> buildPermissionTree(List<PermissionVO> permissions, Long parentId) {
        List<PermissionVO> tree = new ArrayList<>();

        for (PermissionVO permission : permissions) {
            if (permission.getParentId().equals(parentId)) {
                // 递归获取子权限
                List<PermissionVO> children = buildPermissionTree(permissions, permission.getId());
                permission.setChildren(children);
                tree.add(permission);
            }
        }

        return tree;
    }

    /**
     * 转换为VO
     */
    private PermissionVO convertToVO(Permission permission) {
        return PermissionVO.builder()
                .id(permission.getId())
                .parentId(permission.getParentId())
                .name(permission.getName())
                .code(permission.getCode())
                .type(permission.getType())
                .path(permission.getPath())
                .component(permission.getComponent())
                .icon(permission.getIcon())
                .sort(permission.getSort())
                .status(permission.getStatus())
                .createTime(permission.getCreateTime())
                .updateTime(permission.getUpdateTime())
                .build();
    }
}
