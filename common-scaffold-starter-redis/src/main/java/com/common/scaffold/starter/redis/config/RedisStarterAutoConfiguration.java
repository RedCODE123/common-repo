package com.common.scaffold.starter.redis.config;

import com.common.scaffold.starter.redis.core.DefaultRedisOps;
import com.common.scaffold.starter.redis.core.RedisOps;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
@EnableConfigurationProperties(RedisStarterProperties.class)
@ConditionalOnProperty(prefix = "common.redis", name = "enabled", havingValue = "true", matchIfMissing = true)
public class RedisStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public RedisOps redisOps(StringRedisTemplate stringRedisTemplate, RedisStarterProperties redisStarterProperties) {
        return new DefaultRedisOps(stringRedisTemplate, redisStarterProperties);
    }
}
