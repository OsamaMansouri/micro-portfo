package com.portfolio.api_gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    @Value("${jwt.secret:your-256-bit-secret-key-change-in-production-min-32-chars}")
    private String jwtSecret;

    public JwtAuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            
            // Public endpoints that don't require authentication
            String path = request.getURI().getPath();
            String method = request.getMethod() != null ? request.getMethod().name() : "";
            
            // GET requests to projects, categories, certificates are always public
            // POST /api/leads is public (contact form)
            if (isPublicEndpoint(path, method)) {
                return chain.filter(exchange);
            }

            // Check for Authorization header
            if (!request.getHeaders().containsKey("Authorization")) {
                return onError(exchange, "Missing authorization header", HttpStatus.UNAUTHORIZED);
            }

            String authHeader = request.getHeaders().getFirst("Authorization");
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return onError(exchange, "Invalid authorization header", HttpStatus.UNAUTHORIZED);
            }

            String token = authHeader.substring(7);

            try {
                // Validate JWT token
                SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
                Claims claims = Jwts.parser()
                        .verifyWith(key)
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();

                // Add user info to request headers
                ServerHttpRequest modifiedRequest = request.mutate()
                        .header("X-User-Id", claims.getSubject())
                        .header("X-User-Name", claims.get("username", String.class))
                        .build();

                return chain.filter(exchange.mutate().request(modifiedRequest).build());

            } catch (Exception e) {
                return onError(exchange, "Invalid or expired token", HttpStatus.UNAUTHORIZED);
            }
        };
    }

    private boolean isPublicEndpoint(String path, String method) {
        if (path == null) return false;
        
        // Normalize path (remove query params for comparison)
        String normalizedPath = path.split("\\?")[0];
        
        // Auth endpoints (always public)
        if (normalizedPath.startsWith("/api/auth/login") ||
            normalizedPath.startsWith("/api/auth/refresh") ||
            normalizedPath.startsWith("/auth/login") ||
            normalizedPath.startsWith("/auth/refresh")) {
            return true;
        }
        
        // GET requests to projects, categories, certificates are public
        if ("GET".equals(method)) {
            if (normalizedPath.startsWith("/api/projects") ||
                normalizedPath.startsWith("/projects") ||
                normalizedPath.startsWith("/api/categories") ||
                normalizedPath.startsWith("/categories") ||
                normalizedPath.startsWith("/api/certificates") ||
                normalizedPath.startsWith("/certificates")) {
                return true;
            }
        }
        
        // POST /api/leads is public (contact form)
        if ("POST".equals(method) && 
            (normalizedPath.startsWith("/api/leads") || normalizedPath.startsWith("/leads"))) {
            return true;
        }
        
        // GET /api/admin/leads requires authentication (handled by JWT filter)
        // This method only checks public endpoints, so admin endpoints return false
        
        return false;
    }

    private Mono<Void> onError(ServerWebExchange exchange, String message, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().add("Content-Type", "application/json");
        return response.writeWith(
                Mono.just(response.bufferFactory().wrap(
                        ("{\"error\":\"" + message + "\"}").getBytes()
                ))
        );
    }

    public static class Config {
        // Configuration properties if needed
    }
}
