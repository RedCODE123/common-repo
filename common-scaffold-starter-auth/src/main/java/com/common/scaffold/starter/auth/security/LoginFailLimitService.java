package com.common.scaffold.starter.auth.security;

import com.common.scaffold.common.exception.CommonException;
import com.common.scaffold.common.exception.ErrorCodeEnum;
import com.common.scaffold.core.auth.LoginFailLimitProvider;
import com.common.scaffold.starter.auth.config.AuthProperties;

public class LoginFailLimitService {

    private final LoginFailLimitProvider loginFailLimitProvider;
    private final AuthProperties authProperties;

    public LoginFailLimitService(LoginFailLimitProvider loginFailLimitProvider,
                                 AuthProperties authProperties) {
        this.loginFailLimitProvider = loginFailLimitProvider;
        this.authProperties = authProperties;
    }

    public void checkLoginAllowed(String key) {
        if (!authProperties.isEnableLoginFailLimit()) {
            return;
        }
        String normalized = normalizeKey(key);
        if (normalized == null) {
            return;
        }
        if (loginFailLimitProvider.isBlocked(normalized)) {
            throw new CommonException(ErrorCodeEnum.LOGIN_BLOCKED);
        }
    }

    public void recordLoginFailure(String key) {
        if (!authProperties.isEnableLoginFailLimit()) {
            return;
        }
        String normalized = normalizeKey(key);
        if (normalized == null) {
            return;
        }
        loginFailLimitProvider.recordFailure(
                normalized,
                authProperties.getLoginFailMaxCount(),
                authProperties.getLoginFailWindowSeconds(),
                authProperties.getLoginFailLockSeconds());
    }

    public void recordLoginSuccess(String key) {
        if (!authProperties.isEnableLoginFailLimit()) {
            return;
        }
        String normalized = normalizeKey(key);
        if (normalized == null) {
            return;
        }
        loginFailLimitProvider.clearFailures(normalized);
    }

    private String normalizeKey(String key) {
        if (key == null) {
            return null;
        }
        String value = key.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value;
    }
}
