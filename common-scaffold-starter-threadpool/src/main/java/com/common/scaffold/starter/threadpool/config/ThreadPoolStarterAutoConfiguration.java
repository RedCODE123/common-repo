package com.common.scaffold.starter.threadpool.config;

import com.common.scaffold.starter.threadpool.executor.DefaultTaskExecutorProvider;
import com.common.scaffold.starter.threadpool.executor.TaskExecutorProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableConfigurationProperties(ThreadPoolProperties.class)
@ConditionalOnProperty(prefix = "common.threadpool", name = "enabled", havingValue = "true", matchIfMissing = true)
public class ThreadPoolStarterAutoConfiguration {

    @Bean(name = "commonTaskExecutor")
    @ConditionalOnMissingBean(name = "commonTaskExecutor")
    public Executor commonTaskExecutor(ThreadPoolProperties threadPoolProperties) {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(threadPoolProperties.getCorePoolSize());
        executor.setMaxPoolSize(threadPoolProperties.getMaxPoolSize());
        executor.setQueueCapacity(threadPoolProperties.getQueueCapacity());
        executor.setThreadNamePrefix(threadPoolProperties.getThreadNamePrefix());
        executor.initialize();
        return executor;
    }

    @Bean
    @ConditionalOnMissingBean
    public TaskExecutorProvider taskExecutorProvider(Executor commonTaskExecutor) {
        return new DefaultTaskExecutorProvider((ThreadPoolTaskExecutor) commonTaskExecutor);
    }
}
