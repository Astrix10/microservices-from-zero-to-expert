package io.astrix.inventory;

import jakarta.persistence.*;
import java.time.Instant;

/** Stock aggregate; optimistic locking protects concurrent reservation updates. */
@Entity @Table(name="stock_items",uniqueConstraints=@UniqueConstraint(name="uk_stock_sku",columnNames="sku"))
public class StockItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=64) private String sku;
    @Column(nullable=false) private int availableQuantity;
    @Version private long version;
    @Column(nullable=false,updatable=false) private Instant updatedAt;
    protected StockItem(){}
    /** Creates a stock record with its initial available quantity. */
    public StockItem(String sku,int quantity){this.sku=sku;this.availableQuantity=quantity;this.updatedAt=Instant.now();}
    /** Removes quantity if sufficient stock exists. */
    public void reserve(int quantity){if(quantity<1)throw new IllegalArgumentException("Quantity must be positive");if(availableQuantity<quantity)throw new InsufficientStockException(sku,availableQuantity,quantity);availableQuantity-=quantity;updatedAt=Instant.now();}
    public Long getId(){return id;} public String getSku(){return sku;} public int getAvailableQuantity(){return availableQuantity;} public long getVersion(){return version;} public Instant getUpdatedAt(){return updatedAt;}
}
