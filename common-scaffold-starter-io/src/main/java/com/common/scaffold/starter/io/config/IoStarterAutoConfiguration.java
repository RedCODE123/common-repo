package com.common.scaffold.starter.io.config;

import com.common.scaffold.starter.io.service.FileStorageService;
import com.common.scaffold.starter.io.service.LocalFileStorageService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(IoProperties.class)
@ConditionalOnProperty(prefix = "common.io", name = "enabled", havingValue = "true", matchIfMissing = true)
public class IoStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public FileStorageService fileStorageService(IoProperties ioProperties) {
        return new LocalFileStorageService(ioProperties);
    }
}
