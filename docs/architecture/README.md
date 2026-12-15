# Architecture Diagrams

This directory contains cross-chapter diagrams and modelling conventions. Chapter-specific diagrams may live beside their chapter content.

## E-commerce context map (initial hypothesis)

```mermaid
flowchart TB
  Customer[Customer]
  subgraph Commerce
    Catalog[Catalog Context]
    Cart[Cart Context]
    Order[Ordering Context]
    Inventory[Inventory Context]
    Payment[Payments Context]
    Shipping[Shipping Context]
    Notification[Notification Context]
  end
  Customer --> Catalog
  Customer --> Cart
  Customer --> Order
  Order --> Inventory
  Order --> Payment
  Order --> Shipping
  Order -. domain events .-> Notification
  Inventory -. stock events .-> Catalog
  Shipping -. delivery events .-> Notification
```

This is a learning model, not a final deployment recommendation. A real system may combine contexts into fewer deployables. Validate boundaries against business rules, team ownership, data consistency requirements, and operational capacity.

## Modelling conventions
- Use domain terms, not implementation class names, in context maps.
- Label arrows with the contract or business interaction.
- Distinguish synchronous calls from asynchronous events.
- Mark authoritative data ownership.
- Show external systems and trust boundaries when relevant.
- Add failure and consistency behaviour to sequence diagrams when the workflow requires it.
- Treat diagrams as design artefacts: update them when the architecture changes.

## Diagram index

| Topic | Location |
|---|---|
| Basic e-commerce service interaction | Chapter 01 |
| Monolith, modular monolith, and microservices | Chapter 02 |
| Bounded contexts and order domain flow | Chapter 03 |
| Additional sequence and deployment diagrams | Added with later chapters |
