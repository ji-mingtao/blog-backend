package com.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serial;

/**
 * 后台用户角色关联实体类
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_backend_user_role")
public class BackendUserRole extends BaseEntity<BackendUserRole> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 后台用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 角色ID
     */
    @TableField("role_id")
    private Long roleId;

    // 手动添加getId方法
    @Override
    public Long getId() {
        return super.getId();
    }
}