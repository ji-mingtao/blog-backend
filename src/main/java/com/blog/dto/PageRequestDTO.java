package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import lombok.Builder;
import lombok.Data;

/**
 * 通用分页请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Data
@Schema(description = "分页请求DTO")
public class PageRequestDTO {

    @Schema(description = "页码，从1开始", example = "1")
    @Min(value = 1, message = "页码不能小于1")
    private Long page = 1L;

    @Schema(description = "每页大小", example = "10")
    @Min(value = 1, message = "每页大小不能小于1")
    private Long size = 10L;

    @Schema(description = "排序字段")
    private String sortField;

    @Schema(description = "排序方式: asc/desc", example = "desc")
    private String sortOrder = "desc";
}