package infrastructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TraceIdFilterTest {

    @Test
    void shouldGenerateTraceIdWhenMissing() throws Exception {
        TraceIdFilter filter = new TraceIdFilter("booking-service", "booking-test-1");
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        String traceId = response.getHeader("X-Trace-Id");
        assertNotNull(traceId);
        assertFalse(traceId.isBlank());
        assertNotNull(response.getHeader("traceparent"));
        assertNotNull(response.getHeader("X-B3-SpanId"));
        verify(chain).doFilter(request, response);
        assertNull(MDC.get("traceId"));
        assertNull(MDC.get("spanId"));
    }

    @Test
    void shouldPropagateExistingTraceId() throws Exception {
        TraceIdFilter filter = new TraceIdFilter("booking-service", "booking-test-1");
        MockHttpServletRequest request = new MockHttpServletRequest();
        String existingTraceId = "test-trace-id";
        request.addHeader("X-Trace-Id", existingTraceId);
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertEquals(existingTraceId, response.getHeader("X-Trace-Id"));
    }

    @Test
    void shouldPreferW3cTraceparent() throws Exception {
        TraceIdFilter filter = new TraceIdFilter("booking-service", "booking-test-1");
        MockHttpServletRequest request = new MockHttpServletRequest();
        String traceparent = "00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01";
        request.addHeader("traceparent", traceparent);
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertEquals("4bf92f3577b34da6a3ce929d0e0e4736", response.getHeader("X-Trace-Id"));
        assertEquals("4bf92f3577b34da6a3ce929d0e0e4736", response.getHeader("X-B3-TraceId"));
        assertEquals("00f067aa0ba902b7", response.getHeader("X-B3-SpanId"));
        assertEquals(traceparent, response.getHeader("traceparent"));
    }

    @Test
    void shouldAcceptB3TraceHeaders() throws Exception {
        TraceIdFilter filter = new TraceIdFilter("booking-service", "booking-test-1");
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("X-B3-TraceId", "4bf92f3577b34da6a3ce929d0e0e4736");
        request.addHeader("X-B3-SpanId", "00f067aa0ba902b7");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertEquals("4bf92f3577b34da6a3ce929d0e0e4736", response.getHeader("X-Trace-Id"));
        assertEquals("00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01", response.getHeader("traceparent"));
    }
}
