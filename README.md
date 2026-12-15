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

1. [Microservices Fundamentals](chapters/01-microservices-fundamentals/README.md)
2. Monoliths and Microservices
3. Domain-Driven Service Boundaries
4. Microservice Architecture Principles
5. RESTful Service Design
6. API Gateway
7. Service Discovery
8. Centralized Configuration

### Level 2 — Communication and Data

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

18. Timeouts, Retries and Circuit Breakers
19. Bulkheads, Rate Limiting and Load Shedding
20. Idempotency and Duplicate Message Handling
21. Microservices Security
22. OAuth 2.0 and JWT
23. Distributed Tracing and Observability
24. Docker and Container Design
25. Kubernetes and Deployment Strategies

### Level 4 — Advanced Distributed Systems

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
- [ ] Chapters 04–08 — Foundations
- [ ] Chapters 09–17 — Communication and Data
- [ ] Chapters 18–25 — Resilience, Security and Operations
- [ ] Chapters 26–32 — Advanced Distributed Systems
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
