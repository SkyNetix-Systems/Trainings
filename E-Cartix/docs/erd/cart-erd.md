# Cart Service ERD

```mermaid
erDiagram
 CARTS ||--o{ CART_ITEMS : contains
 CARTS { UUID id PK
 string guest_token_hash
 string status
 timestamp expires_at }
 CART_ITEMS { UUID id PK
 UUID cart_id FK
 UUID variant_id "logical Catalog ID; no cross-service FK"
 string sku
 decimal unit_price
 string currency
 int quantity }
```

Cart stores a Catalog variant identifier plus SKU and price snapshot. Current Cart entity has no `user_id` field; authenticated cart ownership still needs implementation.
