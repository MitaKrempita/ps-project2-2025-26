package org.raf.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.stream.Stream;

@Component
public class FeignHeaderInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null)
            return;
        HttpServletRequest request = attrs.getRequest();

        Stream.of("X-Username", "X-User-Roles", "traceparent", "X-Trace-Id", "X-B3-TraceId", "X-B3-SpanId", "X-B3-Sampled")
                .forEach(h -> {
                    String v = request.getHeader(h);
                    if (v != null) {
                        template.header(h, v);
                    }
                });
    }
}
