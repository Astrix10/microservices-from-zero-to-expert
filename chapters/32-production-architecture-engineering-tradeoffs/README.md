# Chapter 32: Production Architecture and Engineering Trade-offs

## Learning objectives
Explain the concepts, evaluate architectural alternatives, and reason about production guarantees and failure modes.

## 1. Core concepts
Architecture fitness functions, SLOs, cost, operability, evolutionary architecture, ADRs, threat models, incident learning and technical debt.

## 2. Engineering principles
There is no universally best architecture. Optimize for business constraints, ownership, failure isolation, delivery speed and operating cost.

### Decision checklist
- Which business invariant and service boundary are affected?
- What are the required consistency, latency, availability and recovery guarantees?
- What happens during partitions, stale reads, retries and partial failures?
- How will the system be observed, tested and operated?

## 3. Architecture view
```mermaid
flowchart LR
 U[Users / upstream systems] --> E[Edge and service boundaries]
 E --> S[Service topology]
 S --> D[(Owned data)]
 S -. signals .-> O[Observability]
 S -. recovery .-> R[Operations and recovery]
```

## 4. Practical lab
**Scenario:** Produce an ADR for an order platform: context, options, decision, consequences, SLOs, risks and migration plan.

**Implementation sequence**
1. Write assumptions, business invariants and measurable SLOs.
2. Draw the component, sequence and deployment views.
3. Implement a focused Java/Spring Boot lab where appropriate.
4. Add unit, integration and failure-injection tests.
5. Measure behavior under load or failure; record evidence.
6. Write operational, rollback and recovery instructions.

**Acceptance criteria**
- Reproducible steps and explicit assumptions.
- Measured or tested behavior, not unsupported claims.
- Failure and recovery paths documented.
- Security and operational risks identified.

## 5. Failure modes and production considerations
Premature microservices, unowned services, hidden coupling and untested recovery are systemic risks. Review architecture as constraints change.

## 6. Exercises
1. Compare two architecture alternatives and quantify trade-offs.
2. Define three measurable non-functional requirements.
3. Draw a failure-state or recovery sequence diagram.
4. Design an operational runbook for the most serious failure.
5. Write an ADR with context, options, decision and consequences.

## 7. Interview preparation
1. How do you justify microservices?
2. What trade-offs would you present to a staff engineer?
3. How do you evolve safely?

### Senior-level discussion
Explain what the architecture guarantees, what it does not guarantee, how failures are detected, and how business impact is bounded.

## 8. Implementation references
Runnable implementations are built in the project tracks. Pin versions and include exact commands and test evidence.

---
**Status:** Chapter guide committed; production project implementation is tracked separately.
