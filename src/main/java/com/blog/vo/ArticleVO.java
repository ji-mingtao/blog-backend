package com.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 文章信息视图对象
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "文章信息视图对象")
public class ArticleVO {

    @Schema(description = "文章ID")
    private Long id;

    @Schema(description = "文章标题")
    private String title;

    @Schema(description = "文章内容")
    private String content;

    @Schema(description = "文章摘要")
    private String summary;

    @Schema(description = "封面图片URL")
    private String coverImage;

    @Schema(description = "分类信息")
    private CategoryVO category;

    @Schema(description = "标签列表")
    private List<TagVO> tags;

    @Schema(description = "前台作者信息")
    private UserVO author;

    @Schema(description = "是否后台发布")
    private Boolean isBack;

    @Schema(description = "浏览量")
    private Long viewCount;

    @Schema(description = "点赞数")
    private Long likeCount;

    @Schema(description = "评论数")
    private Long commentCount;

    @Schema(description = "是否点赞")
    private Boolean isLiked;

    @Schema(description = "是否收藏")
    private Boolean isCollected;

    @Schema(description = "文章状态：0-草稿，1-发布, 2-撤销")
    private Integer status;

    @Schema(description = "是否置顶：0-否，1-是")
    private Integer isTop;

    @Schema(description = "是否允许评论：0-否，1-是")
    private Integer allowComment;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}