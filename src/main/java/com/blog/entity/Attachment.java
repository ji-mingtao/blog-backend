package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;

/**
 * 附件实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("blog_attachment")
public class Attachment extends BaseEntity<Attachment> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 原始文件名
     */
    @TableField("original_name")
    private String originalName;

    /**
     * 存储文件名
     */
    @TableField("storage_name")
    private String storageName;

    /**
     * 文件路径
     */
    @TableField("path")
    private String path;

    /**
     * 文件URL
     */
    @TableField("url")
    private String url;

    /**
     * 文件大小（字节）
     */
    @TableField("size")
    private Long size;

    /**
     * 文件类型
     */
    @TableField("type")
    private String type;

    /**
     * 文件后缀
     */
    @TableField("suffix")
    private String suffix;

    /**
     * 附件类型（0：图片，1：文档，2：视频，3：其他）
     */
    @TableField("attachment_type")
    private Integer attachmentType;

    /**
     * 上传用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 关联ID
     */
    @TableField("relation_id")
    private Long relationId;

    /**
     * 关联类型
     */
    @TableField("relation_type")
    private String relationType;

    /**
     * 附件状态（0：禁用，1：启用）
     */
    @TableField("status")
    private Integer status;

}