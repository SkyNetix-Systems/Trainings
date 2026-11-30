CREATE TABLE IF NOT EXISTS processed_events (
    event_id VARCHAR(100) PRIMARY KEY,
    order_id VARCHAR(100) NOT NULL,
    processed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS processed_orders (
    order_id VARCHAR(100) PRIMARY KEY,
    amount DECIMAL(19, 2) NOT NULL,
    last_event_id VARCHAR(100) NOT NULL
);
