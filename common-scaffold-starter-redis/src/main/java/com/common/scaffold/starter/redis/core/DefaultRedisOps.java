package com.common.scaffold.starter.redis.core;

import com.common.scaffold.starter.redis.config.RedisStarterProperties;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.TimeUnit;

public class DefaultRedisOps implements RedisOps {

    private final StringRedisTemplate stringRedisTemplate;
    private final RedisStarterProperties redisStarterProperties;

    public DefaultRedisOps(StringRedisTemplate stringRedisTemplate, RedisStarterProperties redisStarterProperties) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.redisStarterProperties = redisStarterProperties;
    }

    @Override
    public void set(String key, String value) {
        set(key, value, redisStarterProperties.getDefaultTtlSeconds());
    }

    @Override
    public void set(String key, String value, long ttlSeconds) {
        String fullKey = buildKey(key);
        if (ttlSeconds > 0) {
            stringRedisTemplate.opsForValue().set(fullKey, value, ttlSeconds, TimeUnit.SECONDS);
            return;
        }
        stringRedisTemplate.opsForValue().set(fullKey, value);
    }

    @Override
    public String get(String key) {
        return stringRedisTemplate.opsForValue().get(buildKey(key));
    }

    @Override
    public void delete(String key) {
        stringRedisTemplate.delete(buildKey(key));
    }

    private String buildKey(String key) {
        String prefix = redisStarterProperties.getKeyPrefix() == null ? "" : redisStarterProperties.getKeyPrefix();
        return prefix + key;
    }
}
