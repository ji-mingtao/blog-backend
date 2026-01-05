package com.blog.controller.admin;

import com.blog.annotation.RequiresPermission;
import com.blog.dto.RoleCreateDTO;
import com.blog.dto.RoleUpdateDTO;
import com.blog.entity.Role;
import com.blog.service.IRoleService;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
import com.blog.vo.RoleVO;
import com.blog.vo.PermissionVO;

import java.util.stream.Collectors;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色控制器
 *
 * @author blog
 * @since 2024-05-04
 */
@RestController
@RequestMapping("/api/roles")
@Tag(name = "角色管理", description = "角色管理接口")
public class RoleController {
    @Autowired
    private IRoleService roleService;

    @RequiresPermission("system:role:list")
    @GetMapping("/list")
    @Operation(summary = "获取角色列表", description = "获取所有角色列表")
    public ResponseVO<List<RoleVO>> getRoleList() {
        return ResponseVO.ok(roleService.getRoleList());
    }

    @RequiresPermission("system:role:list")
    @GetMapping("/page")
    @Operation(summary = "获取角色分页列表", description = "获取角色分页列表")
    public ResponseVO<PageResultVO<RoleVO>> getRolePage(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        return ResponseVO.ok(roleService.getRolePage(page, pageSize, keyword));
    }

    @RequiresPermission("system:role:get")
    @GetMapping("/get/{id}")
    @Operation(summary = "根据ID获取角色", description = "根据角色ID获取角色信息")
    public ResponseVO<RoleVO> getRoleById(
            @Parameter(description = "角色ID") @PathVariable Long id) {
        return ResponseVO.ok(roleService.getRoleById(id));
    }

    @RequiresPermission("system:role:create")
    @PostMapping("/create")
    @Operation(summary = "创建角色", description = "创建新角色")
    public ResponseVO<RoleVO> createRole(
            @Parameter(description = "角色信息") @Validated @RequestBody RoleCreateDTO roleCreateDTO) {
        return ResponseVO.ok(roleService.createRole(roleCreateDTO), "角色创建成功");
    }

    @RequiresPermission("system:role:update")
    @PostMapping("/update")
    @Operation(summary = "更新角色", description = "更新角色信息")
    public ResponseVO<RoleVO> updateRole(
            @Parameter(description = "角色信息") @Validated @RequestBody RoleUpdateDTO roleUpdateDTO) {
        return ResponseVO.ok(roleService.updateRole(roleUpdateDTO), "角色更新成功");
    }

    @RequiresPermission("system:role:delete")
    @DeleteMapping("delete/{id}")
    @Operation(summary = "删除角色", description = "删除角色")
    public ResponseVO<String> deleteRole(
            @Parameter(description = "角色ID") @PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseVO.ok("角色删除成功");
    }

    @RequiresPermission("system:role:delete")
    @DeleteMapping("/deleteRoles")
    @Operation(summary = "批量删除角色", description = "批量删除角色")
    public ResponseVO<String> deleteRoles(
            @Parameter(description = "角色ID列表") @RequestBody List<Long> ids) {
        roleService.deleteRoles(ids);
        return ResponseVO.ok("角色批量删除成功");
    }

    @RequiresPermission("system:role:assignPermission")
    @GetMapping("/getPermissions/{id}")
    @Operation(summary = "获取角色权限", description = "获取角色的权限ID列表")
    public ResponseVO<List<Long>> getRolePermissionIds(
            @Parameter(description = "角色ID") @PathVariable Long id) {
        List<Long> permissionIds = roleService.getRolePermissionIds(id);
        return ResponseVO.ok(permissionIds);
    }

    @RequiresPermission("system:role:assignPermission")
    @PutMapping("/assignPermission/{id}")
    @Operation(summary = "分配角色权限", description = "给角色分配权限")
    public ResponseVO<String> assignPermissions(
            @Parameter(description = "角色ID") @PathVariable Long id,
            @Parameter(description = "权限ID列表") @RequestBody List<Long> permissionIds) {
        roleService.assignPermissions(id, permissionIds);
        return ResponseVO.ok("权限分配成功");
    }
}
