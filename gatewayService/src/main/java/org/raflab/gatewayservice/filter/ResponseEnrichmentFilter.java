package org.raflab.gatewayservice.filter;

import org.reactivestreams.Publisher;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class ResponseEnrichmentFilter implements GlobalFilter, Ordered {

    @Override
    public int getOrder() {
        return Integer.MAX_VALUE - 5; // ide zadnji
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = System.currentTimeMillis();
        ServerHttpResponse response = exchange.getResponse();

        response.beforeCommit(() -> {
            long elapsed = System.currentTimeMillis() - startTime;
            response.getHeaders().add("X-Processing-Time", elapsed + "ms");

            String ecoStatus = elapsed < 100 ? "eco" : "normal";
            response.getHeaders().add("X-Eco-Service-Status", ecoStatus);

            System.out.println("=== ResponseEnrichmentFilter ===");
            System.out.println("Processing time: " + elapsed + "ms");
            System.out.println("Headers added safely before commit!");

            return Mono.empty();
        });

        return chain.filter(exchange);
    }
}
