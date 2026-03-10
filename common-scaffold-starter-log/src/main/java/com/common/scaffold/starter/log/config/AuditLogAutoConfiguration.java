package com.common.scaffold.starter.log.config;

import com.common.scaffold.starter.log.collector.AuditLogCollector;
import com.common.scaffold.starter.log.collector.AuditLogHandlerInterceptor;
import com.common.scaffold.starter.log.collector.DefaultAuditLogCollector;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableConfigurationProperties(AuditLogProperties.class)
@ConditionalOnProperty(prefix = "common.log.audit", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AuditLogAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public AuditLogCollector auditLogCollector() {
        return new DefaultAuditLogCollector();
    }

    @Bean
    @ConditionalOnMissingBean
    public AuditLogHandlerInterceptor auditLogHandlerInterceptor(AuditLogCollector auditLogCollector,
                                                                 AuditLogProperties auditLogProperties) {
        return new AuditLogHandlerInterceptor(auditLogCollector, auditLogProperties);
    }

    @Bean
    @ConditionalOnMissingBean(name = "auditLogWebMvcConfigurer")
    public WebMvcConfigurer auditLogWebMvcConfigurer(final AuditLogHandlerInterceptor interceptor) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(interceptor).addPathPatterns("/**");
            }
        };
    }
}
