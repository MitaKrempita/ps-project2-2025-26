package org.raflab.gatewayservice.config;

import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class RouteSecConfig {

    // Ordered list: most specific first
    private static final List<RouteRule> RULES = List.of(

            new RouteRule("POST",   "/api/adventures/",List.of("ROLE_ADMIN", "ROLE_GUIDE")),
            new RouteRule(null,     "/",               List.of("ROLE_ADMIN","ROLE_GUEST","ROLE_GUIDE","ROLE_HOST","ROLE_SUPPORT"))
    );

    public boolean isAllowed(String method, String path, List<String> userRoles) {
        if ("GET".equals(method) && (path.startsWith("/api/adventures") || path.startsWith("/api/guides"))) {
            return true;
        }
        for (RouteRule rule : RULES) {
            if (rule.matches(method, path)) {
                return rule.getAllowedRoles().stream().anyMatch(userRoles::contains);
            }
        }
        return false;
    }

    record RouteRule(String method, String pathPrefix, List<String> allowedRoles) {
        boolean matches(String m, String p) {
            boolean methodMatch = method == null || method.equals(m);
            String normalizedPrefix = pathPrefix.endsWith("/")
                    ? pathPrefix.substring(0, pathPrefix.length() - 1)
                    : pathPrefix;
            boolean pathMatch = p.equals(normalizedPrefix) || p.startsWith(pathPrefix);
            return methodMatch && pathMatch;
        }
        List<String> getAllowedRoles() { return allowedRoles; }
    }
}
