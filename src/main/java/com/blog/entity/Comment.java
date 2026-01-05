package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;

/**
 * 评论实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_comment")
public class Comment extends BaseEntity<Comment> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 评论内容
     */
    @TableField("content")
    private String content;

    /**
     * 文章ID
     */
    @TableField("article_id")
    private Long articleId;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 父评论ID
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 评论状态（0：待审核，1：已通过，2：已拒绝）
     */
    @TableField("status")
    private Integer status;

    /**
     * 点赞数
     */
    @TableField("like_count")
    private Integer likeCount;

    /**
     * 评论者IP
     */
    @TableField("ip")
    private String ip;

    /**
     * 评论者UA
     */
    @TableField("user_agent")
    private String userAgent;

    /**
     * 回复数
     */
    @TableField(exist = false)
    private Integer replyCount;

}