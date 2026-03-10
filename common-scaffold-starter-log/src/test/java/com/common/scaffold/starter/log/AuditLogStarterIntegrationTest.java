package com.common.scaffold.starter.log;

import com.common.scaffold.starter.log.config.AuditLogProperties;
import com.common.scaffold.starter.log.model.AuditLogRecord;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = {AuditLogStarterTestApplication.class, AuditLogTestController.class, AuditLogCollectorTestConfiguration.class},
        properties = {
                "common.log.audit.enabled=true",
                "common.log.audit.mask-sensitive=true"
        })
@AutoConfigureMockMvc
public class AuditLogStarterIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CaptureAuditLogCollector captureAuditLogCollector;

    @Autowired
    private AuditLogProperties auditLogProperties;

    @Before
    public void setUp() {
        captureAuditLogCollector.clear();
    }

    @Test
    public void shouldCollectAuditLogOnRequest() throws Exception {
        mockMvc.perform(get("/audit/ping").param("keyword", "art").param("password", "123456"))
                .andExpect(status().isOk());

        Assert.assertEquals(1, captureAuditLogCollector.getRecords().size());
        AuditLogRecord record = captureAuditLogCollector.getRecords().get(0);
        Assert.assertEquals("GET", record.getMethod());
        Assert.assertEquals("/audit/ping", record.getUri());
        Assert.assertEquals(200, record.getStatus());
        Assert.assertTrue(record.isSuccess());
        Assert.assertTrue(record.getCostMs() >= 0);
        Assert.assertTrue(record.getParams().contains("\"keyword\":\"art\""));
        Assert.assertTrue(record.getParams().contains("\"password\":\"***\""));
    }

    @Test
    public void shouldExposeDefaultProperties() {
        Assert.assertTrue(auditLogProperties.isEnabled());
        Assert.assertTrue(auditLogProperties.isMaskSensitive());
    }
}
