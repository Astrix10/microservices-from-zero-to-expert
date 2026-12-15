# Chapter 13: Database per Service

## Learning objectives
Explain the concepts, choose an appropriate design, implement or evaluate it, and reason about production failure modes.

## 1. Core concepts
Data ownership, private persistence, schema isolation, cross-service queries, API composition, CQRS read models and migrations.

## 2. Engineering principles
A service owns its writes and schema. Other services consume APIs/events instead of querying its tables. Physical separation may be incremental if ownership is enforced.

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
**Scenario:** Split customer, order and inventory schemas; prohibit cross-service writes and build an API-composed view.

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
Shared tables create release coupling. Replace cross-service joins with composition, projections or replicated read models—with consistency trade-offs.

Review capacity, security, ownership, compatibility and recovery before production use.

## 6. Exercises
1. Draw component and sequence diagrams for the lab.
2. Compare two alternatives and justify the selected approach.
3. Define three measurable non-functional requirements.
4. Inject a dependency failure and record observed behavior.
5. Write an ADR with context, options, decision and consequences.

## 7. Interview preparation
1. Why database per service?
2. How do you implement reporting across services?
3. How do migrations remain safe?

### Senior-level discussion
State assumptions and invariants, describe failure handling, quantify trade-offs where possible, and distinguish guarantees from best-effort behavior.

## 8. Implementation references
Runnable examples are introduced in the end-to-end project tracks. Pin dependency versions and record exact commands in each lab.

---
**Status:** Chapter guide committed; runnable project implementation is tracked separately.
