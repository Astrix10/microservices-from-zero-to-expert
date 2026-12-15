package io.astrix.catalog.product;

import java.math.BigDecimal;
import java.time.Instant;

/** Public representation of a product resource. */
public record ProductResponse(Long id, String sku, String name, String description, BigDecimal price, Instant createdAt) {
    /** Maps the persistence entity to the API contract. */
    public static ProductResponse from(Product p) { return new ProductResponse(p.getId(),p.getSku(),p.getName(),p.getDescription(),p.getPrice(),p.getCreatedAt()); }
}
