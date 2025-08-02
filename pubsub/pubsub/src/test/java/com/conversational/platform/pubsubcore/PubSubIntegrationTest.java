package com.conversational.platform.pubsubcore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.cloud.stream.function.StreamBridge;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class PubSubIntegrationTest {

    @Autowired
    private PubSubPublisher publisher;

    @Autowired
    private Consumer<String> consume;

    @Test
    public void testPublishAndConsume() throws InterruptedException {
        String testMessage = "Hello Emulator!";
        // Reset latch for each test run
        PubSubConsumer.latch = new CountDownLatch(1);
        PubSubConsumer.receivedMessage = null;

        publisher.publish("test-topic", testMessage);

        boolean messageReceived = PubSubConsumer.latch.await(5, TimeUnit.SECONDS);
        assertThat(messageReceived).isTrue();
        assertThat(PubSubConsumer.receivedMessage).isEqualTo(testMessage);
    }
}
