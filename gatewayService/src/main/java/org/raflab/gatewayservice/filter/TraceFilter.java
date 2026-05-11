package org.raflab.gatewayservice.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class TraceFilter implements GlobalFilter, Ordered {

    public static final String TRACE_HEADER  = "X-B3-TraceId";
    public static final String SPAN_HEADER   = "X-B3-SpanId";
    public static final String SAMPLE_HEADER = "X-B3-Sampled";

    @Override
    public int getOrder() { return -100; }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String traceId = exchange.getRequest().getHeaders().getFirst(TRACE_HEADER);

        if (traceId == null || traceId.isBlank()) {
            traceId = UUID.randomUUID().toString().replace("-", ""); // 32-char hex
        }

        //gateway pravi novi traceId
        String spanId = Long.toHexString(UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE);

        final String finalTraceId = traceId;

        //trebaju nam ova 3 headera da bi svi koji su na jednoj putanji imali isti traceId
        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header(TRACE_HEADER,  finalTraceId)
                .header(SPAN_HEADER,   spanId)
                .header(SAMPLE_HEADER, "1")
                .build();

        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(mutatedRequest)
                .build();

        // Return traceId on the response so the client can correlate logs
        mutatedExchange.getResponse().getHeaders().add(TRACE_HEADER, finalTraceId);

        return chain.filter(mutatedExchange);
    }
}