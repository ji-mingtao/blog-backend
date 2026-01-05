package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 后台用户更新请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "后台用户更新请求DTO")
public class BackendUserUpdateDTO {

    @NotNull(message = "用户ID不能为空")
    @Schema(description = "用户ID", required = true, example = "1")
    private Long id;

    @Size(max = 50, message = "用户名长度不能超过50个字符")
    @Schema(description = "用户名", example = "admin")
    private String username;

    @Size(min = 6, max = 20, message = "密码长度必须在6-20个字符之间")
    @Schema(description = "密码", example = "123456")
    private String password;

    @Size(max = 50, message = "真实姓名长度不能超过50个字符")
    @Schema(description = "真实姓名", example = "张三")
    private String realName;

    @Size(max = 20, message = "手机号长度不能超过20个字符")
    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Size(max = 20, message = "邮箱长度不能超过30个字符")
    @Schema(description = "邮箱", example = "123456@qq.com")
    private String email;

    @Size(max = 255, message = "用户头像URL长度不能超过255个字符")
    @Schema(description = "用户头像", example = "https://example.com/avatar.jpg")
    private String avatar;

    @Schema(description = "性别（0：未知，1：男，2：女）", required = true, example = "1")
    private Integer gender;

    @Size(max = 255, message = "简介长度不能超过255个字符")
    @Schema(description = "简介", example = "这是一个后台用户")
    private String bio;

    @Size(max = 255, message = "网站URL长度不能超过255个字符")
    @Schema(description = "网站", example = "https://example.com")
    private String website;

    @Schema(description = "用户状态（0：禁用，1：启用）", required = true, example = "1")
    private Integer status;
}
