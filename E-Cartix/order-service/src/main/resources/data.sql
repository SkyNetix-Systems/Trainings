-- Order Service development seed data.
-- Current Order entity stores only order header; no order_items entity exists yet.
INSERT INTO orders (id, order_number, status, grand_total, currency, created_at, updated_at) VALUES
('80000000-0000-0000-0000-000000000001', 'ECX-2026-000001', 'CONFIRMED', 4097.0000, 'INR', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;
