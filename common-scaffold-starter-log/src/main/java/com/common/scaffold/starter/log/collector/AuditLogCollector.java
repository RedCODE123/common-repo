package com.common.scaffold.starter.log.collector;

import com.common.scaffold.starter.log.model.AuditLogRecord;

public interface AuditLogCollector {

    void collect(AuditLogRecord record);
}
