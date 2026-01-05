package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.PhoneLoginDTO;
import com.blog.dto.PhoneRegisterDTO;
import com.blog.entity.FrontendUser;
import com.blog.mapper.FrontendUserMapper;
import com.blog.service.IFrontendUserService;
import com.blog.dto.UserRegisterDTO;
import com.blog.vo.PageResultVO;
import com.blog.vo.UserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.blog.util.JwtUtil;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.blog.entity.Role;
import com.blog.entity.Permission;
import com.blog.mapper.RoleMapper;
import com.blog.mapper.PermissionMapper;

/**
 * 前台用户Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class FrontendUserServiceImpl extends ServiceImpl<FrontendUserMapper, FrontendUser> implements IFrontendUserService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private RoleMapper roleMapper;
    
    @Autowired
    private PermissionMapper permissionMapper;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Map<String, Object> loginByPhone(PhoneLoginDTO phoneLoginDTO, String ip) {
        // 根据手机号查询用户
        FrontendUser user = this.getByPhone(phoneLoginDTO.getPhone());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 验证用户状态
        if (user.getStatus() != 1) {
            throw new RuntimeException("用户已被禁用");
        }

        // 保存登录信息
        this.saveLoginInfo(user.getId(), ip);

        // 构建返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("user", user);
        // 角色和权限将在Controller层处理
        return result;
    }

    @Override
    public FrontendUser registerByPhone(PhoneRegisterDTO phoneRegisterDTO) {
        // 验证手机号是否已存在
        if (this.getByPhone(phoneRegisterDTO.getPhone()) != null) {
            throw new RuntimeException("手机号已被注册");
        }

        // 验证用户名是否已存在（如果提供了用户名）
        if (phoneRegisterDTO.getUsername() != null && !phoneRegisterDTO.getUsername().isEmpty()) {
            if (this.getByUsername(phoneRegisterDTO.getUsername()) != null) {
                throw new RuntimeException("用户名已被使用");
            }
        }

        // 创建用户对象
        FrontendUser user = BeanUtil.copyProperties(phoneRegisterDTO, FrontendUser.class);

        // 加密密码
        user.setPassword(passwordEncoder.encode(phoneRegisterDTO.getPassword()));

        // 设置默认昵称（如果未提供）
        if (user.getNickname() == null || user.getNickname().isEmpty()) {
            user.setNickname("用户" + phoneRegisterDTO.getPhone().substring(7));
        }

        // 设置默认状态为启用
        user.setStatus(1);

        // 保存用户
        this.save(user);

        return user;
    }

    @Override
    public FrontendUser getByPhone(String phone) {
        QueryWrapper<FrontendUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        return this.getOne(queryWrapper);
    }

    @Override
    public void sendSmsCode(String phone) {
        // 短信验证码发送逻辑，这里简单模拟
        System.out.println("发送短信验证码到: " + phone);
        // 实际项目中应该调用短信服务API
    }

    @Override
    public boolean verifySmsCode(String phone, String smsCode) {
        // 短信验证码验证逻辑，这里简单模拟
        // 实际项目中应该从缓存中获取验证码并验证
        return "123456".equals(smsCode); // 测试环境默认验证码
    }

    @Override
    public FrontendUser register(UserRegisterDTO userRegisterDTO) {
        // 验证用户名是否已存在
        if (this.getByUsername(userRegisterDTO.getUsername()) != null) {
            throw new RuntimeException("用户名已被使用");
        }

        // 验证邮箱是否已存在
        QueryWrapper<FrontendUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", userRegisterDTO.getEmail());
        if (this.getOne(queryWrapper) != null) {
            throw new RuntimeException("邮箱已被注册");
        }

        // 创建用户对象
        FrontendUser user = FrontendUser.builder()
                .username(userRegisterDTO.getUsername())
                .password(userRegisterDTO.getPassword())
                .email(userRegisterDTO.getEmail())
                .nickname(userRegisterDTO.getNickname() != null ? userRegisterDTO.getNickname() : userRegisterDTO.getUsername())
                .status(1)
                .build();

        // 保存用户
        this.save(user);
        return user;
    }

    @Override
    public String generateToken(FrontendUser user) {
        List<String> roles = this.getRoles(user.getId());
        List<String> permissions = this.getPermissions(user.getId());
        return jwtUtil.generateFrontendToken(user.getUsername(), roles, permissions);
    }

    @Override
    public FrontendUser loginByPhone(String phone) {
        // 根据手机号查询用户
        FrontendUser user = this.getByPhone(phone);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 验证用户状态
        if (user.getStatus() != 1) {
            throw new RuntimeException("用户已被禁用");
        }

        return user;
    }
    
    @Override
    public FrontendUser loginByPhoneAndPassword(String phone, String password) {
        // 根据手机号查询用户
        FrontendUser user = this.getByPhone(phone);
        if (user == null) {
            // 用户不存在
            return null;
        }
        // 验证密码
        if (!passwordEncoder.matches(password, user.getPassword())) {
            // 密码错误
            return null;
        }
        // 验证用户状态
        if (user.getStatus() != 1) {
            throw new RuntimeException("用户已被禁用");
        }
        // 更新登录时间
        user.setLastLoginTime(LocalDateTime.now());
        this.updateById(user);
        return user;
    }

    @Override
    public FrontendUser getByUsername(String username) {
        QueryWrapper<FrontendUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return this.getOne(queryWrapper);
    }

    @Override
    public FrontendUser getUserById(Long userId) {
        return this.getById(userId);
    }
    


    @Override
    public FrontendUser updateUser(FrontendUser user) {
        // 不允许更新密码（密码需要单独处理）
        user.setPassword(null);
        this.updateById(user);
        return this.getById(user.getId());
    }

    @Override
    public void saveLoginInfo(Long userId, String ip) {
        FrontendUser user = this.getById(userId);
        if (user != null) {
            user.setLastLoginTime(LocalDateTime.now());
            user.setLastLoginIp(ip);
            this.updateById(user);
        }
    }

    @Override
    public PageResultVO<FrontendUser> getUserPage(Integer page, Integer pageSize, String keyword) {
        QueryWrapper<FrontendUser> queryWrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like("username", keyword)
                    .or().like("nickname", keyword)
                    .or().like("phone", keyword);
        }
        // 按创建时间倒序排序
        queryWrapper.orderByDesc("create_time");

        Page<FrontendUser> userPage = this.page(new Page<>(page, pageSize), queryWrapper);

        return new PageResultVO<>(userPage.getRecords(), userPage.getTotal(), pageSize, page);
    }

    @Override
    public FrontendUser createUser(FrontendUser user) {
        // 加密密码
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // 设置默认状态
        user.setStatus(1);
        this.save(user);
        return user;
    }

    @Override
    public void deleteUser(Long userId) {
        this.removeById(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUsers(List<Long> userIds) {
        this.removeByIds(userIds);
    }

    @Override
    public List<String> getRoles(Long userId) {
        // 前台用户只需要一个默认角色，不需要复杂的权限管理
        return List.of("ROLE_FRONTEND_USER");
    }

    @Override
    public List<String> getPermissions(Long userId) {
        // 前台用户不需要具体权限，返回空列表
        return List.of();
    }

    @Override
    public UserVO convertToUserVO(FrontendUser user) {
        UserVO userVO = UserVO.builder().build();
        userVO.setId(user.getId());
        userVO.setUsername(user.getUsername());
        userVO.setNickname(user.getNickname());
        userVO.setEmail(user.getEmail());
        userVO.setPhone(user.getPhone());
        userVO.setAvatar(user.getAvatar());
        userVO.setCreatedAt(user.getCreateTime());
        userVO.setUpdatedAt(user.getUpdateTime());
        return userVO;
    }
}
