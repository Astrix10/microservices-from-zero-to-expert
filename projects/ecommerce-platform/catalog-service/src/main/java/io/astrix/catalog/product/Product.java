package io.astrix.catalog.product;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

/** Persistent product aggregate owned exclusively by the catalogue service. */
@Entity
@Table(name = "products", uniqueConstraints = @UniqueConstraint(name = "uk_products_sku", columnNames = "sku"))
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 64) private String sku;
    @Column(nullable = false, length = 160) private String name;
    @Column(length = 2000) private String description;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal price;
    @Column(nullable = false, updatable = false) private Instant createdAt;
    protected Product() { }
    /** Creates a product from validated command data. */
    public Product(String sku, String name, String description, BigDecimal price) {
        this.sku=sku; this.name=name; this.description=description; this.price=price; this.createdAt=Instant.now();
    }
    public Long getId(){return id;} public String getSku(){return sku;} public String getName(){return name;}
    public String getDescription(){return description;} public BigDecimal getPrice(){return price;} public Instant getCreatedAt(){return createdAt;}
}
