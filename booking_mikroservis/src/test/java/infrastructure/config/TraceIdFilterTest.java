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
        TraceIdFilter filter = new TraceIdFilter();
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        String traceId = response.getHeader("X-Trace-Id");
        assertNotNull(traceId);
        assertFalse(traceId.isBlank());
        verify(chain).doFilter(request, response);
        assertNull(MDC.get("traceId")); // Cleared after filter
    }

    @Test
    void shouldPropagateExistingTraceId() throws Exception {
        TraceIdFilter filter = new TraceIdFilter();
        MockHttpServletRequest request = new MockHttpServletRequest();
        String existingTraceId = "test-trace-id";
        request.addHeader("X-Trace-Id", existingTraceId);
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertEquals(existingTraceId, response.getHeader("X-Trace-Id"));
    }
}
