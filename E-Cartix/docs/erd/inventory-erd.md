# Inventory Service ERD

```mermaid
erDiagram
 WAREHOUSES ||--o{ INVENTORY_BALANCES : stores
 WAREHOUSES { UUID id PK
 string code UK
 string name }
 INVENTORY_BALANCES { UUID id PK
 UUID warehouse_id FK
 UUID variant_id "logical Catalog ID; no cross-service FK"
 int on_hand_qty
 int reserved_qty
 bigint version }
```

`variant_id` refers to a Catalog variant through its UUID only. It is not a foreign key across databases. `(warehouse_id, variant_id)` is unique.
