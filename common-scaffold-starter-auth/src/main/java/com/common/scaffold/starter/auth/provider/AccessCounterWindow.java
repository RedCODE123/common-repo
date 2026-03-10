package com.common.scaffold.starter.auth.provider;

import java.util.concurrent.atomic.AtomicInteger;

public class AccessCounterWindow {

    private final AtomicInteger counter = new AtomicInteger();
    private volatile long expireAt;

    public AtomicInteger getCounter() {
        return counter;
    }

    public long getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(long expireAt) {
        this.expireAt = expireAt;
    }
}
