# E-Cartix — Microservices Monorepo

E-Cartix is organized as **one Git repository** containing independently buildable and deployable Spring Boot services. The services communicate over REST. There is no DDD requirement and Kafka is not used.

## Repository layout

```text
E-Cartix/
├── pom.xml                    # Maven reactor (builds all Java services)
├── docker-compose.yml
├── .env.example
├── gateway/                   # Nginx API gateway
├── identity-service/          # Authentication, users, roles, JWT
├── catalog-service/           # Products, categories, variants
├── inventory-service/         # Warehouses and stock
├── cart-service/              # Shopping cart; calls Catalog over REST
└── order-service/             # Orders
```

Each service owns its source code, Maven build, configuration and database. Do not create JPA relationships between entities in different services or query another service's database directly.

## Technology

- Java 25
- Spring Boot 4.2.1
- Spring MVC, Spring Data JPA, Spring Security
- PostgreSQL (one database per service)
- JWT authentication
- REST service-to-service calls
- Docker Compose and Nginx gateway

## Prerequisites

- JDK 25
- Docker Desktop with Docker Compose
- Maven 3.9+ (or use an individual service's Maven Wrapper)

## Configure environment

Copy `.env.example` to `.env` and set a new, private JWT secret. Do not commit `.env`.

PowerShell:

```powershell
Copy-Item .env.example .env
notepad .env
```

## Run with Docker Compose

From the repository root:

```powershell
docker compose up --build
```

Gateway: `http://localhost:8080`

To stop:

```powershell
docker compose down
```

To remove containers and their database volumes:

```powershell
docker compose down -v
```

## Build all Java services

From the repository root:

```powershell
mvn clean package
```

Or build a service individually, for example:

```powershell
cd identity-service
.\mvnw.cmd clean package
```

## Service ports

| Component | Port |
|---|---:|
| API Gateway (Nginx) | 8080 |
| Identity Service | 8081 |
| Catalog Service | 8082 |
| Cart Service | 8083 |
| Inventory Service | 8084 |
| Order Service | 8085 |

## REST ownership

- Cart calls Catalog to validate a product variant and obtain its current price.
- Cart stores the remote variant ID and a price snapshot; it does not map a Catalog JPA entity.
- Inventory stores product-variant IDs as identifiers, not cross-service entity relationships.
- Order owns its order data and should store order-line snapshots rather than depending on another service's database.

## Important implementation status

This repository is a **migration baseline**, not a production-certified release. It contains the service split and the existing module code reorganized into one monorepo. Before production use, complete and verify:
- JWT validation and authorization in every protected downstream service (not only at the gateway).
- Order-to-Cart and Order-to-Inventory REST workflows, including failure handling and idempotency.
- Database migrations (Flyway/Liquibase), health/readiness checks and integration tests.
- Service-specific exception handling, request validation and observability.
- A full build and Docker smoke test in an environment with JDK 25 and the required dependency repositories.

Do not assume that all endpoints are production-ready simply because the containers start.


## Database and seed data

Each service owns a separate PostgreSQL database and a service-local `src/main/resources/data.sql`:
- Identity: users, roles, permissions, addresses and mappings.
- Catalog: categories, products, product-category mappings and variants.
- Inventory: warehouses and balances.
- Cart: guest cart and cart items with SKU/price snapshots.
- Order: current order header sample.

Seed scripts use fixed IDs and `ON CONFLICT` for repeatable local startup. These are development seeds, not schema migrations. Hibernate currently uses `ddl-auto=update`; adopt Flyway and `ddl-auto=validate` before production.

## ERD diagrams

See `docs/erd/README.md`. Cross-service identifiers such as `cart_items.variant_id` and `inventory_balances.variant_id` are logical REST references, not cross-database foreign keys.

**Current model gaps:** Order has no order-line entity; Cart has no `user_id`; payment, shipment, refund and stock-movement tables are not implemented. ERDs intentionally show only existing source entities.
