package com.skynetix.backpressure.messaging;

import com.skynetix.backpressure.model.OrderEvent;
import com.skynetix.backpressure.model.WorkItem;
import com.skynetix.backpressure.service.OrderWorkDispatcher;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class OrderKafkaListener {
    private final OrderWorkDispatcher dispatcher;

    public OrderKafkaListener(OrderWorkDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @KafkaListener(topics = "${app.kafka.topic:orders}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory")
    public void listen(ConsumerRecord<String, OrderEvent> record,
                       Acknowledgment acknowledgment) throws InterruptedException {
        dispatcher.submit(new WorkItem(record, acknowledgment));
    }
}
