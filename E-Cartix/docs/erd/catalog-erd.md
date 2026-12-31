# Catalog Service ERD

```mermaid
erDiagram
 CATEGORIES o|--o{ CATEGORIES : parent_of
 PRODUCTS ||--o{ PRODUCT_VARIANTS : has
 PRODUCTS ||--o{ PRODUCT_CATEGORIES : categorized
 CATEGORIES ||--o{ PRODUCT_CATEGORIES : contains
 CATEGORIES { UUID id PK
 string name
 string slug UK
 UUID parent_id FK
 int sort_order }
 PRODUCTS { UUID id PK
 string name
 string slug UK
 string description
 string brand
 string status }
 PRODUCT_CATEGORIES { UUID product_id PK,FK
 UUID category_id PK,FK }
 PRODUCT_VARIANTS { UUID id PK
 UUID product_id FK
 string sku UK
 decimal price
 string currency
 jsonb attributes_json }
```

All tables belong to Catalog DB. Product/category is many-to-many; categories can have a parent category.
