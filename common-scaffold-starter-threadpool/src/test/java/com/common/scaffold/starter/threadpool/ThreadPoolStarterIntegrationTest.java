package com.common.scaffold.starter.threadpool;

import com.common.scaffold.starter.threadpool.config.ThreadPoolProperties;
import com.common.scaffold.starter.threadpool.executor.TaskExecutorProvider;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = ThreadPoolStarterTestApplication.class,
        properties = {
                "common.threadpool.enabled=true",
                "common.threadpool.core-pool-size=2",
                "common.threadpool.max-pool-size=4",
                "common.threadpool.queue-capacity=10",
                "common.threadpool.thread-name-prefix=test-pool-"
        }
)
public class ThreadPoolStarterIntegrationTest {

    @Autowired
    private TaskExecutorProvider taskExecutorProvider;

    @Autowired
    private ThreadPoolProperties threadPoolProperties;

    @Test
    public void shouldLoadProviderAndProperties() {
        Assert.assertNotNull(taskExecutorProvider);
        Assert.assertNotNull(threadPoolProperties);
        Assert.assertEquals(2, threadPoolProperties.getCorePoolSize());
        Assert.assertEquals("test-pool-", threadPoolProperties.getThreadNamePrefix());
    }

    @Test
    public void shouldExposeThreadPoolTaskExecutor() {
        Assert.assertTrue(taskExecutorProvider.taskExecutor() instanceof ThreadPoolTaskExecutor);
    }
}
