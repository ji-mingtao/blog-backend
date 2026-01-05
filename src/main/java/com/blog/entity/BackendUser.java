package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * 后台用户实体类
 * 用于管理后台登录、用户管理、权限控制等功能
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_backend_user")
public class BackendUser extends BaseEntity<BackendUser> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户名（后台用户主要登录方式）
     */
    @TableField("username")
    private String username;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 真实姓名
     */
    @TableField("real_name")
    private String realName;

    /**
     * 手机号
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 用户头像
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 性别（0：未知，1：男，2：女）
     */
    @TableField("gender")
    private Integer gender;

    /**
     * 简介
     */
    @TableField("bio")
    private String bio;

    /**
     * 网站
     */
    @TableField("website")
    private String website;

    /**
     * 用户状态（0：禁用，1：启用）
     */
    @TableField("status")
    private Integer status;

    /**
     * 最后登录时间
     */
    @TableField("last_login_time")
    private LocalDateTime lastLoginTime;

    /**
     * 登录IP
     */
    @TableField("last_login_ip")
    private String lastLoginIp;

    // 手动添加getId方法
    @Override
    public Long getId() {
        return super.getId();
    }
}
