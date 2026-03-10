package com.common.scaffold.core.auth;

public interface AccessRateLimitProvider {

    boolean tryAcquire(String key, int limit, int windowSeconds);
}
