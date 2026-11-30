package com.skynetix.backpressure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.backpressure")
public class QueueProperties {
    private int queueCapacity = 100;
    private int workerCount = 5;
    private int maxProcessingAttempts = 3;

    public int getQueueCapacity() { return queueCapacity; }
    public void setQueueCapacity(int value) { this.queueCapacity = value; }
    public int getWorkerCount() { return workerCount; }
    public void setWorkerCount(int value) { this.workerCount = value; }
    public int getMaxProcessingAttempts() { return maxProcessingAttempts; }
    public void setMaxProcessingAttempts(int value) { this.maxProcessingAttempts = value; }
}
