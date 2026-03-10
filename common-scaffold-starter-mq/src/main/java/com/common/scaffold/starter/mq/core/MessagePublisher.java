package com.common.scaffold.starter.mq.core;

public interface MessagePublisher {

    void publish(String topic, String payload);
}
