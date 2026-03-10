package com.common.scaffold.starter.monitor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "common.monitor")
public class MonitorProperties {

    private boolean enabled = true;
    private long slowCallThresholdMs = 500;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public long getSlowCallThresholdMs() {
        return slowCallThresholdMs;
    }

    public void setSlowCallThresholdMs(long slowCallThresholdMs) {
        this.slowCallThresholdMs = slowCallThresholdMs;
    }
}
