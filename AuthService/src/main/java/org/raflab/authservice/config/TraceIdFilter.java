package org.raflab.authservice.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TraceIdFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(TraceIdFilter.class);
    private static final String TRACEPARENT_HEADER = "traceparent";
    private static final String LEGACY_TRACE_HEADER = "X-Trace-Id";
    private static final String B3_TRACE_HEADER = "X-B3-TraceId";
    private static final String B3_SPAN_HEADER = "X-B3-SpanId";
    private static final String B3_SAMPLED_HEADER = "X-B3-Sampled";

    private final String serviceName;
    private final String instanceId;

    public TraceIdFilter(
            @Value("${spring.application.name:auth-service}") String serviceName,
            @Value("${HOSTNAME:${COMPUTERNAME:local}}") String instanceId) {
        this.serviceName = serviceName;
        this.instanceId = instanceId;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        long start = System.currentTimeMillis();
        String traceparent = request.getHeader(TRACEPARENT_HEADER);
        String traceId = traceIdFromTraceparent(traceparent);
        String spanId = spanIdFromTraceparent(traceparent);

        if (traceId == null) {
            traceId = firstHeader(request, B3_TRACE_HEADER, LEGACY_TRACE_HEADER);
        }
        if (spanId == null) {
            spanId = request.getHeader(B3_SPAN_HEADER);
        }
        if (traceId == null || traceId.isBlank()) {
            traceId = newTraceId();
        }
        if (spanId == null || spanId.isBlank()) {
            spanId = newSpanId();
        }

        traceId = normalizeTraceId(traceId);
        spanId = normalizeSpanId(spanId);
        traceparent = "00-" + traceId + "-" + spanId + "-01";

        MDC.put("serviceName", serviceName);
        MDC.put("instanceId", instanceId);
        MDC.put("traceId", traceId);
        MDC.put("spanId", spanId);
        MDC.put("traceparent", traceparent);

        response.setHeader(TRACEPARENT_HEADER, traceparent);
        response.setHeader(LEGACY_TRACE_HEADER, traceId);
        response.setHeader(B3_TRACE_HEADER, traceId);
        response.setHeader(B3_SPAN_HEADER, spanId);
        response.setHeader(B3_SAMPLED_HEADER, "1");

        try {
            filterChain.doFilter(request, response);
        } finally {
            log.info("http_request method={} path={} status={} durationMs={}",
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    System.currentTimeMillis() - start);
            MDC.clear();
        }
    }

    private static String firstHeader(HttpServletRequest request, String... names) {
        for (String name : names) {
            String value = request.getHeader(name);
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
        return normalized.matches("[0-9a-f]{32}") ? normalized : newTraceId();
    }

    private static String normalizeSpanId(String spanId) {
        String normalized = spanId.replace("-", "").toLowerCase();
        return normalized.matches("[0-9a-f]{16}") ? normalized : newSpanId();
    }
}
