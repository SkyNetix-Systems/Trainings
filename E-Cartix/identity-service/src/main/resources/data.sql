-- Identity Service development seed data.
-- Demo password for seeded accounts: password (BCrypt hash).
-- Change/remove these accounts before any non-local deployment.

INSERT INTO permissions (id, code, name, description, created_at, updated_at) VALUES
('01000000-0000-0000-0000-000000000001', 'catalog:read', 'Read catalog', 'View product catalog', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000002', 'catalog:write', 'Manage catalog', 'Create and update catalog items', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000003', 'inventory:read', 'Read inventory', 'View inventory balances', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000004', 'inventory:write', 'Manage inventory', 'Adjust and reserve inventory', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000005', 'orders:read', 'Read orders', 'View orders', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000006', 'orders:manage', 'Manage orders', 'Process and update orders', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('01000000-0000-0000-0000-000000000007', 'users:manage', 'Manage users', 'Manage user accounts and roles', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO roles (id, code, name, description, created_at, updated_at) VALUES
('02000000-0000-0000-0000-000000000001', 'SUPER_ADMIN', 'Super Administrator', 'Full platform administration', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('02000000-0000-0000-0000-000000000002', 'STORE_ADMIN', 'Store Administrator', 'Store operations administration', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('02000000-0000-0000-0000-000000000003', 'CUSTOMER', 'Customer', 'Registered storefront customer', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id)
SELECT '02000000-0000-0000-0000-000000000001', id FROM permissions ON CONFLICT DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id) VALUES
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000001'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000002'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000003'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000004'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000005'),
('02000000-0000-0000-0000-000000000002', '01000000-0000-0000-0000-000000000006'),
('02000000-0000-0000-0000-000000000003', '01000000-0000-0000-0000-000000000001')
ON CONFLICT DO NOTHING;

INSERT INTO users (id, email, password_hash, first_name, last_name, phone, status, email_verified, created_at, updated_at) VALUES
('03000000-0000-0000-0000-000000000001', 'admin@ecartix.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'E-Cartix', 'Admin', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('03000000-0000-0000-0000-000000000002', 'storeadmin@ecartix.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Store', 'Admin', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('03000000-0000-0000-0000-000000000003', 'customer@ecartix.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Demo', 'Customer', NULL, 'ACTIVE', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO user_roles (user_id, role_id) VALUES
('03000000-0000-0000-0000-000000000001', '02000000-0000-0000-0000-000000000001'),
('03000000-0000-0000-0000-000000000002', '02000000-0000-0000-0000-000000000002'),
('03000000-0000-0000-0000-000000000003', '02000000-0000-0000-0000-000000000003')
ON CONFLICT DO NOTHING;

INSERT INTO addresses (id, user_id, address_type, recipient_name, phone_number, line1, line2, city, state, postal_code, country_code, is_default, created_at, updated_at) VALUES
('04000000-0000-0000-0000-000000000001', '03000000-0000-0000-0000-000000000003', 'SHIPPING', 'Demo Customer', '9999999999', 'SkyNetix Demo Address', 'Pimple Saudagar', 'Pune', 'Maharashtra', '411027', 'IN', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;
