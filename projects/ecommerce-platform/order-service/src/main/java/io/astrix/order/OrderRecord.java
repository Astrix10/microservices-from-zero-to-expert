package io.astrix.order;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

/** Order aggregate owned by the order service; it stores snapshots, not foreign keys across services. */
@Entity @Table(name="orders")
public class OrderRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private Long customerId;
    @Column(nullable=false,length=64) private String sku;
    @Column(nullable=false) private int quantity;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal totalAmount;
    @Column(nullable=false,length=24) private String status;
    @Column(nullable=false,updatable=false) private Instant createdAt;
    protected OrderRecord(){}
    /** Creates a submitted order after upstream validation and stock reservation. */
    public OrderRecord(Long customerId,String sku,int quantity,BigDecimal unitPrice){this.customerId=customerId;this.sku=sku;this.quantity=quantity;this.unitPrice=unitPrice;this.totalAmount=unitPrice.multiply(BigDecimal.valueOf(quantity));this.status="CONFIRMED";this.createdAt=Instant.now();}
    public Long getId(){return id;} public Long getCustomerId(){return customerId;} public String getSku(){return sku;} public int getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;} public BigDecimal getTotalAmount(){return totalAmount;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
}
