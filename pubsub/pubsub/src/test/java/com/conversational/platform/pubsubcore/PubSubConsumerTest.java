package com.conversational.platform.pubsubcore;

import org.junit.jupiter.api.Test;
import java.util.function.Consumer;

class PubSubConsumerTest {

    @Test
    void testReceiveMessage() {
        // Create an instance of PubSubConsumer
        com.conversational.platform.pubsubcore.PubSubConsumer consumer = new com.conversational.platform.pubsubcore.PubSubConsumer();

        // Get the Consumer bean
        Consumer<String> messageConsumer = consumer.consume();

        // Mock a message
        String message = "test-message";

        // Call the consumer with the message
        messageConsumer.accept(message);

        // Verify the message is processed (in this case, printed to the console)
        // You can replace this with a custom assertion if the logic is more complex
    }
}