package com.common.scaffold.starter.auth.provider;

import java.util.concurrent.atomic.AtomicInteger;

public class LoginFailCounterWindow {

    private final AtomicInteger failCount = new AtomicInteger();
    private volatile long windowExpireAt;
    private volatile long lockExpireAt;

    public AtomicInteger getFailCount() {
        return failCount;
    }

    public long getWindowExpireAt() {
        return windowExpireAt;
    }

    public void setWindowExpireAt(long windowExpireAt) {
        this.windowExpireAt = windowExpireAt;
    }

    public long getLockExpireAt() {
        return lockExpireAt;
    }

    public void setLockExpireAt(long lockExpireAt) {
        this.lockExpireAt = lockExpireAt;
    }
}
