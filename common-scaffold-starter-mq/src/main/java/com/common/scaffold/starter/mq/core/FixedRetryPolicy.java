package com.common.scaffold.starter.mq.core;

public class FixedRetryPolicy implements RetryPolicy {

    private final int maxRetries;

    public FixedRetryPolicy(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    @Override
    public int maxRetries() {
        return maxRetries;
    }
}
