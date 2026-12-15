package io.astrix.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Boots the inventory bounded context. */
@SpringBootApplication
public class InventoryServiceApplication {
    /** Starts the inventory service. */
    public static void main(String[] args){SpringApplication.run(InventoryServiceApplication.class,args);}
}
