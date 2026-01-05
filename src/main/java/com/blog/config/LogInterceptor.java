package com.blog.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;

/**
 * 全局日志拦截器
 *
 * @author blog
 * @since 2024-05-04
 */
@Component
public class LogInterceptor implements HandlerInterceptor {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(LogInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 记录请求开始时间
        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);
        
        // 记录请求信息
        logger.info("Request: {} {} - IP: {}, User-Agent: {}",
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr(),
                request.getHeader("User-Agent"));
        
        // 记录请求参数
        if (request.getParameterMap() != null && !request.getParameterMap().isEmpty()) {
            StringBuilder params = new StringBuilder();
            request.getParameterMap().forEach((key, value) -> {
                params.append(key).append("=");
                if (value != null) {
                    for (int i = 0; i < value.length; i++) {
                        if (i > 0) {
                            params.append(",");
                        }
                        params.append(value[i]);
                    }
                }
                params.append("&");
            });
            if (params.length() > 0) {
                params.deleteCharAt(params.length() - 1);
                logger.info("Request Params: {}", params.toString());
            }
        }
        
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // 可以在这里添加响应前的处理逻辑
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 计算处理时间
        long startTime = (long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long handlingTime = endTime - startTime;
        
        // 记录响应信息
        logger.info("Response: {} {} - Status: {}, Handling Time: {}ms",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus(),
                handlingTime);
        
        // 如果有异常，记录异常信息
        if (ex != null) {
            logger.error("Exception occurred: {}", ex.getMessage(), ex);
        }
    }
}