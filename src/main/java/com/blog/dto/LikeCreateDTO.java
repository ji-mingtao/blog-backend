package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

/**
 * 点赞创建请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "点赞创建请求DTO")
public class LikeCreateDTO {

    @Schema(description = "目标ID")
    @NotNull(message = "目标ID不能为空")
    private Long targetId;

    @Schema(description = "目标类型：0-文章，1-评论")
    @NotNull(message = "目标类型不能为空")
    private Integer targetType;
}
