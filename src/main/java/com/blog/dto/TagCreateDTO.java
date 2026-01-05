package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

/**
 * 标签创建请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "标签创建请求DTO")
public class TagCreateDTO {

    @Schema(description = "标签名称", example = "Java")
    @NotBlank(message = "标签名称不能为空")
    @Size(max = 50, message = "标签名称长度不能超过50个字符")
    private String name;

    @Schema(description = "标签颜色", example = "#FF0000")
    @Size(max = 20, message = "标签颜色长度不能超过20个字符")
    private String color;

    @Schema(description = "标签描述", example = "Java语言")
    @Size(max = 100, message = "标签描述长度不能超过100个字符")
    private String description;

    @Schema(description = "排序", example = "1")
    private Integer sort;
}