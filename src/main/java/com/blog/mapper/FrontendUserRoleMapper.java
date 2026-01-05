package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.entity.FrontendUserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 前台用户角色关联Mapper接口
 *
 * @author blog
 * @since 2024-05-04
 */
@Mapper
public interface FrontendUserRoleMapper extends BaseMapper<FrontendUserRole> {

}