package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

/**
 * 评论更新请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "评论更新请求DTO")
public class CommentUpdateDTO {

    @Schema(description = "评论内容")
    @Size(max = 1000, message = "评论内容长度不能超过1000个字符")
    private String content;

    @Schema(description = "评论状态（0：待审核，1：已通过，2：已拒绝）")
    private Integer status;
}
