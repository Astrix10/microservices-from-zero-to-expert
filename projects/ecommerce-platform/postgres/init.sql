CREATE DATABASE catalog_db;
CREATE DATABASE customer_db;
CREATE DATABASE inventory_db;
CREATE DATABASE order_db;
CREATE USER catalog WITH PASSWORD 'catalog';
CREATE USER customer WITH PASSWORD 'customer';
CREATE USER inventory WITH PASSWORD 'inventory';
CREATE USER orders WITH PASSWORD 'orders';
GRANT ALL PRIVILEGES ON DATABASE catalog_db TO catalog;
GRANT ALL PRIVILEGES ON DATABASE customer_db TO customer;
GRANT ALL PRIVILEGES ON DATABASE inventory_db TO inventory;
GRANT ALL PRIVILEGES ON DATABASE order_db TO orders;
\connect catalog_db
GRANT ALL ON SCHEMA public TO catalog;
\connect customer_db
GRANT ALL ON SCHEMA public TO customer;
\connect inventory_db
GRANT ALL ON SCHEMA public TO inventory;
\connect order_db
GRANT ALL ON SCHEMA public TO orders;
