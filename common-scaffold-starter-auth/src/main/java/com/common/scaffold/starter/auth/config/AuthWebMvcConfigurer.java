package com.common.scaffold.starter.auth.config;

import com.common.scaffold.core.auth.AccessRateLimitProvider;
import com.common.scaffold.starter.auth.interceptor.AccessRateLimitInterceptor;
import com.common.scaffold.starter.auth.interceptor.AuthAnnotationInterceptor;
import com.common.scaffold.starter.auth.interceptor.LoginUserContextInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

public class AuthWebMvcConfigurer implements WebMvcConfigurer {

    private final AuthProperties authProperties;
    private final AccessRateLimitProvider accessRateLimitProvider;

    public AuthWebMvcConfigurer(AuthProperties authProperties,
                                AccessRateLimitProvider accessRateLimitProvider) {
        this.authProperties = authProperties;
        this.accessRateLimitProvider = accessRateLimitProvider;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        List<String> includePaths = authProperties.getIncludePaths();
        List<String> excludePaths = authProperties.getExcludePaths();

        registry.addInterceptor(new AccessRateLimitInterceptor(accessRateLimitProvider, authProperties))
                .addPathPatterns(includePaths)
                .excludePathPatterns(excludePaths);

        registry.addInterceptor(new AuthAnnotationInterceptor())
                .addPathPatterns(includePaths)
                .excludePathPatterns(excludePaths);

        registry.addInterceptor(new LoginUserContextInterceptor())
                .addPathPatterns(includePaths)
                .excludePathPatterns(excludePaths);
    }
}
