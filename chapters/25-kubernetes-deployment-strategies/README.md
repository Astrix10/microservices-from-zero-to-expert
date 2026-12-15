# Chapter 25: Kubernetes and Deployment Strategies

## Learning objectives
Explain the concepts, select a design, implement or evaluate it, and reason about production failure modes.

## 1. Core concepts
Pods, Deployments, Services, Ingress, ConfigMaps, Secrets, probes, requests/limits, HPA, rolling, blue-green and canary.

## 2. Engineering principles
Kubernetes reconciles desired state. Readiness controls traffic; liveness restarts unhealthy processes; startup probes protect slow boot.

### Decision checklist
- Which business invariant and service boundary are involved?
- What consistency, latency, availability and security guarantees are required?
- What happens on duplicate delivery, timeout, process crash or partial failure?
- How will operators observe, replay, recover and roll back the workflow?

## 3. Architecture view
```mermaid
flowchart LR
 P[Producer / caller] --> B[Broker or boundary]
 B --> C[Consumer / service]
 C --> DB[(Owned state)]
 C -. telemetry .-> O[Observability]
 C -. failure .-> DLQ[Recovery / DLQ]
```

## 4. Practical lab
**Scenario:** Deploy Spring services with Deployment, Service, ConfigMap, Secret references, probes and resource requests. Practice rollout/rollback.

**Implementation sequence**
1. State invariants and delivery/consistency expectations.
2. Define schemas, contracts and ownership.
3. Implement a Java 21+ Spring Boot/Maven example where applicable.
4. Add JUnit 5 and Mockito tests; use Testcontainers for infrastructure integration.
5. Inject duplicates, restarts, timeouts, malformed input and dependency outages.
6. Document run commands, metrics, troubleshooting and recovery.

**Acceptance criteria**
- Reproducible setup and happy path.
- Explicit validation and error contract.
- Failure and edge cases tested.
- Operational signals and recovery instructions.
- No credentials committed.

## 5. Failure modes and production considerations
Bad readiness sends traffic to broken pods; aggressive liveness creates restart loops. Use disruption budgets and graceful shutdown.

Consider throughput, backpressure, data retention, security, compatibility and operational ownership.

## 6. Exercises
1. Draw component and sequence diagrams.
2. Compare two alternatives and justify the trade-off.
3. Define measurable non-functional requirements.
4. Inject a failure and document recovery behavior.
5. Write an ADR recording context, options, decision and consequences.

## 7. Interview preparation
1. Deployment vs StatefulSet?
2. Readiness vs liveness?
3. How do rolling updates maintain availability?

### Senior-level discussion
State assumptions and guarantees precisely. Explain failure windows, operational controls and trade-offs.

## 8. Implementation references
Runnable examples are developed in the end-to-end project tracks. Pin versions and record exact commands in each lab.

---
**Status:** Chapter guide committed; runnable project implementation is tracked separately.
