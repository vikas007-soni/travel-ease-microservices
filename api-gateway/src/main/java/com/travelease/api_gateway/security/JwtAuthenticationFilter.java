package com.travelease.api_gateway.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // ✅ Allow login API
        if (path.contains("/auth")) {
            return chain.filter(exchange);
        }

        // ✅ Get Authorization header
        String header = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        if (header == null || !header.startsWith("Bearer ")) {
            return Mono.error(new RuntimeException("Missing Authorization Header"));
        }

        String token = header.substring(7);

        if (!jwtUtil.validateToken(token)) {
            return Mono.error(new RuntimeException("Invalid JWT Token"));
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -1; // high priority
    }
}