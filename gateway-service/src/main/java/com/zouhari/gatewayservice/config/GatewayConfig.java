package com.zouhari.gatewayservice.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("customer", r -> r.path("/api/customer/commands/**", "/api/customer/query/**").filters(f -> f.stripPrefix(2)).uri("lb://customer-service"))
            .route("inventory", r -> r.path("/api/inventory/commands/**", "/api/inventory/query/**").filters(f -> f.stripPrefix(2)).uri("lb://inventory-service"))
            .route("order", r -> r.path("/api/order/commands/**", "/api/order/query/**").filters(f -> f.stripPrefix(2)).uri("lb://order-service"))
            .route("analytics", r -> r.path("/api/analytics/**").filters(f -> f.stripPrefix(2)).uri("lb://analytics-service"))
            .build();
    }
}
