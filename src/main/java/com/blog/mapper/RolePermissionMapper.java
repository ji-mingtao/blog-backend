package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.entity.RolePermission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 角色权限关联Mapper接口
 *
 * @author blog
 * @since 2024-05-04
 */
@Mapper
public interface RolePermissionMapper extends BaseMapper<RolePermission> {

}
