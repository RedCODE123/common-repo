package com.common.scaffold.starter.io;

import com.common.scaffold.starter.io.config.IoProperties;
import com.common.scaffold.starter.io.service.LocalFileStorageService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class LocalFileStorageServiceTest {

    private LocalFileStorageService localFileStorageService;

    @Before
    public void setUp() {
        IoProperties ioProperties = new IoProperties();
        ioProperties.setBaseDir("target/local-io-test");
        localFileStorageService = new LocalFileStorageService(ioProperties);
    }

    @Test
    public void shouldSaveReadAndDelete() throws Exception {
        String path = localFileStorageService.save("a/b/test.txt", "hello".getBytes(StandardCharsets.UTF_8));
        Assert.assertEquals("a/b/test.txt", path);

        byte[] data = localFileStorageService.read("a/b/test.txt");
        Assert.assertEquals("hello", new String(data, StandardCharsets.UTF_8));

        Assert.assertTrue(localFileStorageService.delete("a/b/test.txt"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectPathTraversal() throws Exception {
        localFileStorageService.read("../outside.txt");
    }

    @Test
    public void shouldDeleteNothingWhenMissing() throws Exception {
        new File("target/local-io-test/not-exist.txt").delete();
        Assert.assertFalse(localFileStorageService.delete("not-exist.txt"));
    }
}
