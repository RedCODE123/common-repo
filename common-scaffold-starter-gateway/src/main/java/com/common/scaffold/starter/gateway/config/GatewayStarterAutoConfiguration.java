package com.common.scaffold.starter.gateway.config;

import com.common.scaffold.starter.gateway.web.GatewayAuthInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableConfigurationProperties(GatewayProperties.class)
@ConditionalOnProperty(prefix = "common.gateway", name = "enabled", havingValue = "true", matchIfMissing = true)
public class GatewayStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public GatewayAuthInterceptor gatewayAuthInterceptor(GatewayProperties gatewayProperties) {
        return new GatewayAuthInterceptor(gatewayProperties);
    }

    @Bean
    @ConditionalOnMissingBean(name = "gatewayWebMvcConfigurer")
    public WebMvcConfigurer gatewayWebMvcConfigurer(final GatewayAuthInterceptor gatewayAuthInterceptor) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(gatewayAuthInterceptor)
                        .addPathPatterns("/**")
                        .excludePathPatterns("/error", "/actuator/**");
            }
        };
    }
}
