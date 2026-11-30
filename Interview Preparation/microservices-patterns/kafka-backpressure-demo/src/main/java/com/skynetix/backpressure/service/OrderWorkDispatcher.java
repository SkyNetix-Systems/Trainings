package com.skynetix.backpressure.service;

import com.skynetix.backpressure.config.QueueProperties;
import com.skynetix.backpressure.model.OrderEvent;
import com.skynetix.backpressure.model.WorkItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class OrderWorkDispatcher {
    private static final Logger log = LoggerFactory.getLogger(OrderWorkDispatcher.class);

    private final BlockingQueue<WorkItem> queue;
    private final OrderService orderService;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    private final QueueProperties properties;
    private final AtomicBoolean running = new AtomicBoolean(true);
    private final List<Thread> workers = new ArrayList<>();

    public OrderWorkDispatcher(OrderService orderService,
                               KafkaTemplate<String, OrderEvent> kafkaTemplate,
                               QueueProperties properties) {
        this.orderService = orderService;
        this.kafkaTemplate = kafkaTemplate;
        this.properties = properties;
        this.queue = new ArrayBlockingQueue<>(properties.getQueueCapacity());
    }

    @PostConstruct
    public void startWorkers() {
        for (int i = 0; i < properties.getWorkerCount(); i++) {
            Thread worker = new Thread(this::workLoop, "order-worker-" + i);
            workers.add(worker);
            worker.start();
        }
        log.info("Started {} workers; queue capacity={}",
                properties.getWorkerCount(), properties.getQueueCapacity());
    }

    // The Kafka listener blocks here when the bounded queue is full.
    public void submit(WorkItem item) throws InterruptedException {
        queue.put(item);
        log.debug("Queued eventId={}, queueDepth={}", item.record().value().eventId(), queue.size());
    }

    private void workLoop() {
        while (running.get() || !queue.isEmpty()) {
            try {
                WorkItem item = queue.poll(1, TimeUnit.SECONDS);
                if (item != null) {
                    processItem(item);
                }
            } catch (InterruptedException e) {
                if (!running.get()) break;
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("Unexpected worker error", e);
            }
        }
    }

    private void processItem(WorkItem item) {
        OrderEvent event = item.record().value();
        Exception lastFailure = null;

        for (int attempt = 1; attempt <= properties.getMaxProcessingAttempts(); attempt++) {
            try {
                orderService.process(event);
                item.acknowledgment().acknowledge();
                log.info("Processed and acknowledged eventId={}, orderId={}, attempt={}",
                        event.eventId(), event.orderId(), attempt);
                return;
            } catch (Exception failure) {
                lastFailure = failure;
                log.warn("Attempt {} failed for eventId={}", attempt, event.eventId(), failure);
                if (attempt < properties.getMaxProcessingAttempts()) {
                    try {
                        Thread.sleep(500L * attempt);
                    } catch (InterruptedException interrupted) {
                        Thread.currentThread().interrupt();
                        return; // leave source record unacknowledged
                    }
                }
            }
        }

        try {
            // Publish to DLT before acknowledging the original record.
            kafkaTemplate.send("orders.DLT", item.record().key(), event).get(10, TimeUnit.SECONDS);
            item.acknowledgment().acknowledge();
            log.error("Sent eventId={} to orders.DLT after retry exhaustion",
                    event.eventId(), lastFailure);
        } catch (Exception dltFailure) {
            // No acknowledgment: Kafka may redeliver after restart/recovery.
            log.error("DLT publish failed; source record remains unacknowledged: eventId={}",
                    event.eventId(), dltFailure);
        }
    }

    public int queueDepth() {
        return queue.size();
    }

    @PreDestroy
    public void stopWorkers() {
        running.set(false);
        for (Thread worker : workers) {
            try {
                worker.join(10_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        for (Thread worker : workers) {
            if (worker.isAlive()) worker.interrupt();
        }
        log.info("Worker shutdown complete; remaining queue depth={}", queue.size());
    }
}
