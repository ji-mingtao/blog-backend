package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.PhoneLoginDTO;
import com.blog.dto.PhoneRegisterDTO;
import com.blog.dto.UserLoginDTO;
import com.blog.dto.UserRegisterDTO;
import com.blog.entity.FrontendUser;
import com.blog.vo.PageResultVO;
import com.blog.vo.UserVO;

import java.util.List;
import java.util.Map;

/**
 * 前台用户Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IFrontendUserService extends IService<FrontendUser> {

    /**
     * 手机号验证码登录
     * @param phoneLoginDTO 登录信息
     * @param ip IP地址
     * @return 登录结果
     */
    Map<String, Object> loginByPhone(PhoneLoginDTO phoneLoginDTO, String ip);

    /**
     * 手机号验证码注册
     * @param phoneRegisterDTO 注册信息
     * @return 注册后的用户
     */
    FrontendUser registerByPhone(PhoneRegisterDTO phoneRegisterDTO);

    /**
     * 根据手机号获取用户
     * @param phone 手机号
     * @return 用户
     */
    FrontendUser getByPhone(String phone);

    /**
     * 发送短信验证码
     * @param phone 手机号
     */
    void sendSmsCode(String phone);

    /**
     * 验证短信验证码
     * @param phone 手机号
     * @param smsCode 验证码
     * @return 是否验证通过
     */
    boolean verifySmsCode(String phone, String smsCode);

    /**
     * 注册用户
     * @param userRegisterDTO 注册信息
     * @return 注册后的用户
     */
    FrontendUser register(UserRegisterDTO userRegisterDTO);

    /**
     * 生成JWT令牌
     * @param user 用户
     * @return JWT令牌
     */
    String generateToken(FrontendUser user);

    /**
     * 手机号登录
     * @param phone 手机号
     * @return 用户信息
     */
    FrontendUser loginByPhone(String phone);
    
    /**
     * 手机号+密码登录
     * @param phone 手机号
     * @param password 密码
     * @return 用户信息
     */
    FrontendUser loginByPhoneAndPassword(String phone, String password);

    /**
     * 根据用户名获取用户
     * @param username 用户名
     * @return 用户
     */
    FrontendUser getByUsername(String username);

    /**
     * 获取用户信息
     * @param userId 用户ID
     * @return 用户
     */
    FrontendUser getUserById(Long userId);

    /**
     * 更新用户信息
     * @param user 用户信息
     * @return 更新后的用户
     */
    FrontendUser updateUser(FrontendUser user);

    /**
     * 保存登录信息
     * @param userId 用户ID
     * @param ip IP地址
     */
    void saveLoginInfo(Long userId, String ip);

    /**
     * 获取用户分页列表
     *
     * @param page     页码
     * @param pageSize 每页条数
     * @param keyword  搜索关键词
     * @return 用户分页列表
     */
    PageResultVO<FrontendUser> getUserPage(Integer page, Integer pageSize, String keyword);

    /**
     * 创建用户
     *
     * @param user 用户信息
     * @return 创建后的用户
     */
    FrontendUser createUser(FrontendUser user);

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
     * 转换为用户VO
     * @param user 用户实体
     * @return 用户VO
     */
    UserVO convertToUserVO(FrontendUser user);
}
