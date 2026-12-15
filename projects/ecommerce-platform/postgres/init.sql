CREATE DATABASE catalog_db;
CREATE USER catalog WITH PASSWORD 'catalog';
GRANT ALL PRIVILEGES ON DATABASE catalog_db TO catalog;
\connect catalog_db
GRANT ALL ON SCHEMA public TO catalog;
