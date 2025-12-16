package com.portfolio.api_gateway.config;

import com.portfolio.api_gateway.filter.JwtAuthenticationFilter;
import com.portfolio.api_gateway.filter.RateLimitingFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final RateLimitingFilter rateLimitingFilter;

    public GatewayConfig(JwtAuthenticationFilter jwtFilter, RateLimitingFilter rateLimitingFilter) {
        this.jwtFilter = jwtFilter;
        this.rateLimitingFilter = rateLimitingFilter;
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r
                        .path("/api/auth/**")
                        .uri("http://localhost:8090"))
                
                .route("portfolio-service", r -> r
                        .path("/api/projects/**", "/api/categories/**", "/api/certificates/**")
                        .filters(f -> f
                                .filter(rateLimitingFilter.apply(new RateLimitingFilter.Config()))
                                // JWT filter appliqué mais GET sont publics (géré dans le filtre)
                                .filter(jwtFilter.apply(new JwtAuthenticationFilter.Config())))
                        .uri("http://localhost:8082"))
                
                // Leads Service route MUST be before admin-service to avoid conflict with /api/admin/**
                .route("leads-service", r -> r
                        .path("/api/leads/**", "/api/admin/leads/**")
                        .filters(f -> f
                                .filter(rateLimitingFilter.apply(new RateLimitingFilter.Config()))
                                // JWT filter appliqué mais POST /api/leads est public (géré dans le filtre)
                                .filter(jwtFilter.apply(new JwtAuthenticationFilter.Config())))
                        .uri("http://localhost:8083"))
                
                .route("admin-service", r -> r
                        .path("/api/admin/dashboard/**", "/api/admin/analytics/**")
                        .filters(f -> f
                                .filter(rateLimitingFilter.apply(new RateLimitingFilter.Config()))
                                .filter(jwtFilter.apply(new JwtAuthenticationFilter.Config())))
                        .uri("http://localhost:8084"))
                .build();
    }
}



