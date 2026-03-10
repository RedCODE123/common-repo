package com.common.scaffold.starter.dataperm.context;

import com.common.scaffold.core.dataperm.DataScopeType;

public class DataPermCondition {

    private DataScopeType type;
    private String field;
    private String userId;

    public DataScopeType getType() {
        return type;
    }

    public void setType(DataScopeType type) {
        this.type = type;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
