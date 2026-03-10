package com.common.scaffold.starter.log;

import com.common.scaffold.starter.log.collector.AuditLogCollector;
import com.common.scaffold.starter.log.model.AuditLogRecord;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CaptureAuditLogCollector implements AuditLogCollector {

    private final List<AuditLogRecord> records = new ArrayList<>();

    @Override
    public void collect(AuditLogRecord record) {
        records.add(record);
    }

    public List<AuditLogRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public void clear() {
        records.clear();
    }
}
