package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import java.util.List;

/**
 * 文章创建请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "文章创建请求DTO")
public class ArticleCreateDTO {

    @Schema(description = "文章标题", example = "测试文章")
    @NotBlank(message = "文章标题不能为空")
    @Size(max = 255, message = "文章标题长度不能超过255个字符")
    private String title;

    @Schema(description = "文章内容")
    @NotBlank(message = "文章内容不能为空")
    private String content;

    @Schema(description = "文章摘要")
    @Size(max = 500, message = "文章摘要长度不能超过500个字符")
    private String summary;

    @Schema(description = "封面图片URL")
    @Size(max = 255, message = "封面图片URL长度不能超过255个字符")
    private String coverImage;

    @Schema(description = "分类ID")
    private Long categoryId;

    @Schema(description = "标签ID列表")
    private List<Long> tagIds;

    @Schema(description = "文章状态：0-草稿，1-发布", example = "1")
    private Integer status;

    @Schema(description = "是否置顶：0-否，1-是", example = "0")
    private Integer isTop;

    @Schema(description = "是否允许评论：0-否，1-是", example = "1")
    private Integer allowComment;
    
    @Schema(description = "作者ID")
    private Long authorId;

    @Schema(description = "是否后台发布")
    private Boolean isBack;
}