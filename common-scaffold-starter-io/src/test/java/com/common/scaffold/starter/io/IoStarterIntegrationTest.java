package com.common.scaffold.starter.io;

import com.common.scaffold.starter.io.config.IoProperties;
import com.common.scaffold.starter.io.service.FileStorageService;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = IoStarterTestApplication.class,
        properties = {
                "common.io.enabled=true",
                "common.io.base-dir=target/test-io"
        }
)
public class IoStarterIntegrationTest {

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private IoProperties ioProperties;

    @Test
    public void shouldLoadIoBeans() {
        Assert.assertNotNull(fileStorageService);
        Assert.assertNotNull(ioProperties);
        Assert.assertTrue(ioProperties.getBaseDir().contains("target/test-io"));
    }
}
