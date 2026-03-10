package com.common.scaffold.starter.auth.provider;

import com.common.scaffold.core.auth.LoginFailLimitProvider;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryLoginFailLimitProvider implements LoginFailLimitProvider {

    private final ConcurrentMap<String, LoginFailCounterWindow> windows = new ConcurrentHashMap<>();

    @Override
    public boolean isBlocked(String key) {
        LoginFailCounterWindow window = windows.get(key);
        if (window == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (window.getLockExpireAt() > now) {
            return true;
        }
        if (window.getWindowExpireAt() <= now) {
            windows.remove(key, window);
        }
        return false;
    }

    @Override
    public void recordFailure(String key, int maxFailCount, int windowSeconds, int lockSeconds) {
        long now = System.currentTimeMillis();
        long windowMillis = windowSeconds * 1000L;
        long lockMillis = lockSeconds * 1000L;
        windows.compute(key, (k, old) -> {
            LoginFailCounterWindow current = old;
            if (current == null) {
                current = new LoginFailCounterWindow();
                current.setWindowExpireAt(now + windowMillis);
            }
            if (current.getLockExpireAt() > now) {
                return current;
            }
            if (current.getWindowExpireAt() <= now) {
                current.getFailCount().set(0);
                current.setWindowExpireAt(now + windowMillis);
            }
            int failTimes = current.getFailCount().incrementAndGet();
            if (failTimes >= maxFailCount) {
                current.setLockExpireAt(now + lockMillis);
            }
            return current;
        });
    }

    @Override
    public void clearFailures(String key) {
        windows.remove(key);
    }
}
