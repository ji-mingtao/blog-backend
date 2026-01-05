package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

/**
 * 权限更新DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "权限更新DTO")
public class PermissionUpdateDTO {

    @NotNull(message = "权限ID不能为空")
    @Schema(description = "权限ID", required = true)
    private Long id;

    @Schema(description = "父权限ID")
    private Long parentId;

    @NotBlank(message = "权限名称不能为空")
    @Schema(description = "权限名称", required = true)
    private String name;

    @NotBlank(message = "权限标识不能为空")
    @Schema(description = "权限标识（用于权限控制）", required = true)
    private String code;

    @NotNull(message = "权限类型不能为空")
    @Schema(description = "权限类型（0：菜单，1：按钮）", required = true)
    private Integer type;

    @Schema(description = "菜单路径")
    private String path;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "菜单图标")
    private String icon;

    @Schema(description = "排序值")
    private Integer sort;

    @NotNull(message = "权限状态不能为空")
    @Schema(description = "权限状态（0：禁用，1：启用）", required = true)
    private Integer status;
}