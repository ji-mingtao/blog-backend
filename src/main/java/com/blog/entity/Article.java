package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * 文章实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_article")
public class Article extends BaseEntity<Article> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文章标题
     */
    @TableField("title")
    private String title;

    /**
     * 文章内容
     */
    @TableField("content")
    private String content;

    /**
     * 文章摘要
     */
    @TableField("summary")
    private String summary;

    /**
     * 文章封面图片URL
     */
    @TableField("cover_image")
    private String coverImage;

    /**
     * 分类ID
     */
    @TableField("category_id")
    private Long categoryId;

    /**
     * 文章状态（0：草稿，1：已发布，2：已撤回）
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否置顶（0：否，1：是）
     */
    @TableField("is_top")
    private Integer isTop;

    /**
     * 是否允许评论（0：否，1：是）
     */
    @TableField("allow_comment")
    private Integer allowComment;

    /**
     * 阅读量
     */
    @TableField("view_count")
    private Integer viewCount;

    /**
     * 点赞数
     */
    @TableField("like_count")
    private Integer likeCount;

    /**
     * 评论数
     */
    @TableField("comment_count")
    private Integer commentCount;

    /**
     * 收藏数
     */
    @TableField("collect_count")
    private Integer collectCount;

    /**
     * 发布时间
     */
    @TableField("publish_time")
    private LocalDateTime publishTime;

    /**
     * 作者ID
     */
    @TableField("author_id")
    private Long authorId;

    /**
     * 是否后台发布
     */
    @TableField("is_back")
    private boolean isBack;

    /**
     * 关键字
     */
    @TableField("keywords")
    private String keywords;

}