package io.astrix.order;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/** Configures service-discovery-aware HTTP clients for synchronous orchestration. */
@Configuration
public class ServiceClientsConfiguration {
    /** Creates a RestClient builder that resolves logical service IDs through discovery. */
    @Bean @LoadBalanced
    RestClient.Builder loadBalancedRestClientBuilder(){return RestClient.builder();}
}
