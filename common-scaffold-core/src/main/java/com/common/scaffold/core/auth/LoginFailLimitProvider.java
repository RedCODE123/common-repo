package com.common.scaffold.core.auth;

public interface LoginFailLimitProvider {

    boolean isBlocked(String key);

    void recordFailure(String key, int maxFailCount, int windowSeconds, int lockSeconds);

    void clearFailures(String key);
}
