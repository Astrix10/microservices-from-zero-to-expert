package io.astrix.customer;

import jakarta.persistence.*;
import java.time.Instant;

/** Customer aggregate owned by the customer service. */
@Entity @Table(name="customers", uniqueConstraints=@UniqueConstraint(name="uk_customer_email", columnNames="email"))
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=120) private String fullName;
    @Column(nullable=false,length=254) private String email;
    @Column(nullable=false,updatable=false) private Instant createdAt;
    protected Customer() { }
    /** Creates a customer from validated input. */
    public Customer(String fullName,String email){this.fullName=fullName;this.email=email.toLowerCase();this.createdAt=Instant.now();}
    public Long getId(){return id;} public String getFullName(){return fullName;} public String getEmail(){return email;} public Instant getCreatedAt(){return createdAt;}
}
