-- Cart Service development seed data.
-- variant_id references Catalog Service logically; no cross-DB FK.
-- This guest cart is illustrative; token hash is not a usable credential.
INSERT INTO carts (id, guest_token_hash, status, expires_at, created_at, updated_at) VALUES
('60000000-0000-0000-0000-000000000001', 'DEV_ONLY_SHA256_HASH_NOT_A_REAL_TOKEN', 'ACTIVE',
 CURRENT_TIMESTAMP + INTERVAL '7 days', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO cart_items (id, cart_id, variant_id, sku, unit_price, currency, quantity, created_at, updated_at) VALUES
('70000000-0000-0000-0000-000000000001', '60000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000003', 'LOGI-MOUSE-M185', 799.0000, 'INR', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('70000000-0000-0000-0000-000000000002', '60000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000004', 'SKY-HUB-7IN1', 2499.0000, 'INR', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;
