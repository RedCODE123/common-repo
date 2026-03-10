package com.common.scaffold.starter.auth.store;

class ExpiringValue {
    private Object value;
    private long expireAt;

    ExpiringValue(Object value, long expireAt) {
        this.value = value;
        this.expireAt = expireAt;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public long getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(long expireAt) {
        this.expireAt = expireAt;
    }
}
