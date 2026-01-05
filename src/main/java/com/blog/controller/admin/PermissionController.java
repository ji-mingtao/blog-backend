package com.blog.controller.admin;

import com.blog.annotation.RequiresPermission;
import com.blog.dto.PermissionCreateDTO;
import com.blog.dto.PermissionUpdateDTO;
import com.blog.entity.Permission;
import com.blog.service.IPermissionService;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
import com.blog.vo.PermissionVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 权限控制器
 *
 * @author blog
 * @since 2024-05-04
 */
@RestController
@RequestMapping("/api/permissions")
@Tag(name = "权限管理", description = "权限管理接口")
public class PermissionController {
    @Autowired
    private IPermissionService permissionService;

    @RequiresPermission("system:permission:tree")
    @GetMapping("/tree")
    @Operation(summary = "获取权限树", description = "获取权限树形结构")
    public ResponseVO<List<PermissionVO>> getPermissionTree() {
        return ResponseVO.ok(permissionService.getPermissionTree());
    }

    @RequiresPermission("system:permission:list")
    @GetMapping("/page")
    @Operation(summary = "获取权限分页列表", description = "获取权限分页列表")
    public ResponseVO<PageResultVO<PermissionVO>> getPermissionPage(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {

        return ResponseVO.ok(permissionService.getPermissionPage(page, pageSize, keyword));
    }

    @RequiresPermission("system:permission:get")
    @GetMapping("get/{id}")
    @Operation(summary = "根据ID获取权限", description = "根据权限ID获取权限信息")
    public ResponseVO<PermissionVO> getPermissionById(
            @Parameter(description = "权限ID") @PathVariable Long id) {
        return ResponseVO.ok(permissionService.getPermissionById(id));
    }

    @RequiresPermission("system:permission:create")
    @PostMapping("create")
    @Operation(summary = "创建权限", description = "创建新权限")
    public ResponseVO<PermissionVO> createPermission(@Parameter(description = "权限信息") @Validated @RequestBody PermissionCreateDTO permissionCreateDTO) {
        return ResponseVO.ok(permissionService.createPermission(permissionCreateDTO), "权限创建成功");
    }

    @RequiresPermission("system:permission:update")
    @PostMapping("/update")
    @Operation(summary = "更新权限", description = "更新权限信息")
    public ResponseVO<PermissionVO> updatePermission(@Parameter(description = "权限信息") @Validated @RequestBody PermissionUpdateDTO permissionUpdateDTO) {
        return ResponseVO.ok(permissionService.updatePermission(permissionUpdateDTO), "权限更新成功");
    }

    @RequiresPermission("system:permission:delete")
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除权限", description = "删除权限")
    public ResponseVO<String> deletePermission(
            @Parameter(description = "权限ID") @PathVariable Long id) {
        permissionService.deletePermission(id);
        return ResponseVO.ok("权限删除成功");
    }

    @RequiresPermission("system:permission:delete")
    @DeleteMapping("/deleteBatch")
    @Operation(summary = "批量删除权限", description = "批量删除权限")
    public ResponseVO<String> deletePermissions(
            @Parameter(description = "权限ID列表") @RequestBody List<Long> ids) {
        permissionService.deletePermissions(ids);
        return ResponseVO.ok("批量删除权限成功");
    }

}
