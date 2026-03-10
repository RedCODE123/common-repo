package com.common.scaffold.starter.monitor.config;

import com.common.scaffold.starter.monitor.core.DefaultSlowCallRecorder;
import com.common.scaffold.starter.monitor.core.SlowCallRecorder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MonitorProperties.class)
@ConditionalOnProperty(prefix = "common.monitor", name = "enabled", havingValue = "true", matchIfMissing = true)
public class MonitorStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public SlowCallRecorder slowCallRecorder(MonitorProperties monitorProperties) {
        return new DefaultSlowCallRecorder(monitorProperties.getSlowCallThresholdMs());
    }
}
