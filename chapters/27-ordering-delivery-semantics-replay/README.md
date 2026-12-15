# Chapter 27: Ordering, Delivery Semantics and Replay

## Learning objectives
Explain the concepts, evaluate architectural alternatives, and reason about production guarantees and failure modes.

## 1. Core concepts
At-most/at-least/exactly-once delivery, partition ordering, offsets, acknowledgements, poison messages, DLQ, replay and schema compatibility.

## 2. Engineering principles
Ordering is usually guaranteed only within a partition or queue. Design aggregate keys and idempotent consumers; define replay operationally.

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
**Scenario:** Simulate duplicate, delayed and out-of-order Order events. Use aggregate versions and controlled offset replay.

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
Global ordering limits throughput. Replay can repeat side effects unless consumers are idempotent and replay-aware.

## 6. Exercises
1. Compare two architecture alternatives and quantify trade-offs.
2. Define three measurable non-functional requirements.
3. Draw a failure-state or recovery sequence diagram.
4. Design an operational runbook for the most serious failure.
5. Write an ADR with context, options, decision and consequences.

## 7. Interview preparation
1. What ordering does Kafka guarantee?
2. At-most vs at-least once?
3. How do you safely replay production events?

### Senior-level discussion
Explain what the architecture guarantees, what it does not guarantee, how failures are detected, and how business impact is bounded.

## 8. Implementation references
Runnable implementations are built in the project tracks. Pin versions and include exact commands and test evidence.

---
**Status:** Chapter guide committed; production project implementation is tracked separately.
