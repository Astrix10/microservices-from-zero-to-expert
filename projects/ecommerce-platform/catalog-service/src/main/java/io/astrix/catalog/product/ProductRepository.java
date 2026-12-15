package io.astrix.catalog.product;

import org.springframework.data.jpa.repository.JpaRepository;

/** Persistence port for catalogue-owned products. */
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsBySku(String sku);
    java.util.Optional<Product> findBySku(String sku);
}
