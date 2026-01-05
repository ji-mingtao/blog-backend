package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.RoleCreateDTO;
import com.blog.dto.RoleUpdateDTO;
import com.blog.entity.Role;
import com.blog.vo.PageResultVO;
import com.blog.vo.RoleVO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * 角色服务接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IRoleService extends IService<Role> {
    // 获取角色列表
    List<RoleVO> getRoleList();
    
    // 获取角色分页列表
    PageResultVO<RoleVO> getRolePage(Integer page, Integer pageSize, String keyword);
    
    // 根据角色ID获取角色信息
    RoleVO getRoleById(Long roleId);
    
    // 创建角色
    RoleVO createRole(RoleCreateDTO roleCreateDTO);
    
    // 更新角色
    RoleVO updateRole(RoleUpdateDTO roleUpdateDTO);
    
    // 删除角色
    void deleteRole(Long roleId);
    
    // 批量删除角色
    void deleteRoles(List<Long> roleIds);
    
    // 给角色分配权限
    void assignPermissions(Long roleId, List<Long> permissionIds);
    
    // 获取角色的权限列表
    List<Long> getRolePermissionIds(Long roleId);

    // 获取角色的权限列表
    List<RoleVO> getRolesByBackendUserId(Long userId);

}
