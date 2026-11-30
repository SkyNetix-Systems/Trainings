package com.skynetix.backpressure.model;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.support.Acknowledgment;

public record WorkItem(ConsumerRecord<String, OrderEvent> record, Acknowledgment acknowledgment) {}
