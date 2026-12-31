-- ============================================================
-- 0. IDENTITY: PERMISSIONS, ROLES, USERS AND ADDRESSES
-- Development-only sample accounts. Change these credentials
-- before exposing this application outside a local environment.
-- Demo password for all three seeded accounts: password
-- BCrypt hash for "password".
-- ============================================================

INSERT INTO permissions (id, code, name, description, created_at, updated_at)
VALUES
('01000000-0000-0000-0000-000000000001', 'catalog:read', 'Read catalog', 'View product catalog', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000002', 'catalog:write', 'Manage catalog', 'Create and update catalog items', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000003', 'inventory:read', 'Read inventory', 'View inventory balances', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000004', 'inventory:write', 'Manage inventory', 'Adjust and reserve inventory', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000005', 'orders:read', 'Read orders', 'View orders', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000006', 'orders:manage', 'Manage orders', 'Process and update orders', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000007', 'users:manage', 'Manage users', 'Manage user accounts and roles', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO roles (id, code, name, description, created_at, updated_at)
VALUES
('02000000-0000-0000-0000-000000000001', 'SUPER_ADMIN', 'Super Administrator', 'Full platform administration', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('02000000-0000-0000-0000-000000000002', 'STORE_ADMIN', 'Store Administrator', 'Store operations administration', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('02000000-0000-0000-0000-000000000003', 'CUSTOMER', 'Customer', 'Registered storefront customer', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id)
SELECT '02000000-0000-0000-0000-000000000001', id FROM permissions
ON CONFLICT DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id)
VALUES
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000001'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000002'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000003'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000004'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000005'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000006'),
('02000000-0000-0000-0000-000000000003', '01000000-0000-0000-0000-000000000001')
ON CONFLICT DO NOTHING;

INSERT INTO users
(id, email, password_hash, first_name, last_name, phone, status, email_verified, created_at, updated_at)
VALUES
('03000000-0000-0000-0000-000000000001', 'admin@ecartix.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'E-Cartix', 'Admin', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('03000000-0000-0000-0000-000000000002', 'storeadmin@ecartix.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'Store', 'Admin', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('03000000-0000-0000-0000-000000000003', 'customer@ecartix.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'Demo', 'Customer', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO user_roles (user_id, role_id)
VALUES
('03000000-0000-0000-0000-000000000001', '02000000-0000-0000-0000-000000000001'),
('03000000-0000-0000-0000-000000000002', '02000000-0000-0000-0000-000000000002'),
('03000000-0000-0000-0000-000000000003', '02000000-0000-0000-0000-000000000003')
ON CONFLICT DO NOTHING;

INSERT INTO addresses
(id, user_id, address_type, recipient_name, phone_number, line1, line2, city, state, postal_code, country_code, is_default, created_at, updated_at)
VALUES
('04000000-0000-0000-0000-000000000001',
 '03000000-0000-0000-0000-000000000003',
 'SHIPPING', 'Demo Customer', '9999999999',
 'SkyNetix Demo Address', 'Pimple Saudagar', 'Pune', 'Maharashtra',
 '411027', 'IN', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;


-- ============================================================
-- E-Cartix development sample data
-- Based on the entities currently present in the uploaded src.zip.
-- PostgreSQL | UUID identifiers | INR
--
-- NOTE:
-- This seeds the currently implemented entities only:
-- categories, products, product_categories, product_variants,
-- warehouses, inventory_balances, carts, cart_items, orders.
-- SRS entities not yet implemented in the source (users, roles,
-- addresses, payments, refunds, shipments, promotions, audit,
-- stock movements/reservations, etc.) cannot be seeded here yet.
-- ============================================================

-- Fixed UUIDs make this file repeatable and make API testing easier.
-- ON CONFLICT DO NOTHING prevents duplicate inserts on restarts.

-- 1. CATEGORIES
INSERT INTO categories (id, name, slug, parent_id, sort_order, created_at, updated_at)
VALUES
('10000000-0000-0000-0000-000000000001', 'Electronics', 'electronics', NULL, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('10000000-0000-0000-0000-000000000002', 'Computers & Laptops', 'computers-laptops', '10000000-0000-0000-0000-000000000001', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('10000000-0000-0000-0000-000000000003', 'Accessories', 'accessories', NULL, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('10000000-0000-0000-0000-000000000004', 'Home & Kitchen', 'home-kitchen', NULL, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 2. PRODUCTS
INSERT INTO products (id, name, slug, description, brand, status, created_at, updated_at)
VALUES
('20000000-0000-0000-0000-000000000001', 'SkyBook Pro 14', 'skybook-pro-14',
 '14-inch performance laptop for development and productivity.', 'SkyNetix', 'PUBLISHED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('20000000-0000-0000-0000-000000000002', 'Wireless Mouse', 'wireless-mouse',
 'Ergonomic wireless mouse with adjustable DPI.', 'Logitech', 'PUBLISHED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('20000000-0000-0000-0000-000000000003', 'USB-C Hub 7-in-1', 'usb-c-hub-7-in-1',
 'Multiport USB-C hub with HDMI, USB and card-reader ports.', 'SkyNetix', 'PUBLISHED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('20000000-0000-0000-0000-000000000004', 'Stainless Steel Bottle', 'stainless-steel-bottle',
 'Insulated stainless steel reusable water bottle.', 'Milton', 'DRAFT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 3. PRODUCT-CATEGORY MAPPINGS
INSERT INTO product_categories (product_id, category_id)
VALUES
('20000000-0000-0000-0000-000000000001', '10000000-0000-0000-0000-000000000002'),
('20000000-0000-0000-0000-000000000002', '10000000-0000-0000-0000-000000000003'),
('20000000-0000-0000-0000-000000000003', '10000000-0000-0000-0000-000000000003'),
('20000000-0000-0000-0000-000000000004', '10000000-0000-0000-0000-000000000004')
ON CONFLICT DO NOTHING;

-- 4. PRODUCT VARIANTS
INSERT INTO product_variants
(id, product_id, sku, price, currency, attributes_json, created_at, updated_at)
VALUES
('30000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001',
 'SKY-LAP-14-16-512', 74999.0000, 'INR', '{"ram":"16GB","storage":"512GB SSD","color":"Silver"}'::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000001',
 'SKY-LAP-14-32-1TB', 89999.0000, 'INR', '{"ram":"32GB","storage":"1TB SSD","color":"Space Grey"}'::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000003', '20000000-0000-0000-0000-000000000002',
 'LOGI-MOUSE-M185', 799.0000, 'INR', '{"color":"Black","connectivity":"2.4GHz wireless"}'::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000004', '20000000-0000-0000-0000-000000000003',
 'SKY-HUB-7IN1', 2499.0000, 'INR', '{"ports":"7-in-1","color":"Grey"}'::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('30000000-0000-0000-0000-000000000005', '20000000-0000-0000-0000-000000000004',
 'MIL-BOTTLE-750', 599.0000, 'INR', '{"capacity":"750ml","color":"Blue"}'::jsonb, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 5. WAREHOUSE
INSERT INTO warehouses (id, code, name, created_at, updated_at)
VALUES
('40000000-0000-0000-0000-000000000001', 'PUNE-WH-01', 'Pune Main Warehouse', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 6. INVENTORY BALANCES
INSERT INTO inventory_balances
(id, warehouse_id, variant_id, on_hand_qty, reserved_qty, version, created_at, updated_at)
VALUES
('50000000-0000-0000-0000-000000000001', '40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000001', 25, 2, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('50000000-0000-0000-0000-000000000002', '40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000002', 12, 1, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('50000000-0000-0000-0000-000000000003', '40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000003', 150, 5, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('50000000-0000-0000-0000-000000000004', '40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000004', 60, 0, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('50000000-0000-0000-0000-000000000005', '40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000005', 80, 0, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 7. GUEST CART
INSERT INTO carts (id, guest_token_hash, status, expires_at, created_at, updated_at)
VALUES
('60000000-0000-0000-0000-000000000001',
 'DEV_ONLY_SHA256_HASH_REPLACE_WITH_REAL_HASH',
 'ACTIVE', CURRENT_TIMESTAMP + INTERVAL '7 days',
 CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 8. CART ITEMS
INSERT INTO cart_items (id, cart_id, variant_id, quantity, created_at, updated_at)
VALUES
('70000000-0000-0000-0000-000000000001', '60000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000003', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('70000000-0000-0000-0000-000000000002', '60000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000004', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- 9. SAMPLE ORDER
INSERT INTO orders (id, order_number, status, grand_total, currency, created_at, updated_at)
VALUES
('80000000-0000-0000-0000-000000000001', 'ECX-2026-000001',
 'CONFIRMED', 4097.0000, 'INR', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

-- End of development seed data.
