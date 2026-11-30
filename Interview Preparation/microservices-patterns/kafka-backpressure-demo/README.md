# Kafka Backpressure Demo — Java 17 / Spring Boot / Maven

Runnable example based on the supplied Kafka backpressure guide:

**Kafka `orders` → Spring Kafka listener → `ArrayBlockingQueue(100)` → 5 worker threads → business processing → manual acknowledgment.**

The sample also includes a REST producer, Kafka in Docker Compose, H2 persistence for an idempotency demonstration, bounded retries, and an `orders.DLT` dead-letter topic.

## Prerequisites
- JDK 17+
- Maven 3.8+
- Docker Desktop with Docker Compose

## 1. Start Kafka
From the project root:

```bash
docker compose up -d
docker compose ps
```

Kafka is available at `localhost:9092`. The Spring Boot application creates `orders` and `orders.DLT` topics at startup.

## 2. Start the application
In another terminal:

```bash
mvn clean spring-boot:run
```

Or package and run:

```bash
mvn clean package
java -jar target/kafka-backpressure-demo-1.0.0.jar
```

## 3. Publish a test order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"orderId":"ORD-1001","amount":1250.50}'
```

PowerShell:

```powershell
$body = @{ orderId = "ORD-1001"; amount = 1250.50 } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/orders `
  -ContentType "application/json" -Body $body
```

`eventId` is generated if omitted. To test duplicate handling, send the same event ID twice:

```json
{"eventId":"evt-duplicate-001","orderId":"ORD-1002","amount":499.99}
```

## 4. Verify processing

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/api/orders/queue
```

The application logs show worker thread names, processing, retries, and acknowledgments.

H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:ordersdb`
- User: `sa`
- Password: blank

Run:

```sql
SELECT * FROM PROCESSED_ORDERS;
SELECT * FROM PROCESSED_EVENTS;
```

## 5. Inspect the dead-letter topic

After the configured processing retries are exhausted, the app publishes the event to `orders.DLT`. It acknowledges the original record only after the DLT send succeeds.

```bash
docker exec -it backpressure-kafka /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 --topic orders.DLT --from-beginning
```

## Configuration

In `src/main/resources/application.yml`:

```yaml
app:
  backpressure:
    queue-capacity: 100
    worker-count: 5
    max-processing-attempts: 3
spring:
  kafka:
    consumer:
      max-poll-records: 20
      properties:
        max.poll.interval.ms: 300000
```

## Project structure

```text
src/main/java/com/skynetix/backpressure
├── KafkaBackpressureApplication.java
├── api
│   ├── HealthController.java
│   └── OrderController.java
├── config
│   ├── KafkaListenerConfig.java
│   ├── KafkaTopicConfig.java
│   ├── PropertiesConfig.java
│   └── QueueProperties.java
├── messaging
│   └── OrderKafkaListener.java
├── model
│   ├── OrderEvent.java
│   └── WorkItem.java
└── service
    ├── OrderService.java
    └── OrderWorkDispatcher.java
```

## Operational caveats (important)

1. `queue.put()` blocks the listener thread when the queue is full. This bounds queued memory, but prolonged blocking can prevent timely Kafka polling and trigger a `max.poll.interval.ms` timeout/rebalance.
2. `max.poll.records=20` and queue capacity `100` are example values, not a universal safe combination. Tune them using measured throughput and processing time.
3. `MANUAL` plus `asyncAcks=true` is configured for worker acknowledgments that may arrive out of order. Verify behavior with the exact Spring Kafka version and container configuration you deploy.
4. Multiple workers can complete records out of order. This sample does not guarantee strict per-key or per-partition ordering. Use partition-aware serial workers if ordering is required.
5. H2 demonstrates event-ID deduplication and transactional business writes. For production, use a durable database, enforce a unique constraint on `event_id`, and handle duplicate-key races. External side effects should use the provider's idempotency-key feature.
6. DLT publishing is attempted before acknowledging the source record. Monitor DLT volume and define replay/repair procedures.
7. On graceful shutdown, workers are given time to drain the queue. A hard process kill can lose in-memory queued tasks; since they were not acknowledged, Kafka can redeliver them after restart.
8. For production-grade flow control, consider pausing/resuming the listener container instead of allowing the listener thread to remain blocked for long periods.

## Stop Kafka

```bash
docker compose down
```

Remove Kafka's persisted local volume too:

```bash
docker compose down -v
```
