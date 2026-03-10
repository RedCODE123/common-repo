package com.common.scaffold.starter.log.collector;

import com.common.scaffold.starter.log.model.AuditLogRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultAuditLogCollector implements AuditLogCollector {

    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultAuditLogCollector.class);

    @Override
    public void collect(AuditLogRecord record) {
        LOGGER.info("audit_log|method={}|uri={}|userId={}|status={}|success={}|costMs={}|params={}",
                record.getMethod(),
                record.getUri(),
                record.getUserId(),
                record.getStatus(),
                record.isSuccess(),
                record.getCostMs(),
                record.getParams());
    }
}
