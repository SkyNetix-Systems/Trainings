-- Inventory Service schema (PostgreSQL)
CREATE TABLE IF NOT EXISTS warehouses (
    id UUID PRIMARY KEY,
    code VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);
CREATE TABLE IF NOT EXISTS inventory_balances (
    id UUID PRIMARY KEY,
    warehouse_id UUID NOT NULL REFERENCES warehouses(id),
    variant_id UUID NOT NULL,
    on_hand_qty INTEGER NOT NULL,
    reserved_qty INTEGER NOT NULL,
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT uk_inventory_warehouse_variant UNIQUE (warehouse_id, variant_id),
    CONSTRAINT ck_inventory_on_hand_nonnegative CHECK (on_hand_qty >= 0),
    CONSTRAINT ck_inventory_reserved_nonnegative CHECK (reserved_qty >= 0)
);
CREATE INDEX IF NOT EXISTS idx_inventory_balances_variant_id ON inventory_balances(variant_id);
