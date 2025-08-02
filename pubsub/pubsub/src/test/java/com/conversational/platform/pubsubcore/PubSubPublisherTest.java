package com.conversational.platform.pubsubcore;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

class PubSubPublisherTest {

    @Test
    void testPublish() {
        // Mock StreamBridge
        StreamBridge streamBridge = Mockito.mock(StreamBridge.class);

        // Create instance of PubSubPublisher
        com.conversational.platform.pubsubcore.PubSubPublisher publisher = new com.conversational.platform.pubsubcore.PubSubPublisher(streamBridge);

        // Call the publish method
        String topic = "test-topic";
        String payload = "test-message";
        publisher.publish(topic, payload);

        // Verify that StreamBridge's send method was called with the correct arguments
        verify(streamBridge).send(eq(topic), Mockito.any(Message.class));
    }
}