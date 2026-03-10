package com.common.scaffold.starter.log;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class AuditLogCollectorTestConfiguration {

    @Bean
    public CaptureAuditLogCollector captureAuditLogCollector() {
        return new CaptureAuditLogCollector();
    }
}
