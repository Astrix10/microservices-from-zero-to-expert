package io.astrix.order;

import org.springframework.data.jpa.repository.JpaRepository;

/** Persistence port for order-owned aggregates. */
public interface OrderRepository extends JpaRepository<OrderRecord,Long>{}
