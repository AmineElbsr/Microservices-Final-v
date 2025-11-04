package com.example.edgegateway;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class AuthFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Récupérer les headers
        String username = exchange.getRequest().getHeaders().getFirst("username");
        String password = exchange.getRequest().getHeaders().getFirst("password");
        String role = exchange.getRequest().getHeaders().getFirst("role");

        // Vérifier si les headers sont présents
        if (username == null || password == null || role == null) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // Exemple simple de validation statique
        if (!(username.equals("user1") && password.equals("user1pass") && role.equals("USER"))) {
            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
            return exchange.getResponse().setComplete();
        }

        // Continuer la chaîne de filtres (rediriger vers le microservice)
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -1; // Exécuter ce filtre en priorité
    }
}
