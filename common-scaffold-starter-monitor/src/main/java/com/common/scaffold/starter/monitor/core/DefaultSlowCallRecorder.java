package com.common.scaffold.starter.monitor.core;

public class DefaultSlowCallRecorder implements SlowCallRecorder {

    private final long thresholdMs;
    private volatile long lastElapsedMs;
    private volatile boolean lastSlowCall;

    public DefaultSlowCallRecorder(long thresholdMs) {
        this.thresholdMs = thresholdMs;
    }

    @Override
    public void record(String name, long elapsedMs) {
        this.lastElapsedMs = elapsedMs;
        this.lastSlowCall = elapsedMs >= thresholdMs;
    }

    @Override
    public long lastElapsedMs() {
        return lastElapsedMs;
    }

    @Override
    public boolean isLastSlowCall() {
        return lastSlowCall;
    }
}
