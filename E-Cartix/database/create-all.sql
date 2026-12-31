\
-- Run from the repository root using psql:
--   psql -U postgres -d postgres -v ON_ERROR_STOP=1 -f database/create-all.sql
--
-- This script creates the five databases, creates each service's tables,
-- and loads that service's own src/main/resources/data.sql seed data.
-- It is intended for a fresh LOCAL DEVELOPMENT environment.
--
-- If a database already exists, CREATE DATABASE will fail. Drop it manually
-- first (only if you are sure you want to erase its data), or run the
-- individual schema and seed scripts against the existing database.

CREATE DATABASE ecartix_identity;
CREATE DATABASE ecartix_catalog;
CREATE DATABASE ecartix_inventory;
CREATE DATABASE ecartix_cart;
CREATE DATABASE ecartix_order;

\connect ecartix_identity
\i database/postgres/identity-schema.sql
\i identity-service/src/main/resources/data.sql

\connect ecartix_catalog
\i database/postgres/catalog-schema.sql
\i catalog-service/src/main/resources/data.sql

\connect ecartix_inventory
\i database/postgres/inventory-schema.sql
\i inventory-service/src/main/resources/data.sql

\connect ecartix_cart
\i database/postgres/cart-schema.sql
\i cart-service/src/main/resources/data.sql

\connect ecartix_order
\i database/postgres/order-schema.sql
\i order-service/src/main/resources/data.sql

\echo 'ECartix databases, schemas and development seed data created successfully.'
