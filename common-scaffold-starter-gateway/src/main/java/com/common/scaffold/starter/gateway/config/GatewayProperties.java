package com.common.scaffold.starter.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "common.gateway")
public class GatewayProperties {

    private boolean enabled = true;
    private String authHeader = "X-Auth-Token";
    private String requiredToken = "common-gateway-token";

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getAuthHeader() {
        return authHeader;
    }

    public void setAuthHeader(String authHeader) {
        this.authHeader = authHeader;
    }

    public String getRequiredToken() {
        return requiredToken;
    }

    public void setRequiredToken(String requiredToken) {
        this.requiredToken = requiredToken;
    }
}
