package com.common.scaffold.starter.redis.core;

public interface RedisOps {

    void set(String key, String value);

    void set(String key, String value, long ttlSeconds);

    String get(String key);

    void delete(String key);
}
