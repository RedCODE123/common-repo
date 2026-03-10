package com.common.scaffold.starter.redis;

import com.common.scaffold.starter.redis.core.RedisOps;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = {RedisStarterTestApplication.class, RedisMockConfiguration.class},
        properties = {
                "common.redis.enabled=true",
                "common.redis.key-prefix=test:",
                "common.redis.default-ttl-seconds=10"
        }
)
public class RedisStarterIntegrationTest {

    @Autowired
    private RedisOps redisOps;

    @Test
    public void shouldLoadRedisOpsBean() {
        Assert.assertNotNull(redisOps);
    }
}
