package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 文章查询请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@EqualsAndHashCode(callSuper = true)
@Builder
@Data
@Schema(description = "文章查询请求DTO")
public class ArticlePageDTO extends PageRequestDTO{

    @Schema(description = "文章标题")
    @Size(max = 255, message = "文章标题长度不能超过255个字符")
    private String title;

    @Schema(description = "分类ID")
    private List<Long> categoryId;

    @Schema(description = "标签ID")
    private List<Long> tagId;

    @Schema(description = "作者ID")
    private List<Long> authorId;

    @Schema(description = "文章状态：0-草稿，1-发布, 2-撤销")
    private Integer status;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;
}