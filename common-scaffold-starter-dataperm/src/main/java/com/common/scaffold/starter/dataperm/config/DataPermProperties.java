package com.common.scaffold.starter.dataperm.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "common.dataperm")
public class DataPermProperties {

    private boolean enabled = true;
    private boolean denyWhenNoUser = true;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isDenyWhenNoUser() {
        return denyWhenNoUser;
    }

    public void setDenyWhenNoUser(boolean denyWhenNoUser) {
        this.denyWhenNoUser = denyWhenNoUser;
    }
}
