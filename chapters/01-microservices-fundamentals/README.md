# Chapter 01 — Microservices Fundamentals

## Learning objectives

By the end of this chapter, you should be able to:

1. Define a microservice in terms of business capability, ownership, and independent deployability.
2. Explain why microservices are an architectural style rather than a framework or deployment checkbox.
3. Distinguish service autonomy from simply splitting an application into multiple processes.
4. Describe the benefits, costs, and operational prerequisites of a distributed architecture.
5. Recognize when a modular monolith is the better engineering choice.

## 1. What is a microservice?

A microservice is a small, independently deployable application component organized around a cohesive business capability. It owns a well-defined responsibility and exposes a contract through which other components interact with it.

The word *small* is relative. A service is not defined by a target number of classes, lines of code, or developers. Its boundary should minimize unnecessary coupling while keeping related business behaviour together.

A useful working definition:

> A microservice is an independently deployable unit that owns a cohesive business capability, controls its internal implementation and data, and collaborates with other services through explicit contracts.

Four ideas matter:

- **Business capability:** the service exists because the business has a distinct responsibility, not because a technical layer needs its own process.
- **Cohesion:** behaviour and data that change together should generally remain together.
- **Autonomy:** the team can build, test, release, and operate the service without coordinating every change with all other teams.
- **Explicit contracts:** consumers depend on published APIs or events, not another service's internal classes or database tables.

## 2. A simple example

Consider an e-commerce application. Its major business capabilities may include:

- Catalog — product information and search.
- Inventory — stock availability and reservation.
- Order — order lifecycle and order state.
- Payment — payment authorization and refund lifecycle.
- Notification — delivery of email, SMS, or push messages.

These are candidate service boundaries, not a rule that every capability must become a separate service on day one.

An order workflow might look like this:

```mermaid
flowchart LR
    Client[Web / Mobile Client] --> Gateway[API Gateway]
    Gateway --> Order[Order Service]
    Order --> Inventory[Inventory Service]
    Order --> Payment[Payment Service]
    Order -. order event .-> Broker[Message Broker]
    Broker --> Notification[Notification Service]
```

The diagram is intentionally simplified. It does not yet define consistency, failure handling, authentication, or the exact communication protocol. Those are separate design decisions covered in later chapters.

## 3. What makes a service autonomous?

A service boundary is meaningful only when it creates a useful ownership boundary.

| Concern | Healthy service boundary | Warning sign |
|---|---|---|
| Code | Internal implementation is hidden | Other services import internal classes |
| Data | Service owns its writes and schema | Multiple services update the same tables |
| Deployment | Can be released independently | Every release requires a coordinated deployment |
| Contract | Versioned API or event contract | Consumers rely on undocumented behaviour |
| Failure | Failure impact is bounded | One service outage cascades through the system |
| Ownership | Clear business and operational owner | Responsibility is split ambiguously |

Independent deployment does not mean services never coordinate. It means coordination happens through stable contracts and deliberate compatibility practices rather than shared implementation details.

## 4. Benefits — and their price

### Potential benefits

- Independent release cycles for different business capabilities.
- Clearer ownership and team boundaries.
- Technology choices can vary where there is a real business or operational reason.
- Components can be scaled according to their own workload.
- A failure can be isolated when the system is designed with appropriate resilience.

### Costs and risks

- Network calls introduce latency and partial failure.
- Data consistency becomes harder when a business operation spans services.
- Debugging requires logs, metrics, traces, and correlation across boundaries.
- Deployment, configuration, secrets, and infrastructure become more complex.
- API and event contracts require compatibility discipline.
- Operational maturity is mandatory; automation and observability are not optional extras.

**Key principle:** microservices exchange some local simplicity for distributed autonomy. If the organization cannot operate distributed systems reliably, the architecture may increase risk rather than reduce it.

## 5. When should you not choose microservices?

A modular monolith is often the better starting point when:

- The product and domain boundaries are still changing rapidly.
- A small team can comfortably own the whole application.
- Independent scaling or deployment is not yet a real requirement.
- Operational tooling and on-call capability are immature.
- The proposed services would communicate synchronously for nearly every operation.
- Multiple services would need to share the same data and transaction boundary.

A modular monolith can still enforce strong domain boundaries internally. It can be split later when independent deployment, scaling, ownership, or reliability requirements justify the additional distributed-systems cost.

## 6. Common misconceptions

| Misconception | Better understanding |
|---|---|
| Every microservice must be tiny | Cohesion and autonomy matter more than size |
| One service equals one database server | Logical data ownership is essential; physical infrastructure can vary |
| REST automatically makes an application microservices-based | Architecture depends on boundaries and ownership, not protocol |
| More services mean better scalability | More services also mean more network and operational overhead |
| Microservices eliminate coupling | They move coupling to contracts, data, workflows, and operations |
| A service must use a different technology | A consistent stack is often simpler and safer |

## 7. Architecture review checklist

Before extracting a service, ask:

1. What business capability does it own?
2. Which data is authoritative inside this boundary?
3. Which operations must be transactionally consistent?
4. What API or event contract will consumers use?
5. Can it be deployed without coordinating every consumer?
6. What happens when a dependency is slow or unavailable?
7. How will the team observe and support it in production?
8. What concrete requirement justifies a separate service?

If these questions have no credible answers, the boundary is not ready.

## 8. Practical exercise — identify candidate boundaries

For a small online bookstore, propose boundaries for:

- Book catalogue and search
- Customer profile
- Shopping cart
- Order management
- Stock management
- Payment
- Notifications

For each candidate, write:

- Its business responsibility.
- The data it owns.
- Two operations it exposes.
- One event it may publish or consume.
- One failure that should not bring down unrelated capabilities.

Do not split the system merely to produce the longest service list. Explain why each boundary is cohesive and independently useful.

## 9. Interview questions

### Beginner

1. What is a microservice?
2. What are the main characteristics of a microservice?
3. Is a microservice necessarily a small application?
4. What is the difference between a monolith and a microservices architecture?
5. What is a modular monolith?

### Intermediate

1. How do you identify microservice boundaries?
2. Why is database-per-service associated with microservices?
3. What does independent deployability mean?
4. What are the main disadvantages of microservices?
5. When would you avoid microservices?

### Expert / SDE-2–SDE-3

1. A team proposes splitting a monolith into 25 services. How would you evaluate the proposal?
2. Two candidate services need a strongly consistent transaction. What does that tell you about their boundary?
3. How would you detect that a service is only a distributed version of a shared module?
4. How do team structure and ownership affect service boundaries?
5. What operational capabilities must exist before a company adopts microservices at scale?

## 10. Exit criteria

You are ready to move on when you can:

- Explain the definition without relying on framework names.
- Give a reasoned case for a modular monolith.
- Identify candidate business capabilities and defend their boundaries.
- Explain at least three benefits and three costs.
- Answer the expert questions with trade-offs rather than slogans.

## Further reading

- Martin Fowler — Microservices: https://martinfowler.com/articles/microservices.html
- Martin Fowler — MonolithFirst: https://martinfowler.com/bliki/MonolithFirst.html
- Sam Newman — Building Microservices (book): use as a deeper reference for service boundaries, communication, and operational concerns.

---

**Next chapter:** Monoliths and Microservices — compare deployment, scaling, coupling, data ownership, and operational complexity using concrete architectures.
