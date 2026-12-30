package com.skynetix.events.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics="${kafka.topic}")
    public void listen(Message<String> message) {
        // apply business logic
        System.out.println(message.getPayload());
    }
}
