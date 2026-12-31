# ECartix Platform ERD — Service Ownership

```mermaid
flowchart LR
 subgraph ID["Identity DB"]
  U[users] --- UR[user_roles]
  UR --- R[roles]
  R --- RP[role_permissions]
  RP --- P[permissions]
  U --- A[addresses]
  U --- RT[refresh_tokens]
 end
 subgraph CAT["Catalog DB"]
  C[categories] --- PC[product_categories]
  PR[products] --- PC
  PR --- PV[product_variants]
 end
 subgraph INV["Inventory DB"]
  W[warehouses] --- IB[inventory_balances]
 end
 subgraph CART["Cart DB"]
  CA[carts] --- CI[cart_items]
 end
 subgraph ORD["Order DB"]
  O[orders]
 end
 PV -. "variant UUID via REST" .-> IB
 PV -. "variant lookup via REST" .-> CI
 CI -. "future checkout flow" .-> O
 U -. "JWT subject / user ID" .-> CA
 U -. "JWT subject / user ID" .-> O
```

Each service owns a separate PostgreSQL database. Dotted lines are logical API references, not database foreign keys. This is the current implemented model, not a full future commerce schema.
