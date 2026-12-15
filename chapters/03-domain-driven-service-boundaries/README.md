# Chapter 03 — Domain-Driven Service Boundaries

## Learning objectives
- Identify business capabilities and domain boundaries.
- Explain domains, subdomains, bounded contexts, and ubiquitous language.
- Use context mapping to reason about relationships between candidate services.
- Avoid technical-layer decomposition and shared-database coupling.
- Propose service boundaries that can evolve with the business.

## 1. Why boundaries matter
Service decomposition is primarily a modelling problem. A service should represent a cohesive area of business behaviour, not simply a controller, database table, or technical layer.

A useful boundary keeps concepts that change together close together and reduces coordinated changes across teams. The boundary is a hypothesis validated against real workflows, domain language, data ownership, and change patterns.

## 2. Domain and subdomains
The domain is the business problem space the software supports. A subdomain is a distinct part of that problem space.

| Candidate subdomain | Example responsibility |
|---|---|
| Catalog | Product descriptions, categories, attributes |
| Ordering | Order placement and lifecycle |
| Inventory | Stock levels and reservations |
| Payments | Authorization, capture, refund |
| Shipping | Shipment creation and tracking |
| Customer | Customer profile and preferences |

A subdomain is not automatically a microservice. Several subdomains may remain in one deployable application when that is simpler and safer.

## 3. Bounded context
A bounded context is an explicit boundary within which a domain model and its language have a consistent meaning.

The same word can mean different things in different contexts. “Product” in Catalog may contain descriptions, images, and merchandising attributes. “Product” in Inventory may be represented by a stock-keeping identifier and warehouse quantities. Reusing one universal Product entity creates hidden coupling.

```mermaid
flowchart LR
  subgraph Catalog Context
    CP[Catalog Product]
    CD[Description, category, media]
  end
  subgraph Inventory Context
    IP[Inventory Item]
    ID[SKU, warehouse, quantity]
  end
  subgraph Ordering Context
    OP[Order Line]
    OD[SKU, price snapshot, quantity]
  end
  CP -. published product contract .-> IP
  CP -. catalog reference .-> OP
```

Each context owns its model. Integration happens through explicit contracts and translation where necessary, not by sharing internal domain objects.

## 4. Ubiquitous language
Ubiquitous language is the shared vocabulary used by domain experts and engineers inside a bounded context.

In Ordering, “Place Order”, “Confirm Order”, and “Cancel Order” should have precise business meanings. Avoid ambiguous terms like “process” for multiple unrelated transitions.

| Term | Context | Meaning |
|---|---|---|
| Reservation | Inventory | Temporary allocation of available stock |
| Order | Ordering | Customer purchase commitment and lifecycle |
| Authorization | Payments | Approval to capture funds under payment rules |
| Shipment | Shipping | Physical fulfilment unit and tracking lifecycle |

Refine the glossary with domain experts; these examples are not a universal domain model.

## 5. Discover boundaries with event storming
Event storming is a collaborative modelling technique. A lightweight workshop can follow this sequence:

1. Invite domain experts, engineers, product, and operations.
2. Capture important domain events in past tense: OrderPlaced, StockReserved, PaymentAuthorized.
3. Add commands that trigger events: PlaceOrder, ReserveStock, AuthorizePayment.
4. Identify policies and decisions that react to events.
5. Identify aggregates and consistency requirements.
6. Group events and commands into candidate bounded contexts.
7. Mark external systems, ownership, and unresolved questions.
8. Validate the model against real business scenarios and exceptions.

Example order flow:

```mermaid
flowchart LR
  Place[Place Order] --> Placed((Order Placed))
  Placed --> Reserve[Reserve Stock]
  Reserve --> Reserved((Stock Reserved))
  Reserved --> Authorize[Authorize Payment]
  Authorize --> Paid((Payment Authorized))
  Authorize --> Failed((Payment Failed))
  Failed --> Release[Release Stock]
```

This is a domain discovery sketch, not a complete distributed transaction design. Saga design will cover compensation, retries, timeouts, and durable workflow state.

## 6. Context mapping and integration relationships
Bounded contexts rarely operate in isolation. Context mapping makes dependencies and translation explicit.

- **Customer–Supplier:** one context provides a model or contract consumed by another; priorities and compatibility need coordination.
- **Conformist:** a downstream context adopts an upstream model because it cannot influence it.
- **Anti-Corruption Layer (ACL):** a translation layer protects one domain model from another system's concepts.
- **Shared Kernel:** contexts deliberately share a small model; this creates coordination cost and should be tightly governed.
- **Published Language:** a documented integration model, often an API schema or event contract, used by multiple consumers.

An ACL is useful when integrating with a legacy platform whose model should not leak into the new domain. Avoid adding translation layers without a concrete need.

## 7. Boundary design heuristics
1. Do the concepts share the same business language?
2. Do their rules and data change together?
3. Must their invariants be enforced in one local transaction?
4. Is there a clear business owner for the capability?
5. Can the context expose a stable contract?
6. Can consumers tolerate eventual consistency where required?
7. Does splitting reduce coordination more than it adds operational cost?

A warning sign is a proposed service that owns no meaningful business decisions and simply forwards requests to another service.

## 8. Example: Order and Inventory
A naive design lets Order Service and Inventory Service both update a shared orders and stock schema. This creates ambiguous ownership and makes independent evolution difficult.

A clearer model:
- Order Service owns order state and order lines.
- Inventory Service owns stock quantities and reservations.
- Order sends a reservation command or request.
- Inventory validates availability and records the reservation.
- Inventory communicates the outcome through a contract.
- Order transitions according to the outcome.

The cross-service workflow is not one ACID transaction. It needs explicit timeout, retry, duplicate handling, and compensation policies. Those details appear in later chapters.

## 9. Practical lab — map a bookstore domain
Create a domain map for a bookstore with catalogue, customer, cart, order, inventory, payment, and shipping capabilities.

Deliverables:
- A glossary of at least 12 domain terms.
- A list of business events in past tense.
- Candidate bounded contexts with owners and responsibilities.
- A context map showing upstream/downstream relationships.
- Data ownership for each context.
- Three boundary decisions you debated and why you chose the final option.

Do not create a separate service for every noun. Defend each boundary with business rules and change patterns.

## 10. Interview questions

### Beginner
1. What is a domain in Domain-Driven Design?
2. What is a subdomain?
3. What is a bounded context?
4. Why can the same business term have different meanings in different contexts?

### Intermediate
1. How does ubiquitous language help service decomposition?
2. What is event storming?
3. What is an Anti-Corruption Layer?
4. Why should services avoid sharing domain entities?

### Expert / SDE-2–SDE-3
1. How would you decide whether Order and Inventory belong in one bounded context?
2. A service boundary requires synchronous calls for every domain operation. What would you investigate?
3. How do you handle a legacy context whose data model conflicts with the new domain?
4. How would you validate service boundaries after the first production release?

## Exit criteria
You can distinguish subdomains from services, explain bounded contexts, model a basic domain flow, identify integration relationships, and defend data and service ownership decisions.

## Further reading
- Martin Fowler — Bounded Context: https://martinfowler.com/bliki/BoundedContext.html
- Martin Fowler — Event Storming: https://martinfowler.com/bliki/DomainEvent.html
- Domain-Driven Design reference material by Eric Evans and Vaughn Vernon.
