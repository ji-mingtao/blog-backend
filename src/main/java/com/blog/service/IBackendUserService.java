package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.BackendUserCreateDTO;
import com.blog.dto.BackendUserUpdateDTO;
import com.blog.entity.BackendUser;
import com.blog.vo.BackendUserVO;
import com.blog.vo.PageResultVO;

import java.util.List;

/**
 * 后台用户Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IBackendUserService extends IService<BackendUser> {

    /**
     * 根据用户名获取用户
     * @param username 用户名
     * @return 用户
     */
    BackendUserVO getByUsername(String username);



    /**
     * 获取用户角色
     * @param userId 用户ID
     * @return 角色列表
     */
    List<String> getUserRoles(Long userId);

    /**
     * 获取用户权限
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> getUserPermissions(Long userId);

    /**
     * 保存登录信息
     * @param userId 用户ID
     * @param ip IP地址
     */
    void saveLoginInfo(Long userId, String ip);

    /**
     * 更新用户信息
     *
     * @param backendUserUpdateDTO 用户信息
     * @return 更新后的用户
     */
    BackendUserVO updateUser(BackendUserUpdateDTO backendUserUpdateDTO);

    /**
     * 获取用户分页列表
     *
     * @param page     页码
     * @param pageSize 每页条数
     * @param keyword  搜索关键词
     * @return 用户分页列表
     */
    PageResultVO<BackendUserVO> getUserPage(Integer page, Integer pageSize, String keyword);

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    BackendUserVO getUserById(Long userId);

    /**
     * 创建用户
     *
     * @param backendUserCreateDTO 用户信息
     * @return 创建后的用户
     */
    BackendUserVO createUser(BackendUserCreateDTO backendUserCreateDTO);

    /**
     * 删除用户
     *
     * @param userId 用户ID
     */
    void deleteUser(Long userId);

    /**
     * 批量删除用户
     *
     * @param userIds 用户ID列表
     */
    void deleteUsers(List<Long> userIds);

    /**
     * 获取用户的角色列表
     *
     * @param userId 用户ID
     * @return 角色ID列表
     */
    List<Long> getUserRoleIds(Long userId);

    /**
     * 分配角色给用户
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    void assignRoles(Long userId, List<Long> roleIds);

    /**
     * 获取用户角色列表
     * @param userId 用户ID
     * @return 角色列表
     */
    List<String> getRoles(Long userId);

    /**
     * 获取用户权限列表
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> getPermissions(Long userId);

    
    /**
     * 生成后台用户JWT令牌
     *
     * @param user        后台用户
     * @param roles       角色列表
     * @param permissions 权限列表
     * @return JWT令牌
     */
    String generateToken(BackendUserVO user, List<String> roles, List<String> permissions);
}
