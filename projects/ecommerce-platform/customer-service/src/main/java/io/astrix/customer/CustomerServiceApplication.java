package io.astrix.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Boots the customer bounded context. */
@SpringBootApplication
public class CustomerServiceApplication {
    /** Starts the customer service. */
    public static void main(String[] args) { SpringApplication.run(CustomerServiceApplication.class, args); }
}
