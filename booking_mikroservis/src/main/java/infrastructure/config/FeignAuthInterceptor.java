package infrastructure.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class FeignAuthInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate template) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            template.header("X-API-KEY", request.getHeader("X-API-KEY"));

            String userRole = request.getHeader("X-User-Roles");
            if (userRole == null || userRole.isBlank()) {
                userRole = request.getHeader("X-User-Role");
            }
            template.header("X-User-Role", userRole);
            template.header("X-User-Roles", userRole);
            template.header("X-Authenticated-User", request.getHeader("X-Authenticated-User"));
        }
        template.header("X-Trace-Id", MDC.get("traceId"));
        template.header("traceparent", MDC.get("traceparent"));
        template.header("X-B3-TraceId", MDC.get("traceId"));
        template.header("X-B3-SpanId", MDC.get("spanId"));
        template.header("X-B3-Sampled", "1");
    }
}
