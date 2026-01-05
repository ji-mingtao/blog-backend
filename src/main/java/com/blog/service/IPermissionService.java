package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.PermissionCreateDTO;
import com.blog.dto.PermissionUpdateDTO;
import com.blog.entity.Permission;
import com.blog.vo.PageResultVO;
import com.blog.vo.PermissionVO;

import java.util.List;

/**
 * 权限服务接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IPermissionService extends IService<Permission> {
    // 获取权限列表（树形结构）
    List<PermissionVO> getPermissionTree();
    
    // 获取权限分页列表
    PageResultVO<PermissionVO> getPermissionPage(Integer page, Integer pageSize, String keyword);
    
    // 根据权限ID获取权限信息
    PermissionVO getPermissionById(Long permissionId);
    
    // 创建权限
    PermissionVO createPermission(PermissionCreateDTO permissionCreateDTO);
    
    // 更新权限
    PermissionVO updatePermission(PermissionUpdateDTO permissionUpdateDTO);
    
    // 删除权限
    void deletePermission(Long permissionId);
    
    // 批量删除权限
    void deletePermissions(List<Long> permissionIds);
    
    // 获取后端用户的权限列表
    List<PermissionVO> getPermissionsByBackendUserId(Long userId);
    
    // 获取角色的权限列表
    List<PermissionVO> getPermissionsByRoleId(Long roleId);
    
    // 获取后端用户的权限标识列表
    List<String> getPermissionCodesByBackendUserId(Long userId);

    // 删除角色的权限
    void deleteRolePermissions(Long roleId);

}
