package com.common.scaffold.starter.mq.config;

import com.common.scaffold.starter.mq.core.FixedRetryPolicy;
import com.common.scaffold.starter.mq.core.InMemoryMessagePublisher;
import com.common.scaffold.starter.mq.core.MessagePublisher;
import com.common.scaffold.starter.mq.core.RetryPolicy;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MqProperties.class)
@ConditionalOnProperty(prefix = "common.mq", name = "enabled", havingValue = "true", matchIfMissing = true)
public class MqStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public RetryPolicy retryPolicy() {
        return new FixedRetryPolicy(3);
    }

    @Bean
    @ConditionalOnMissingBean
    public MessagePublisher messagePublisher(MqProperties mqProperties) {
        return new InMemoryMessagePublisher(mqProperties);
    }
}
