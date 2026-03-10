package com.common.scaffold.starter.mq;

import com.common.scaffold.starter.mq.core.InMemoryMessagePublisher;
import com.common.scaffold.starter.mq.core.MessagePublisher;
import com.common.scaffold.starter.mq.core.RetryPolicy;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = MqStarterTestApplication.class,
        properties = {
                "common.mq.enabled=true",
                "common.mq.topic-prefix=demo."
        }
)
public class MqStarterIntegrationTest {

    @Autowired
    private MessagePublisher messagePublisher;

    @Autowired
    private RetryPolicy retryPolicy;

    @Test
    public void shouldLoadMqBeans() {
        Assert.assertNotNull(messagePublisher);
        Assert.assertNotNull(retryPolicy);
        Assert.assertEquals(3, retryPolicy.maxRetries());
    }

    @Test
    public void shouldApplyTopicPrefix() {
        Assert.assertTrue(messagePublisher instanceof InMemoryMessagePublisher);
        InMemoryMessagePublisher publisher = (InMemoryMessagePublisher) messagePublisher;
        publisher.publish("order.created", "payload");
        Assert.assertEquals("demo.order.created", publisher.getLastTopic());
        Assert.assertEquals("payload", publisher.getLastPayload());
    }
}
