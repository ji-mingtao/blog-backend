package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * 前台用户实体类
 * 用于普通用户注册、登录、发布文章、评论等功能
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_frontend_user")
public class FrontendUser extends BaseEntity<FrontendUser> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户名
     */
    @TableField("username")
    private String username;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 手机号（前台用户主要登录方式）
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱（可选）
     */
    @TableField("email")
    private String email;

    /**
     * 用户昵称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 头像URL
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 性别（0：未知，1：男，2：女）
     */
    @TableField("gender")
    private Integer gender;

    /**
     * 个人简介
     */
    @TableField("bio")
    private String bio;

    /**
     * 个人网站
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

    /**
     * 文章数量
     */
    @TableField("article_count")
    private Integer articleCount;

    /**
     * 评论数量
     */
    @TableField("comment_count")
    private Integer commentCount;

    /**
     * 粉丝数量
     */
    @TableField("follower_count")
    private Integer followerCount;

    /**
     * 关注数量
     */
    @TableField("following_count")
    private Integer followingCount;
}
