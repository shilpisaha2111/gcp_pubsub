package com.conversational.platform.pubsubcore;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import java.util.function.Consumer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@Component
public class PubSubConsumer {
    public static CountDownLatch latch = new CountDownLatch(1);
    public static String receivedMessage;

    @Bean
    public Consumer<String> consume() {
        return message -> {
            receivedMessage = message;
            latch.countDown();
            System.out.println("Received: " + message);
        };
    }
}