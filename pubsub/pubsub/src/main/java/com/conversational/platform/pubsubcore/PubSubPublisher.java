package com.conversational.platform.pubsubcore;

import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Component
public class PubSubPublisher {
    private final StreamBridge streamBridge;

    public PubSubPublisher(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void publish(String topic, String payload) {
        Message<String> message = MessageBuilder.withPayload(payload).build();
        streamBridge.send(topic, message);
    }
}