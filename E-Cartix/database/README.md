# PostgreSQL database setup

## Option A — create all databases, tables and seed data in one command

Start PostgreSQL and run this from the **repository root**:

```powershell
psql -U postgres -d postgres -v ON_ERROR_STOP=1 -f database/create-all.sql
```

The script creates these five databases:
- `ecartix_identity`
- `ecartix_catalog`
- `ecartix_inventory`
- `ecartix_cart`
- `ecartix_order`

It then creates each service's tables and runs the matching service-local `data.sql`.

The script uses psql meta-commands (`\\connect` and `\\i`), so run it with the `psql` command-line client, not pgAdmin's Query Tool.

## Option B — Docker Compose

The repository's `docker-compose.yml` starts five separate PostgreSQL containers. Run:

```powershell
docker compose up -d identity-db catalog-db inventory-db cart-db order-db
```

The services are configured to create/update their own tables using Hibernate and load their own `data.sql` on startup.

## Database connection ports (host machine)

| Database | Name | Host port |
|---|---|---:|
| Identity | `ecartix_identity` | 5433 |
| Catalog | `ecartix_catalog` | 5434 |
| Cart | `ecartix_cart` | 5435 |
| Inventory | `ecartix_inventory` | 5436 |
| Order | `ecartix_order` | 5437 |

Docker Compose maps these host ports to PostgreSQL port 5432 inside each container.

## Reset local databases

For the Docker Compose setup, this deletes all five database volumes and all local data:

```powershell
docker compose down -v
docker compose up --build
```

Do not run the reset command if you need to preserve data.

## Important notes

- The SQL schemas reflect the current JPA entities in this repository.
- Cross-service IDs such as Catalog `variant_id` in Cart and Inventory are deliberately not foreign keys.
- Seed data is for local development only. Identity demo accounts and sample data must be reviewed before any shared environment.
- The `create-all.sql` script is for fresh databases. It intentionally uses `CREATE DATABASE` without `IF NOT EXISTS` because PostgreSQL does not support that syntax in ordinary SQL.
- For production, use Flyway migrations, restrict database privileges, and set Hibernate `ddl-auto=validate`.
