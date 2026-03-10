package com.common.scaffold.starter.auth.interceptor;

import com.common.scaffold.common.exception.CommonException;
import com.common.scaffold.common.exception.ErrorCodeEnum;
import com.common.scaffold.core.auth.AccessRateLimitProvider;
import com.common.scaffold.core.auth.annotation.AccessRateLimit;
import com.common.scaffold.starter.auth.config.AuthProperties;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

public class AccessRateLimitInterceptor implements HandlerInterceptor {

    private final AccessRateLimitProvider accessRateLimitProvider;
    private final AuthProperties authProperties;

    public AccessRateLimitInterceptor(AccessRateLimitProvider accessRateLimitProvider,
                                      AuthProperties authProperties) {
        this.accessRateLimitProvider = accessRateLimitProvider;
        this.authProperties = authProperties;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!authProperties.isEnableAccessRateLimit()) {
            return true;
        }
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();
        Class<?> beanType = handlerMethod.getBeanType();

        AccessRateLimit accessRateLimit = findMergedAnnotation(method, beanType);
        if (accessRateLimit == null) {
            return true;
        }

        int limit = accessRateLimit.limit() > 0
                ? accessRateLimit.limit()
                : authProperties.getAccessRateLimitCount();
        int windowSeconds = accessRateLimit.windowSeconds() > 0
                ? accessRateLimit.windowSeconds()
                : authProperties.getAccessRateLimitWindowSeconds();

        String key = buildRateLimitKey(accessRateLimit, request, handlerMethod);
        boolean allowed = accessRateLimitProvider.tryAcquire(key, limit, windowSeconds);
        if (!allowed) {
            throw new CommonException(ErrorCodeEnum.TOO_MANY_REQUESTS);
        }
        return true;
    }

    private AccessRateLimit findMergedAnnotation(Method method, Class<?> beanType) {
        AccessRateLimit methodAnn = AnnotatedElementUtils.findMergedAnnotation(method, AccessRateLimit.class);
        if (methodAnn != null) {
            return methodAnn;
        }
        return AnnotatedElementUtils.findMergedAnnotation(beanType, AccessRateLimit.class);
    }

    private String buildRateLimitKey(AccessRateLimit accessRateLimit,
                                     HttpServletRequest request,
                                     HandlerMethod handlerMethod) {
        String customKey = accessRateLimit.key();
        if (customKey != null && !customKey.trim().isEmpty()) {
            return "auth:rate:" + customKey.trim();
        }
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String handler = handlerMethod.getBeanType().getName() + "#" + handlerMethod.getMethod().getName();
        return "auth:rate:" + method + ":" + uri + ":" + handler;
    }
}
