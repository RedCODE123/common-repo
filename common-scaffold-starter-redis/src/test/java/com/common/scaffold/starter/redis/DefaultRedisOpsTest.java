package com.common.scaffold.starter.redis;

import com.common.scaffold.starter.redis.config.RedisStarterProperties;
import com.common.scaffold.starter.redis.core.DefaultRedisOps;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

public class DefaultRedisOpsTest {

    private StringRedisTemplate stringRedisTemplate;
    private ValueOperations<String, String> valueOperations;
    private DefaultRedisOps defaultRedisOps;

    @Before
    public void setUp() {
        stringRedisTemplate = Mockito.mock(StringRedisTemplate.class);
        valueOperations = Mockito.mock(ValueOperations.class);
        Mockito.when(stringRedisTemplate.opsForValue()).thenReturn(valueOperations);
        RedisStarterProperties properties = new RedisStarterProperties();
        properties.setKeyPrefix("demo:");
        properties.setDefaultTtlSeconds(30);
        defaultRedisOps = new DefaultRedisOps(stringRedisTemplate, properties);
    }

    @Test
    public void shouldSetWithDefaultTtl() {
        defaultRedisOps.set("k1", "v1");
        Mockito.verify(valueOperations).set("demo:k1", "v1", 30, TimeUnit.SECONDS);
    }

    @Test
    public void shouldSetWithoutTtlWhenTtlNonPositive() {
        defaultRedisOps.set("k2", "v2", 0);
        Mockito.verify(valueOperations).set("demo:k2", "v2");
    }

    @Test
    public void shouldGetAndDeleteWithPrefix() {
        defaultRedisOps.get("k3");
        defaultRedisOps.delete("k4");
        Mockito.verify(valueOperations).get("demo:k3");
        Mockito.verify(stringRedisTemplate).delete("demo:k4");
    }
}
