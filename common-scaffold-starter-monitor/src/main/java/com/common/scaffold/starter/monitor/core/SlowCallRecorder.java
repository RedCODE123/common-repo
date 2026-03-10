package com.common.scaffold.starter.monitor.core;

public interface SlowCallRecorder {

    void record(String name, long elapsedMs);

    long lastElapsedMs();

    boolean isLastSlowCall();
}
