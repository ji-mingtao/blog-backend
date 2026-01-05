package com.blog.controller.admin;

import com.blog.dto.BackendUserCreateDTO;
import com.blog.dto.BackendUserUpdateDTO;
import com.blog.dto.UserLoginDTO;
import com.blog.entity.BackendUser;
import com.blog.service.IBackendUserService;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
import com.blog.vo.BackendUserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.blog.annotation.RequiresPermission;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.GrantedAuthority;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 后台用户控制器
 * 处理面向管理员的接口请求
 * @author jimingtao
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@Tag(name = "后台用户管理", description = "后台用户相关接口")
public class BackendUserController {

    @Autowired
    private IBackendUserService backendUserService;

    @Autowired
    private AuthenticationManager authenticationManager;


    @Operation(summary = "获取用户分页列表")
    @RequiresPermission("system:user:list")
    @GetMapping("/page")
    public ResponseVO<PageResultVO<BackendUserVO>> getUserPage(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        return ResponseVO.ok(backendUserService.getUserPage(page, pageSize, keyword));
    }

    @Operation(summary = "根据ID获取用户")
    @RequiresPermission("system:user:get")
    @GetMapping("/get/{id}")
    public ResponseVO<BackendUserVO> getUserById(@Parameter(description = "用户ID") @PathVariable Long id) {
        return ResponseVO.ok(backendUserService.getUserById(id));
    }

    @Operation(summary = "创建用户")
    @RequiresPermission("system:user:create")
    @PostMapping("/create")
    public ResponseVO<BackendUserVO> createUser(@Parameter(description = "用户信息") @RequestBody @Validated BackendUserCreateDTO backendUserCreateDTO) {
        return ResponseVO.ok(backendUserService.createUser(backendUserCreateDTO), "用户创建成功");
    }

    @Operation(summary = "更新用户")
    @RequiresPermission("system:user:update")
    @PostMapping("/update")
    public ResponseVO<BackendUserVO> updateUser(@Parameter(description = "用户信息") @RequestBody @Validated BackendUserUpdateDTO backendUserUpdateDTO) {
        return ResponseVO.ok(backendUserService.updateUser(backendUserUpdateDTO), "用户更新成功");
    }

    @Operation(summary = "删除用户")
    @RequiresPermission("system:user:delete")
    @DeleteMapping("/delete/{id}")
    public ResponseVO<String> deleteUser(@Parameter(description = "用户ID") @PathVariable Long id) {
        backendUserService.deleteUser(id);
        return ResponseVO.ok("用户删除成功");
    }

    @Operation(summary = "批量删除用户")
    @RequiresPermission("system:user:delete")
    @DeleteMapping("/deleteUsers")
    public ResponseVO<String> deleteUsers(@Parameter(description = "用户ID列表") @RequestBody List<Long> ids) {
        backendUserService.deleteUsers(ids);
        return ResponseVO.ok("批量删除用户成功");
    }

    @Operation(summary = "给用户分配角色")
    @RequiresPermission("system:user:assignRole")
    @PutMapping("/assignRoles/{id}")
    public ResponseVO<String> assignRoles(
            @Parameter(description = "用户ID") @PathVariable Long id,
            @Parameter(description = "角色ID列表") @RequestBody List<Long> roleIds) {
        backendUserService.assignRoles(id, roleIds);
        return ResponseVO.ok("角色分配成功");
    }

    @Operation(summary = "获取用户的角色列表")
    @RequiresPermission("system:user:assignRole")
    @GetMapping("/roles/{id}")
    public ResponseVO<List<Long>> getUserRoles(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        List<Long> roleIds = backendUserService.getUserRoleIds(id);
        return ResponseVO.ok(roleIds);
    }

    @Operation(summary = "后台用户登录")
    @PostMapping("/login")
    public ResponseVO<Map<String, Object>> login(@Validated @RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) {
        // 1. 使用Spring Security认证
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userLoginDTO.getUsername(),
                            userLoginDTO.getPassword()
                    )
            );
        } catch (Exception e) {
            log.info("认证失败: {}", e.getMessage());
            return ResponseVO.fail(401, "用户名或密码错误");
        }

        // 2. 从authentication中获取用户名
        String username = authentication.getName();

        // 3. 查询用户信息
        BackendUserVO user = backendUserService.getByUsername(username);
        if (user == null) {
            return ResponseVO.fail(401, "用户不存在");
        }

        // 4. 从authentication中获取权限信息
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = new ArrayList<>();
        List<String> permissions = new ArrayList<>();
        for (GrantedAuthority authority : authorities) {
            String authorityString = authority.getAuthority();
            if (authorityString.startsWith("ROLE_")) {
                // 去掉"ROLE_"前缀
                roles.add(authorityString.substring(5));
            } else {
                permissions.add(authorityString);
            }
        }

        // 5. 生成JWT令牌
        String token = backendUserService.generateToken(user, roles, permissions);

        // 5. 记录登录信息
        backendUserService.saveLoginInfo(user.getId(), request.getRemoteAddr());

        // 5. 构建响应数据
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("id", user.getId());
        responseData.put("username", user.getUsername());
        responseData.put("token", token);
        responseData.put("roles", roles);
        responseData.put("permissions", permissions);

        return ResponseVO.ok(responseData);
    }

}
