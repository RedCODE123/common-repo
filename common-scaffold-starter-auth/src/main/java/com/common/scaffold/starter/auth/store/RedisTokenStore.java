package com.common.scaffold.starter.auth.store;

import com.common.scaffold.core.auth.TokenStore;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.TimeUnit;

public class RedisTokenStore implements TokenStore {

    private final StringRedisTemplate stringRedisTemplate;
    private final RedisTemplate<String, Object> objectRedisTemplate;

    public RedisTokenStore(StringRedisTemplate stringRedisTemplate, RedisTemplate<String, Object> objectRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.objectRedisTemplate = objectRedisTemplate;
    }

    @Override
    public String getString(String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }

    @Override
    public void setString(String key, String value, long timeoutSeconds) {
        if (timeoutSeconds < 0) {
            stringRedisTemplate.opsForValue().set(key, value);
            return;
        }
        stringRedisTemplate.opsForValue().set(key, value, timeoutSeconds, TimeUnit.SECONDS);
    }

    @Override
    public void delete(String key) {
        stringRedisTemplate.delete(key);
    }

    @Override
    public long getTimeout(String key) {
        Long ttl = stringRedisTemplate.getExpire(key, TimeUnit.SECONDS);
        return ttl == null ? -2 : ttl;
    }

    @Override
    public void updateTimeout(String key, long timeoutSeconds) {
        if (timeoutSeconds < 0) {
            stringRedisTemplate.persist(key);
            return;
        }
        stringRedisTemplate.expire(key, timeoutSeconds, TimeUnit.SECONDS);
    }

    @Override
    public Object getObject(String key) {
        return objectRedisTemplate.opsForValue().get(key);
    }

    @Override
    public void setObject(String key, Object value, long timeoutSeconds) {
        if (timeoutSeconds < 0) {
            objectRedisTemplate.opsForValue().set(key, value);
            return;
        }
        objectRedisTemplate.opsForValue().set(key, value, timeoutSeconds, TimeUnit.SECONDS);
    }

    @Override
    public void updateObject(String key, Object value) {
        long timeout = getObjectTimeout(key);
        if (timeout == -2) {
            return;
        }
        setObject(key, value, timeout);
    }

    @Override
    public void deleteObject(String key) {
        objectRedisTemplate.delete(key);
    }

    @Override
    public long getObjectTimeout(String key) {
        Long ttl = objectRedisTemplate.getExpire(key, TimeUnit.SECONDS);
        return ttl == null ? -2 : ttl;
    }

    @Override
    public void updateObjectTimeout(String key, long timeoutSeconds) {
        if (timeoutSeconds < 0) {
            objectRedisTemplate.persist(key);
            return;
        }
        objectRedisTemplate.expire(key, timeoutSeconds, TimeUnit.SECONDS);
    }
}
