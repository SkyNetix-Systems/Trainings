# Order Service ERD

```mermaid
erDiagram
 ORDERS { UUID id PK
 string order_number UK
 string status
 decimal grand_total
 string currency
 timestamp created_at
 timestamp updated_at }
```

The current code has only an Order header. No OrderItem, payment, shipment or address-snapshot entity exists yet.
