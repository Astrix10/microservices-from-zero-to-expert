# E-commerce Microservices Platform

First implementation slice of the 32-chapter microservices curriculum.

## Stack
- Java 21, Spring Boot 4.2.0, Spring Cloud 2026.0.0
- Maven multi-module build, Eureka, Spring Cloud Gateway
- PostgreSQL 17, Docker Compose

## Implemented in this slice
- `service-registry`: Eureka discovery server
- `api-gateway`: discovery-based route to the catalogue API
- `catalog-service`: validated product create/read API backed by PostgreSQL
- `customer-service`: customer registration and lookup with unique email enforcement
- `inventory-service`: stock initialization, lookup and transactional stock reservation with optimistic locking
- `order-service`: validates customer and product, reserves stock, then persists an order

## Run
Requires JDK 21+, Maven 3.9+ and Docker Compose.

```bash
mvn clean verify
docker compose up --build
```

Endpoints: Eureka at :8761, gateway health at :8080/actuator/health, products via :8080/api/catalog/products.

Create a product:
```bash
curl -X POST http://localhost:8080/api/catalog/products -H 'Content-Type: application/json' -d '{"sku":"BOOK-001","name":"Distributed Systems","description":"A practical guide","price":49.99}'
```

## Boundaries and status
The catalogue owns product data; other services must use its API and never query its tables. This is a learning baseline, not a production-ready platform. Customer, inventory, order, database migrations, security, tracing, messaging, outbox/Saga and Kubernetes are subsequent implementation slices. The local Docker setup uses one PostgreSQL server for convenience; production should isolate service credentials and data stores.
