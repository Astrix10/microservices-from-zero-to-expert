package io.astrix.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Boots the platform's HTTP edge gateway. */
@SpringBootApplication
public class ApiGatewayApplication {
    /** Starts the gateway process. */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
