# Identity Service ERD

```mermaid
erDiagram
 USERS ||--o{ ADDRESSES : has
 USERS ||--o{ REFRESH_TOKENS : owns
 USERS ||--o{ USER_ROLES : assigned
 ROLES ||--o{ USER_ROLES : grants
 ROLES ||--o{ ROLE_PERMISSIONS : includes
 PERMISSIONS ||--o{ ROLE_PERMISSIONS : grants
 USERS { UUID id PK
 string email UK
 string password_hash
 string first_name
 string last_name
 string phone
 string status
 boolean email_verified }
 ROLES { UUID id PK
 string code UK
 string name
 string description }
 PERMISSIONS { UUID id PK
 string code UK
 string name
 string description }
 USER_ROLES { UUID user_id PK,FK
 UUID role_id PK,FK }
 ROLE_PERMISSIONS { UUID role_id PK,FK
 UUID permission_id PK,FK }
 ADDRESSES { UUID id PK
 UUID user_id FK
 string address_type
 string recipient_name
 string phone_number
 string line1
 string line2
 string city
 string state
 string postal_code
 string country_code
 boolean is_default }
 REFRESH_TOKENS { UUID id PK
 UUID user_id FK
 string token_hash UK
 timestamp expires_at
 boolean revoked }
```

All listed tables belong to the Identity database. Join tables implement user-role and role-permission many-to-many relationships.
