package infrastructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.UUID;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(TraceIdFilter.class);
    private static final String TRACEPARENT_HEADER = "traceparent";
    private static final String TRACE_ID_HEADER = "X-Trace-Id";
    private static final String B3_TRACE_ID_HEADER = "X-B3-TraceId";
    private static final String B3_SPAN_ID_HEADER = "X-B3-SpanId";
    private static final String B3_SAMPLED_HEADER = "X-B3-Sampled";
    private static final SecureRandom RANDOM = new SecureRandom();

    private final String serviceName;
    private final String instanceId;

    public TraceIdFilter(
            @Value("${spring.application.name:booking-service}") String serviceName,
            @Value("${SERVICE_INSTANCE_ID:}") String configuredInstanceId
    ) {
        this.serviceName = serviceName;
        this.instanceId = configuredInstanceId == null || configuredInstanceId.isBlank()
                ? resolveHostname()
                : configuredInstanceId;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String traceparent = request.getHeader(TRACEPARENT_HEADER);
        String traceId = traceIdFromTraceparent(traceparent);
        String spanId = spanIdFromTraceparent(traceparent);

        if (traceId == null || traceId.isBlank() || spanId == null || spanId.isBlank()) {
            traceparent = null;
        }
        if (traceId == null || traceId.isBlank()) {
            traceId = firstPresent(request.getHeader(B3_TRACE_ID_HEADER), request.getHeader(TRACE_ID_HEADER));
        }
        if (traceId == null || traceId.isBlank()) {
            traceId = newTraceId();
        }
        if (spanId == null || spanId.isBlank()) {
            spanId = firstPresent(request.getHeader(B3_SPAN_ID_HEADER), newSpanId());
        }
        if (traceparent == null || traceparent.isBlank()) {
            traceparent = "00-" + normalizeTraceId(traceId) + "-" + normalizeSpanId(spanId) + "-01";
        }

        MDC.put("traceId", traceId);
        MDC.put("spanId", spanId);
        MDC.put("traceparent", traceparent);
        MDC.put("serviceName", serviceName);
        MDC.put("instanceId", instanceId);

        response.setHeader(TRACE_ID_HEADER, traceId);
        response.setHeader(B3_TRACE_ID_HEADER, traceId);
        response.setHeader(B3_SPAN_ID_HEADER, spanId);
        response.setHeader(B3_SAMPLED_HEADER, "1");
        response.setHeader(TRACEPARENT_HEADER, traceparent);

        long startedAt = System.currentTimeMillis();
        try {
            filterChain.doFilter(request, response);
        } finally {
            log.info(
                    "http_request method={} path={} status={} durationMs={}",
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    System.currentTimeMillis() - startedAt
            );
            MDC.remove("traceId");
            MDC.remove("spanId");
            MDC.remove("traceparent");
            MDC.remove("serviceName");
            MDC.remove("instanceId");
        }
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

    private static String firstPresent(String first, String fallback) {
        return first == null || first.isBlank() ? fallback : first;
    }

    private static String newTraceId() {
        return UUID.randomUUID().toString().replace("-", "").toLowerCase(Locale.ROOT);
    }

    private static String newSpanId() {
        return String.format("%016x", RANDOM.nextLong());
    }

    private static String normalizeTraceId(String traceId) {
        String normalized = sanitizeHex(traceId);
        if (normalized.isBlank()) {
            return newTraceId();
        }
        if (normalized.length() >= 32) {
            return normalized.substring(0, 32);
        }
        return String.format("%32s", normalized).replace(' ', '0');
    }

    private static String normalizeSpanId(String spanId) {
        String normalized = sanitizeHex(spanId);
        if (normalized.isBlank()) {
            return newSpanId();
        }
        if (normalized.length() >= 16) {
            return normalized.substring(0, 16);
        }
        return String.format("%16s", normalized).replace(' ', '0');
    }

    private static String sanitizeHex(String value) {
        return value.replaceAll("[^0-9a-fA-F]", "").toLowerCase(Locale.ROOT);
    }

    private static String resolveHostname() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            return "unknown-instance";
        }
    }
}
