package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

/**
 * 收藏创建请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "收藏创建请求DTO")
public class CollectionCreateDTO {

    @Schema(description = "文章ID")
    @NotNull(message = "文章ID不能为空")
    private Long articleId;
}