package com.blog.aspect;

import com.blog.annotation.RequiresPermission;
import com.blog.vo.ResponseVO;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 权限检查切面
 *
 * @author blog
 * @since 2024-05-04
 */
@Aspect
@Component
public class PermissionAspect {
    private static final Logger log = LoggerFactory.getLogger(PermissionAspect.class);

    /**
     * 环绕通知，检查权限
     */
    @Around("@annotation(com.blog.annotation.RequiresPermission)")
    public Object checkPermission(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取当前认证信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        // 检查用户是否已认证
        if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
            log.info("未登录用户尝试访问需要权限的接口: {}", joinPoint.getSignature().toShortString());
            return ResponseVO.fail(401, "未登录");
        }
        
        // 获取用户拥有的权限
        List<String> userPermissions = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
        
        // 记录用户权限
        log.info("用户 {} 拥有的权限: {}", authentication.getName(), userPermissions);
        
        // 获取方法上的@RequiresPermission注解
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        RequiresPermission annotation = signature.getMethod().getAnnotation(RequiresPermission.class);
        
        // 获取需要的权限
        String[] requiredPermissions = annotation.value();
        
        // 记录需要的权限
        log.info("接口 {} 需要的权限: {}", joinPoint.getSignature().toShortString(), Arrays.toString(requiredPermissions));
        
        // 检查用户是否拥有所需的权限
        boolean hasPermission = Arrays.stream(requiredPermissions)
                .allMatch(userPermissions::contains);
        
        if (!hasPermission) {
            log.info("用户 {} 没有访问接口 {} 的权限", authentication.getName(), joinPoint.getSignature().toShortString());
            return ResponseVO.fail(403, "没有权限");
        }
        
        // 执行原方法
        log.info("用户 {} 有权限访问接口 {}", authentication.getName(), joinPoint.getSignature().toShortString());
        return joinPoint.proceed();
    }
}
