package org.raflab.gatewayservice.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class ResponseEnrichmentFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(ResponseEnrichmentFilter.class);

    @Override
    public int getOrder() {
        return Integer.MAX_VALUE - 5;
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
            log.info("response_enrichment durationMs={} ecoStatus={}", elapsed, ecoStatus);

            return Mono.empty();
        });

        return chain.filter(exchange);
    }
}
