CREATE DATABASE catalog_db;
CREATE DATABASE customer_db;
CREATE DATABASE inventory_db;
CREATE USER catalog WITH PASSWORD 'catalog';
CREATE USER customer WITH PASSWORD 'customer';
CREATE USER inventory WITH PASSWORD 'inventory';
GRANT ALL PRIVILEGES ON DATABASE catalog_db TO catalog;
GRANT ALL PRIVILEGES ON DATABASE customer_db TO customer;
GRANT ALL PRIVILEGES ON DATABASE inventory_db TO inventory;
\connect catalog_db
GRANT ALL ON SCHEMA public TO catalog;
\connect customer_db
GRANT ALL ON SCHEMA public TO customer;
\connect inventory_db
GRANT ALL ON SCHEMA public TO inventory;
