package com.common.scaffold.starter.mq.core;

import com.common.scaffold.starter.mq.config.MqProperties;

public class InMemoryMessagePublisher implements MessagePublisher {

    private final MqProperties mqProperties;
    private volatile String lastTopic;
    private volatile String lastPayload;

    public InMemoryMessagePublisher(MqProperties mqProperties) {
        this.mqProperties = mqProperties;
    }

    @Override
    public void publish(String topic, String payload) {
        this.lastTopic = mqProperties.getTopicPrefix() + topic;
        this.lastPayload = payload;
    }

    public String getLastTopic() {
        return lastTopic;
    }

    public String getLastPayload() {
        return lastPayload;
    }
}
