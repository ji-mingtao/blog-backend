package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 权限Mapper接口
 *
 * @author blog
 * @since 2024-05-04
 */
@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {

}
