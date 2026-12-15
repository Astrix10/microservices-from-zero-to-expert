# Microservices Engineering: From Zero to Expert

A practical, implementation-first learning path for designing, building, testing, securing, deploying, and operating production-grade microservices with Java and the Spring ecosystem.

> **Primary goal:** develop the engineering judgement expected of an SDE-2/SDE-3 backend engineer—not merely memorize patterns or framework annotations.

## Learning outcomes

By completing this repository, you should be able to:

- Identify service boundaries using business capabilities and domain modelling.
- Choose synchronous and asynchronous communication deliberately.
- Design data ownership and consistency across independently deployed services.
- Implement resilience, security, observability, and operational readiness.
- Reason about distributed transactions, ordering, retries, idempotency, and failure.
- Deploy and operate containerized services in cloud-native environments.
- Explain architectural trade-offs in system-design and senior-engineering interviews.

## Technology baseline

| Area | Technology |
|---|---|
| Language | Java 21+ |
| Application framework | Spring Boot, Spring Cloud |
| API and communication | REST, OpenFeign, WebClient |
| Messaging | Apache Kafka, RabbitMQ |
| Persistence | PostgreSQL, Spring Data JPA |
| Caching | Redis |
| Security | Spring Security, OAuth 2.0, JWT |
| Resilience | Resilience4j |
| Containers and orchestration | Docker, Kubernetes |
| Observability | OpenTelemetry, Prometheus, Grafana, Jaeger |
| Testing | JUnit 5, Mockito, Testcontainers |
| Build and automation | Maven, GitHub Actions |

Versions will be pinned in each hands-on project so examples remain reproducible. Tools are introduced when their underlying concepts are understood.

## Curriculum

### Level 1 — Foundations

4. [Microservice Architecture Principles](chapters/04-microservice-architecture-principles/README.md)
5. [RESTful Service Design](chapters/05-restful-service-design/README.md)
6. [API Gateway](chapters/06-api-gateway/README.md)
7. [Service Discovery](chapters/07-service-discovery/README.md)
8. [Centralized Configuration](chapters/08-centralized-configuration/README.md)

1. [Microservices Fundamentals](chapters/01-microservices-fundamentals/README.md)
2. Monoliths and Microservices
3. Domain-Driven Service Boundaries
4. Microservice Architecture Principles
5. RESTful Service Design
6. API Gateway
7. Service Discovery
8. Centralized Configuration

### Level 2 — Communication and Data

9. [Synchronous Inter-Service Communication](chapters/09-synchronous-inter-service-communication/README.md)
10. [Asynchronous Messaging](chapters/10-asynchronous-messaging/README.md)
11. [Apache Kafka](chapters/11-apache-kafka/README.md)
12. [RabbitMQ](chapters/12-rabbitmq/README.md)
13. [Database per Service](chapters/13-database-per-service/README.md)
14. [Distributed Transactions](chapters/14-distributed-transactions/README.md)
15. [Saga Pattern](chapters/15-saga-pattern/README.md)
16. [Transactional Outbox and Inbox](chapters/16-transactional-outbox-inbox/README.md)
17. [CQRS and Event-Driven Architecture](chapters/17-cqrs-event-driven-architecture/README.md)

9. Synchronous Inter-Service Communication
10. Asynchronous Messaging
11. Apache Kafka
12. RabbitMQ
13. Database per Service
14. Distributed Transactions
15. Saga Pattern
16. Transactional Outbox and Inbox
17. CQRS and Event-Driven Architecture

### Level 3 — Resilience, Security and Operations

18. [Timeouts, Retries and Circuit Breakers](chapters/18-timeouts-retries-circuit-breakers/README.md)
19. [Bulkheads, Rate Limiting and Load Shedding](chapters/19-bulkheads-rate-limiting-load-shedding/README.md)
20. [Idempotency and Duplicate Message Handling](chapters/20-idempotency-duplicate-message-handling/README.md)
21. [Microservices Security](chapters/21-microservices-security/README.md)
22. [OAuth 2.0 and JWT](chapters/22-oauth2-jwt/README.md)
23. [Distributed Tracing and Observability](chapters/23-distributed-tracing-observability/README.md)
24. [Docker and Container Design](chapters/24-docker-container-design/README.md)
25. [Kubernetes and Deployment Strategies](chapters/25-kubernetes-deployment-strategies/README.md)

18. Timeouts, Retries and Circuit Breakers
19. Bulkheads, Rate Limiting and Load Shedding
20. Idempotency and Duplicate Message Handling
21. Microservices Security
22. OAuth 2.0 and JWT
23. Distributed Tracing and Observability
24. Docker and Container Design
25. Kubernetes and Deployment Strategies

### Level 4 — Advanced Distributed Systems

26. [Consistency, Availability and Partition Tolerance](chapters/26-consistency-availability-partition-tolerance/README.md)
27. [Ordering, Delivery Semantics and Replay](chapters/27-ordering-delivery-semantics-replay/README.md)
28. [Caching and Data Synchronization](chapters/28-caching-data-synchronization/README.md)
29. [Scalability and Performance Engineering](chapters/29-scalability-performance-engineering/README.md)
30. [Multi-Region Architecture and Disaster Recovery](chapters/30-multi-region-disaster-recovery/README.md)
31. [Service Mesh and Platform Engineering](chapters/31-service-mesh-platform-engineering/README.md)
32. [Production Architecture and Engineering Trade-offs](chapters/32-production-architecture-engineering-tradeoffs/README.md)

26. Consistency, Availability and Partition Tolerance
27. Ordering, Delivery Semantics and Replay
28. Caching and Data Synchronization
29. Scalability and Performance Engineering
30. Multi-Region Architecture and Disaster Recovery
31. Service Mesh and Platform Engineering
32. Production Architecture and Engineering Trade-offs

Each chapter will include conceptual notes, architecture diagrams, Java/Spring examples where relevant, practical labs, exercises, failure scenarios, and interview questions. Topics that do not need code will focus on decision-making and operational reasoning.

## End-to-end projects

Projects will be developed progressively as the required concepts are introduced.

1. **E-commerce platform** — catalog, customer, order, and inventory services; gateway and service discovery.
2. **Event-driven order processing** — Kafka, Saga orchestration/choreography, outbox, retries, and dead-letter handling.
3. **Payment platform** — idempotency, transaction boundaries, reconciliation, and failure recovery.
4. **Notification platform** — multi-channel delivery, consumer groups, retry policies, and DLQ.
5. **Ride-booking platform** — concurrency, location updates, coordination, and real-time workflows.
6. **Production microservices platform** — security, observability, Kubernetes, CI/CD, and operational runbooks.

## Standard chapter layout

```text
chapter-XX-topic/
├── README.md
├── theory/
├── diagrams/
├── examples/
│   ├── java/
│   ├── spring-boot/
│   └── configuration/
├── labs/
│   ├── practical-implementation/
│   ├── exercises/
│   └── interview-scenarios/
├── projects/
└── interview-questions/
    ├── beginner.md
    ├── intermediate.md
    └── expert.md
```

A chapter may adapt this layout where a directory would otherwise be empty or artificial.

## Engineering standards

- Prefer small, runnable examples over disconnected snippets.
- Explain **why** a pattern is used, its alternatives, and its failure modes.
- Use professional Javadoc for public Java types and non-obvious APIs.
- Include tests for success paths, edge cases, and failure behaviour.
- Document prerequisites and exact commands to run each lab.
- Use Mermaid diagrams where they improve architectural clarity.
- Never claim a test, benchmark, or deployment passed unless it was actually executed.
- Keep secrets out of source control; provide safe configuration examples.
- Record important trade-offs and production considerations.

## Progress

- [x] Repository foundation and curriculum
- [x] Chapter 01 — Microservices Fundamentals
- [x] Chapter 02 — Monoliths vs Microservices
- [x] Chapter 03 — Domain-Driven Service Boundaries
- [x] Chapters 04–08 — Foundations (chapter guides committed)
- [x] Chapters 09–17 — Communication and Data (chapter guides committed)
- [x] Chapters 18–25 — Resilience, Security and Operations (chapter guides committed)
- [x] Chapters 26–32 — Advanced Distributed Systems (chapter guides committed)
- [ ] End-to-end projects and production deployment

## How to study

Follow chapters in order. For each chapter:

1. Read the theory and inspect the diagrams.
2. Run the examples locally.
3. Complete the lab without copying the solution first.
4. Work through failure and interview scenarios.
5. Summarize the key trade-offs in your own words.

## Repository scope

This repository focuses on **microservices engineering and implementation**. Keep the distinction clear:

- **Microservices:** service decomposition, communication, data ownership, resilience, deployment, and operations.
- **Backend HLD:** system-level architecture and capacity/design decisions.
- **Backend LLD:** object-oriented design, class modelling, and implementation-level patterns.

---

Maintained as a hands-on engineering reference for continuous learning and interview preparation.


## Runnable implementation projects

- [E-commerce Microservices Platform](projects/ecommerce-platform/README.md) — first runnable slice: Eureka discovery, API Gateway and PostgreSQL-backed Catalog service.
