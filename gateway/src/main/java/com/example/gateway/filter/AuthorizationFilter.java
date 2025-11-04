package com.example.gateway.filter;

import com.example.gateway.client.AuthorizationClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class AuthorizationFilter implements GatewayFilter {

    private final AuthorizationClient authorizationClient;

    public AuthorizationFilter(@Lazy AuthorizationClient authorizationClient) {
        this.authorizationClient = authorizationClient;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        try {
            // Extract headers
            String username = exchange.getRequest().getHeaders().getFirst("username");
            String password = exchange.getRequest().getHeaders().getFirst("password");
            String role = exchange.getRequest().getHeaders().getFirst("role");
            String method = exchange.getRequest().getMethod().name();
            String path = exchange.getRequest().getPath().toString();

            log.info("Authorization check - Username: {}, Role: {}, Method: {}, Path: {}",
                    username, role, method, path);

            // Validate that required headers are present
            if (username == null || password == null || role == null) {
                log.warn("Missing required headers");
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            // Call authorization service
            return Mono.fromCallable(() ->
                            authorizationClient.authorize(username, password, role, method, path))
                    .flatMap(authorized -> {
                        if (Boolean.TRUE.equals(authorized)) {
                            log.info("Authorization successful for user: {}", username);
                            return chain.filter(exchange);
                        } else {
                            log.warn("Authorization failed for user: {}", username);
                            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                            return exchange.getResponse().setComplete();
                        }
                    })
                    .onErrorResume(e -> {
                        log.error("Error during authorization: {}", e.getMessage(), e);
                        exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
                        return exchange.getResponse().setComplete();
                    });

        } catch (Exception e) {
            log.error("Unexpected error in authorization filter: {}", e.getMessage(), e);
            exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
            return exchange.getResponse().setComplete();
        }
    }
}