package io.astrix.customer;

import org.springframework.data.jpa.repository.JpaRepository;

/** Persistence operations for customer-owned records. */
public interface CustomerRepository extends JpaRepository<Customer,Long> { boolean existsByEmailIgnoreCase(String email); }
