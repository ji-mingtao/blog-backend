package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

/**
 * 分类更新请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "分类更新请求DTO")
public class CategoryUpdateDTO {

    @Schema(description = "分类ID")
    private Long id;

    @Schema(description = "分类名称", example = "技术")
    @NotBlank(message = "分类名称不能为空")
    @Size(max = 50, message = "分类名称长度不能超过50个字符")
    private String name;

    @Schema(description = "分类描述")
    @Size(max = 255, message = "分类描述长度不能超过255个字符")
    private String description;

    @Schema(description = "分类图标")
    @Size(max = 100, message = "分类图标长度不能超过100个字符")
    private String icon;
}