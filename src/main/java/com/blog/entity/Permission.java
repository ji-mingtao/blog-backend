package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.blog.vo.PermissionVO;
import lombok.*;

import java.io.Serial;
import java.util.List;

/**
 * 权限实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_permission")
public class Permission extends BaseEntity<Permission> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 父权限ID
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 权限名称
     */
    @TableField("name")
    private String name;

    /**
     * 权限标识（用于权限控制）
     */
    @TableField("code")
    private String code;

    /**
     * 权限类型（0：菜单，1：按钮）
     */
    @TableField("type")
    private Integer type;

    /**
     * 菜单路径
     */
    @TableField("path")
    private String path;

    /**
     * 组件路径
     */
    @TableField("component")
    private String component;

    /**
     * 菜单图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 排序值
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 权限状态（0：禁用，1：启用）
     */
    @TableField("status")
    private Integer status;

}