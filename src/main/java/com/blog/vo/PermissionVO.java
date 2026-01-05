package com.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 权限信息视图对象
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "权限信息视图对象")
public class PermissionVO {

    @Schema(description = "权限ID")
    private Long id;

    @Schema(description = "父权限ID")
    private Long parentId;

    @Schema(description = "权限名称")
    private String name;

    @Schema(description = "权限标识（用于权限控制）")
    private String code;

    @Schema(description = "权限类型（0：菜单，1：按钮）")
    private Integer type;

    @Schema(description = "菜单路径")
    private String path;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "菜单图标")
    private String icon;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "权限状态（0：禁用，1：启用）")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "子权限列表")
    private List<PermissionVO> children;
}
