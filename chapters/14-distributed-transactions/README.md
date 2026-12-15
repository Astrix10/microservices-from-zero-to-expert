# Chapter 14: Distributed Transactions

## Learning objectives
Explain the concepts, choose an appropriate design, implement or evaluate it, and reason about production failure modes.

## 1. Core concepts
Atomicity across services, two-phase commit, coordinators, blocking, isolation, compensation and consistency.

## 2. Engineering principles
Avoid distributed ACID transactions across independently owned services by default. Prefer local transactions plus explicit workflow state and compensation.

### Decision checklist
- Which business capability and invariant does this support?
- Which service owns authoritative state?
- What are latency, availability, consistency and security requirements?
- What happens when a dependency is slow, unavailable, duplicated or stale?
- How will the design be tested, observed, rolled back and operated?

## 3. Architecture view
```mermaid
flowchart LR
 C[Caller] --> G[Contract / boundary]
 G --> S[Owning service]
 S --> D[(Owned state)]
 S -. telemetry .-> O[Observability]
 S -. failure policy .-> R[Recovery]
```

## 4. Practical lab
**Scenario:** Compare 2PC with Saga for order and inventory reservation; identify coordinator and participant failure windows.

**Implementation sequence**
1. Record business requirements, invariants and non-functional constraints.
2. Define the contract, ownership boundary and state transitions.
3. Implement a minimal Java 21+ / Spring Boot / Maven path where code is appropriate.
4. Add JUnit 5 and Mockito tests; use Testcontainers for infrastructure-dependent behavior.
5. Exercise timeout, dependency failure, duplicate input and invalid data.
6. Document run, observe, troubleshoot and rollback steps.

**Acceptance criteria**
- Reproducible happy-path instructions.
- Explicit validation and error behavior.
- Tested failure behavior, not assumed behavior.
- Useful diagnostic logs, metrics and traces.
- No credentials or production secrets committed.

## 5. Failure modes and production considerations
Coordinator failure, lock duration, heuristic outcomes and partitions make 2PC operationally expensive across services.

Review capacity, security, ownership, compatibility and recovery before production use.

## 6. Exercises
1. Draw component and sequence diagrams for the lab.
2. Compare two alternatives and justify the selected approach.
3. Define three measurable non-functional requirements.
4. Inject a dependency failure and record observed behavior.
5. Write an ADR with context, options, decision and consequences.

## 7. Interview preparation
1. Why is local @Transactional insufficient?
2. When might 2PC be justified?
3. What is a heuristic outcome?

### Senior-level discussion
State assumptions and invariants, describe failure handling, quantify trade-offs where possible, and distinguish guarantees from best-effort behavior.

## 8. Implementation references
Runnable examples are introduced in the end-to-end project tracks. Pin dependency versions and record exact commands in each lab.

---
**Status:** Chapter guide committed; runnable project implementation is tracked separately.
