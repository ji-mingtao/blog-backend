package com.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 角色信息视图对象
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "角色信息视图对象")
public class RoleVO {

    @Schema(description = "角色ID")
    private Long id;

    @Schema(description = "角色名称")
    private String name;

    @Schema(description = "角色标识（用于权限控制）")
    private String code;

    @Schema(description = "角色描述")
    private String description;

    @Schema(description = "角色状态（0：禁用，1：启用）")
    private Integer status;

    @Schema(description = "角色拥有的权限列表")
    private List<PermissionVO> permissions;

    @Schema(description = "角色下的用户数量")
    private Integer userCount;

    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    @Schema(description = "更新时间")
    private LocalDateTime updatedTime;
}
