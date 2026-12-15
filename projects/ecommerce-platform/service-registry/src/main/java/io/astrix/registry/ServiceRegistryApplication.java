package io.astrix.registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/** Boots the Eureka service registry for local service discovery. */
@EnableEurekaServer
@SpringBootApplication
public class ServiceRegistryApplication {
    /** Starts the registry process. */
    public static void main(String[] args) {
        SpringApplication.run(ServiceRegistryApplication.class, args);
    }
}
