package com.common.scaffold.starter.monitor;

import com.common.scaffold.starter.monitor.core.SlowCallRecorder;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = MonitorStarterTestApplication.class,
        properties = {
                "common.monitor.enabled=true",
                "common.monitor.slow-call-threshold-ms=100"
        }
)
public class MonitorStarterIntegrationTest {

    @Autowired
    private SlowCallRecorder slowCallRecorder;

    @Test
    public void shouldRecordSlowCall() {
        Assert.assertNotNull(slowCallRecorder);
        slowCallRecorder.record("demoCall", 120);
        Assert.assertEquals(120, slowCallRecorder.lastElapsedMs());
        Assert.assertTrue(slowCallRecorder.isLastSlowCall());
    }
}
