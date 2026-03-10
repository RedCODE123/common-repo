package com.common.scaffold.starter.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "common.auth")
public class AuthProperties {
    private boolean enabled = true;
    private boolean enableGlobalCheck = true;
    private AuthStoreType storeType = AuthStoreType.MEMORY;
    private long defaultTimeoutSeconds = 2592000L;
    private String tokenName = "common-token";
    private String tokenHeader = "Authorization";
    private List<String> includePaths = new ArrayList<>();
    private List<String> excludePaths = new ArrayList<>();
    private boolean enableAccessRateLimit = false;
    private int accessRateLimitCount = 60;
    private int accessRateLimitWindowSeconds = 60;
    private boolean enableLoginFailLimit = false;
    private int loginFailMaxCount = 5;
    private int loginFailWindowSeconds = 300;
    private int loginFailLockSeconds = 600;

    public AuthProperties() {
        includePaths.add("/**");
        excludePaths.add("/error");
        excludePaths.add("/actuator/**");
        excludePaths.add("/swagger-ui.html");
        excludePaths.add("/swagger-ui/**");
        excludePaths.add("/v2/api-docs");
        excludePaths.add("/v3/api-docs/**");
        excludePaths.add("/webjars/**");
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isEnableGlobalCheck() {
        return enableGlobalCheck;
    }

    public void setEnableGlobalCheck(boolean enableGlobalCheck) {
        this.enableGlobalCheck = enableGlobalCheck;
    }

    public AuthStoreType getStoreType() {
        return storeType;
    }

    public void setStoreType(AuthStoreType storeType) {
        this.storeType = storeType;
    }

    public long getDefaultTimeoutSeconds() {
        return defaultTimeoutSeconds;
    }

    public void setDefaultTimeoutSeconds(long defaultTimeoutSeconds) {
        this.defaultTimeoutSeconds = defaultTimeoutSeconds;
    }

    public String getTokenName() {
        return tokenName;
    }

    public void setTokenName(String tokenName) {
        this.tokenName = tokenName;
    }

    public String getTokenHeader() {
        return tokenHeader;
    }

    public void setTokenHeader(String tokenHeader) {
        this.tokenHeader = tokenHeader;
    }

    public List<String> getIncludePaths() {
        return includePaths;
    }

    public void setIncludePaths(List<String> includePaths) {
        this.includePaths = includePaths;
    }

    public List<String> getExcludePaths() {
        return excludePaths;
    }

    public void setExcludePaths(List<String> excludePaths) {
        this.excludePaths = excludePaths;
    }

    public boolean isEnableAccessRateLimit() {
        return enableAccessRateLimit;
    }

    public void setEnableAccessRateLimit(boolean enableAccessRateLimit) {
        this.enableAccessRateLimit = enableAccessRateLimit;
    }

    public int getAccessRateLimitCount() {
        return accessRateLimitCount;
    }

    public void setAccessRateLimitCount(int accessRateLimitCount) {
        this.accessRateLimitCount = accessRateLimitCount;
    }

    public int getAccessRateLimitWindowSeconds() {
        return accessRateLimitWindowSeconds;
    }

    public void setAccessRateLimitWindowSeconds(int accessRateLimitWindowSeconds) {
        this.accessRateLimitWindowSeconds = accessRateLimitWindowSeconds;
    }

    public boolean isEnableLoginFailLimit() {
        return enableLoginFailLimit;
    }

    public void setEnableLoginFailLimit(boolean enableLoginFailLimit) {
        this.enableLoginFailLimit = enableLoginFailLimit;
    }

    public int getLoginFailMaxCount() {
        return loginFailMaxCount;
    }

    public void setLoginFailMaxCount(int loginFailMaxCount) {
        this.loginFailMaxCount = loginFailMaxCount;
    }

    public int getLoginFailWindowSeconds() {
        return loginFailWindowSeconds;
    }

    public void setLoginFailWindowSeconds(int loginFailWindowSeconds) {
        this.loginFailWindowSeconds = loginFailWindowSeconds;
    }

    public int getLoginFailLockSeconds() {
        return loginFailLockSeconds;
    }

    public void setLoginFailLockSeconds(int loginFailLockSeconds) {
        this.loginFailLockSeconds = loginFailLockSeconds;
    }
}
