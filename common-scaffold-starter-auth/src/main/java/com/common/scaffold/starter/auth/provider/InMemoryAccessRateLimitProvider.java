package com.common.scaffold.starter.auth.provider;

import com.common.scaffold.core.auth.AccessRateLimitProvider;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryAccessRateLimitProvider implements AccessRateLimitProvider {

    private final ConcurrentMap<String, AccessCounterWindow> windows = new ConcurrentHashMap<>();

    @Override
    public boolean tryAcquire(String key, int limit, int windowSeconds) {
        long now = System.currentTimeMillis();
        long windowMillis = windowSeconds * 1000L;
        AccessCounterWindow window = windows.compute(key, (k, old) -> {
            if (old == null || now >= old.getExpireAt()) {
                AccessCounterWindow created = new AccessCounterWindow();
                created.getCounter().set(1);
                created.setExpireAt(now + windowMillis);
                return created;
            }
            old.getCounter().incrementAndGet();
            return old;
        });
        return window.getCounter().get() <= limit;
    }
}
