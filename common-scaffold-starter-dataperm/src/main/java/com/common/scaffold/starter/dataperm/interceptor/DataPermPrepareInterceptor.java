package com.common.scaffold.starter.dataperm.interceptor;

import com.common.scaffold.core.context.LoginUserContext;
import com.common.scaffold.core.context.LoginUserContextHolder;
import com.common.scaffold.core.dataperm.DataScope;
import com.common.scaffold.starter.dataperm.context.DataPermCondition;
import com.common.scaffold.starter.dataperm.context.DataPermConditionHolder;
import com.common.scaffold.starter.dataperm.provider.DataPermConditionResolver;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

public class DataPermPrepareInterceptor implements HandlerInterceptor {

    private final DataPermConditionResolver dataPermConditionResolver;

    public DataPermPrepareInterceptor(DataPermConditionResolver dataPermConditionResolver) {
        this.dataPermConditionResolver = dataPermConditionResolver;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        DataScope dataScope = resolveDataScope(handlerMethod);
        if (dataScope == null) {
            DataPermConditionHolder.clear();
            return true;
        }
        LoginUserContext loginUserContext = resolveLoginUserContext(request);
        DataPermCondition condition = dataPermConditionResolver.resolve(dataScope, loginUserContext);
        DataPermConditionHolder.set(condition);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        DataPermConditionHolder.clear();
    }

    private DataScope resolveDataScope(HandlerMethod handlerMethod) {
        Method method = handlerMethod.getMethod();
        DataScope onMethod = AnnotatedElementUtils.findMergedAnnotation(method, DataScope.class);
        if (onMethod != null) {
            return onMethod;
        }
        return AnnotatedElementUtils.findMergedAnnotation(handlerMethod.getBeanType(), DataScope.class);
    }

    private LoginUserContext resolveLoginUserContext(HttpServletRequest request) {
        LoginUserContext context = LoginUserContextHolder.get();
        if (context != null && context.getUserId() != null) {
            return context;
        }
        String headerUserId = request.getHeader("X-User-Id");
        if (headerUserId == null || headerUserId.trim().isEmpty()) {
            return context;
        }
        LoginUserContext fallback = new LoginUserContext();
        fallback.setUserId(headerUserId.trim());
        return fallback;
    }
}
