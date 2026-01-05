package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;

/**
 * 点赞实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_like")
public class Like extends BaseEntity<Like> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 目标ID
     */
    @TableField("target_id")
    private Long targetId;

    /**
     * 目标类型（0：文章，1：评论）
     */
    @TableField("target_type")
    private Integer targetType;

}