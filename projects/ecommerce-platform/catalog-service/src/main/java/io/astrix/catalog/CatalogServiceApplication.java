package io.astrix.catalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Boots the catalogue bounded context. */
@SpringBootApplication
public class CatalogServiceApplication {
    /** Starts the catalogue service. */
    public static void main(String[] args) {
        SpringApplication.run(CatalogServiceApplication.class, args);
    }
}
