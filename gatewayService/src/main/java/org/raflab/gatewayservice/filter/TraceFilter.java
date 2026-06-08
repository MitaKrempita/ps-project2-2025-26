package org.raflab.gatewayservice.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger log = LoggerFactory.getLogger(TraceFilter.class);

    public static final String TRACEPARENT_HEADER = "traceparent";
    public static final String LEGACY_TRACE_HEADER = "X-Trace-Id";
    public static final String TRACE_HEADER  = "X-B3-TraceId";
    public static final String SPAN_HEADER   = "X-B3-SpanId";
    public static final String SAMPLE_HEADER = "X-B3-Sampled";

    @Override
    public int getOrder() { return -100; }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String incomingTraceparent = exchange.getRequest().getHeaders().getFirst(TRACEPARENT_HEADER);
        String traceId = traceIdFromTraceparent(incomingTraceparent);
        String spanId = spanIdFromTraceparent(incomingTraceparent);

        if (traceId == null) {
            traceId = firstHeader(exchange, TRACE_HEADER, LEGACY_TRACE_HEADER);
        }
        if (spanId == null) {
            spanId = exchange.getRequest().getHeaders().getFirst(SPAN_HEADER);
        }
        if (traceId == null || traceId.isBlank()) {
            traceId = newTraceId();
        }
        if (spanId == null || spanId.isBlank()) {
            spanId = newSpanId();
        }

        String finalTraceId = normalizeTraceId(traceId);
        String finalSpanId = normalizeSpanId(spanId);
        String traceparent = "00-" + finalTraceId + "-" + finalSpanId + "-01";

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .headers(headers -> {
                    headers.set(TRACEPARENT_HEADER, traceparent);
                    headers.set(LEGACY_TRACE_HEADER, finalTraceId);
                    headers.set(TRACE_HEADER, finalTraceId);
                    headers.set(SPAN_HEADER, finalSpanId);
                    headers.set(SAMPLE_HEADER, "1");
                })
                .build();

        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(mutatedRequest)
                .build();

        long start = System.currentTimeMillis();
        mutatedExchange.getResponse().beforeCommit(() -> {
            mutatedExchange.getResponse().getHeaders().set(TRACEPARENT_HEADER, traceparent);
            mutatedExchange.getResponse().getHeaders().set(LEGACY_TRACE_HEADER, finalTraceId);
            mutatedExchange.getResponse().getHeaders().set(TRACE_HEADER, finalTraceId);
            mutatedExchange.getResponse().getHeaders().set(SPAN_HEADER, finalSpanId);
            mutatedExchange.getResponse().getHeaders().set(SAMPLE_HEADER, "1");
            return Mono.empty();
        });

        return chain.filter(mutatedExchange)
                .doFinally(signalType -> log.info(
                        "http_request method={} path={} status={} durationMs={} traceId={} spanId={}",
                        exchange.getRequest().getMethod(),
                        exchange.getRequest().getURI().getPath(),
                        statusCode(mutatedExchange),
                        System.currentTimeMillis() - start,
                        finalTraceId,
                        finalSpanId
                ));
    }

    private static String firstHeader(ServerWebExchange exchange, String... names) {
        for (String name : names) {
            String value = exchange.getRequest().getHeaders().getFirst(name);
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }

    private static String traceIdFromTraceparent(String traceparent) {
        if (traceparent == null || traceparent.isBlank()) {
            return null;
        }
        String[] parts = traceparent.split("-");
        return parts.length >= 4 ? parts[1] : null;
    }

    private static String spanIdFromTraceparent(String traceparent) {
        if (traceparent == null || traceparent.isBlank()) {
            return null;
        }
        String[] parts = traceparent.split("-");
        return parts.length >= 4 ? parts[2] : null;
    }

    private static String newTraceId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private static String newSpanId() {
        return newTraceId().substring(0, 16);
    }

    private static String normalizeTraceId(String traceId) {
        String normalized = traceId.replace("-", "").toLowerCase();
        if (!normalized.matches("[0-9a-f]{32}")) {
            return newTraceId();
        }
        return normalized;
    }

    private static String normalizeSpanId(String spanId) {
        String normalized = spanId.replace("-", "").toLowerCase();
        if (!normalized.matches("[0-9a-f]{16}")) {
            return newSpanId();
        }
        return normalized;
    }

    private static String statusCode(ServerWebExchange exchange) {
        return exchange.getResponse().getStatusCode() == null
                ? "UNKNOWN"
                : exchange.getResponse().getStatusCode().toString();
    }
}
