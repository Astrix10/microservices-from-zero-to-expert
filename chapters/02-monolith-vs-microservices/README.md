# Chapter 02 — Monoliths vs Microservices

## Learning objectives
Compare monolithic, modular-monolithic, and microservices architectures; identify coupling and deployment constraints; choose an architecture from measurable requirements; and plan a safe evolution path.

## 1. Architecture is a set of trade-offs
A monolith packages multiple capabilities into one deployable unit. A microservices system distributes capabilities across independently deployable services. Neither shape guarantees good modularity.

A poorly modularized monolith can have severe internal coupling. A poorly designed microservices system can reproduce that coupling over a network while adding latency, partial failure, distributed data, and operational overhead.

## 2. Three common shapes

### Traditional monolith
One application is built and deployed as a unit. Its modules may be separated in code, but they share a runtime and often a database.

```mermaid
flowchart TB
  Client --> App[Single Application]
  subgraph App
    UI[Presentation] --> Domain[Business Modules]
    Domain --> Data[Persistence Layer]
  end
  App --> DB[(Shared Database)]
```

### Modular monolith
The application remains one deployable unit, but modules enforce explicit boundaries. Modules own their domain logic and access patterns; cross-module interaction occurs through defined interfaces or internal events.

```mermaid
flowchart TB
  Client --> App[Single Deployable Application]
  subgraph App
    Catalog[Catalog Module]
    Orders[Orders Module]
    Inventory[Inventory Module]
    Payments[Payments Module]
    Orders -->|defined interface| Inventory
    Orders -->|defined interface| Payments
  end
  App --> DB[(Database with logical ownership)]
```

### Microservices
Capabilities are deployed independently and collaborate through network contracts and messaging.

```mermaid
flowchart TB
  Client --> Gateway[API Gateway]
  Gateway --> Catalog[Catalog Service]
  Gateway --> Orders[Order Service]
  Orders --> Inventory[Inventory Service]
  Orders --> Payments[Payment Service]
  Orders -. event .-> Broker[(Message Broker)]
  Broker --> Notify[Notification Service]
  Catalog --> CDB[(Catalog DB)]
  Orders --> ODB[(Order DB)]
  Inventory --> IDB[(Inventory DB)]
  Payments --> PDB[(Payment DB)]
```

Logical ownership of data matters more than whether every service has a physically separate database server.

## 3. Comparison

| Dimension | Monolith | Modular monolith | Microservices |
|---|---|---|---|
| Deployment | One unit | One unit | Multiple independent units |
| Runtime | Usually shared | Usually shared | Separate processes |
| Module boundaries | May be weak | Explicit and enforced | Explicit service contracts |
| Network failure | Mostly internal calls | Mostly internal calls | A normal design concern |
| Data transactions | Often local ACID | Often local ACID | Cross-service consistency needs workflows |
| Scaling | Scale application as a whole | Usually scale as a whole | Scale services independently |
| Operations | Lower initial overhead | Lower-to-moderate overhead | Higher platform and operational overhead |
| Technology diversity | Usually constrained | Usually constrained | Possible, but adds maintenance cost |
| Release coordination | Application-wide | Application-wide | Independent if contracts permit |

## 4. Coupling: the deciding factor
Evaluate code coupling, data coupling, release coupling, runtime coupling, and organizational coupling. A distributed monolith exists when services are separately deployed but tightly coupled through synchronous call chains, shared schemas, lockstep releases, or coordinated changes.

## 5. When does microservices architecture make sense?
Look for concrete drivers:
- Different capabilities have materially different scaling profiles.
- Teams need independent release cadence and have clear ownership.
- Reliability boundaries are required and can be implemented.
- Domain boundaries are understood and relatively stable.
- The organization can support deployment automation, monitoring, tracing, incident response, and secure service communication.

Do not use “modern architecture” or “we need scalability” as the only justification. State the workload, bottleneck, release constraint, or ownership problem the design addresses.

## 6. A decision framework
Score each factor from 1 (low) to 5 (high). This is a conversation aid, not an automatic selector.

| Factor | Questions |
|---|---|
| Domain stability | Are business capabilities and boundaries understood? |
| Team autonomy | Are there teams that can own capabilities end to end? |
| Independent scaling | Are workload profiles significantly different? |
| Release pressure | Is coordinated release a recurring bottleneck? |
| Operational maturity | Are CI/CD, observability, incident response, and automation established? |
| Data autonomy | Can capabilities own data without routine cross-service writes? |

If domain stability, data autonomy, and operational maturity are low, begin with a modular monolith and strengthen boundaries. Reassess when real constraints emerge.

## 7. Evolution path: monolith to services
1. Map business capabilities and current dependencies.
2. Identify a cohesive boundary with a clear owner.
3. Create an internal module boundary before creating a network boundary.
4. Define the contract and ownership of the data.
5. Remove direct database access from consumers.
6. Extract the module behind a stable API or event contract.
7. Add timeouts, telemetry, security, and failure handling.
8. Deploy gradually and compare operational outcomes.
9. Remove obsolete paths only after migration is verified.

Avoid a big-bang rewrite. The strangler pattern can route selected capabilities to a new implementation while the legacy system remains operational.

```mermaid
flowchart LR
  Client --> Router[Routing / Facade]
  Router --> Legacy[Existing Monolith]
  Router --> NewSvc[Extracted Service]
  Legacy -. migrate capability by capability .-> NewSvc
```

## 8. Practical exercise
A growing ticket-booking company has one Java application and one relational database. Search traffic is high, payment releases are tightly controlled, and the team has six engineers. Deployments are slow, but there is no production tracing and only basic CI.

Prepare an architecture recommendation:
1. Which modules would you identify?
2. Would you extract search, payment, or neither immediately?
3. What evidence would justify the first extraction?
4. What platform capabilities must be built first?
5. What migration risks would you mitigate?

Include a recommendation, alternatives considered, risks, and measurable success criteria.

## 9. Interview questions

### Beginner
1. What is the difference between a monolith and microservices?
2. What is a modular monolith?
3. Can a monolith be scalable?
4. Does splitting an application into services automatically reduce coupling?

### Intermediate
1. What is a distributed monolith?
2. How would you identify a good extraction candidate?
3. What are the risks of a big-bang migration?
4. How does database sharing affect service autonomy?

### Expert / SDE-2–SDE-3
1. A monolith deploys once a week because regression testing takes too long. Would microservices solve the problem?
2. How would you migrate one business capability without downtime?
3. How do you prove that independent deployment has actually been achieved?
4. What organizational capabilities should precede service decomposition?

## Exit criteria
You can explain all three architecture shapes, diagnose distributed-monolith symptoms, recommend an architecture from business constraints, and outline a safe incremental migration.
