package com.blog.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 通用分页响应视图对象
 *
 * @author blog
 * @since 2024-05-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Schema(description = "通用分页响应视图对象")
public class PageResultVO<T> {

    @Schema(description = "总记录数", example = "100")
    private Long total;

    @Schema(description = "总页数", example = "10")
    private Long pages;

    @Schema(description = "当前页码", example = "1")
    private Long current;

    @Schema(description = "每页大小", example = "10")
    private Long size;

    @Schema(description = "数据列表")
    private List<T> records;

    public PageResultVO(List<T> records, long total, Integer pageSize, Integer page) {
        this.records = records;
        this.total = total;
        this.size = Long.valueOf(pageSize);
        this.current = Long.valueOf(page);
        this.pages = (total + pageSize - 1) / pageSize;
    }


}