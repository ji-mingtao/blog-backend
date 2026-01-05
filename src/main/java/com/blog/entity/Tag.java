package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;

/**
 * 标签实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_tag")
public class Tag extends BaseEntity<Tag> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 标签名称
     */
    @TableField("name")
    private String name;

    /**
     * 标签描述
     */
    @TableField("description")
    private String description;

    /**
     * 标签颜色
     */
    @TableField("color")
    private String color;

    /**
     * 排序值
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 标签状态（0：禁用，1：启用）
     */
    @TableField("status")
    private Integer status;

}