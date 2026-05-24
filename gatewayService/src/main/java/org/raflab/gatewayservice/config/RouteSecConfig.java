package org.raflab.gatewayservice.config;

import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class RouteSecConfig {

    // Ordered list: most specific first
    private static final List<RouteRule> RULES = List.of(
            // Smestaj - units
            new RouteRule("GET",    "/api/units/",     List.of("ROLE_ADMIN", "ROLE_GUEST", "ROLE_HOST")),
            new RouteRule("POST",   "/api/units/",     List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PUT",    "/api/units/",     List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("DELETE", "/api/units/",     List.of("ROLE_ADMIN", "ROLE_HOST")),

            new RouteRule("DELETE", "/api/smestaj/",   List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PUT",    "/api/smestaj/",   List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("POST",   "/api/smestaj/",   List.of("ROLE_ADMIN", "ROLE_HOST")),

            // Odrzavanje - work orders
            new RouteRule("GET",    "/api/work-orders/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("POST",   "/api/work-orders/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PATCH",  "/api/work-orders/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("DELETE", "/api/work-orders/", List.of("ROLE_ADMIN")),

            // Odrzavanje - maintenance tasks
            new RouteRule("GET",    "/api/maintenance-tasks/",  List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("POST",   "/api/maintenance-tasks/",  List.of("ROLE_ADMIN")),
            new RouteRule("PUT",    "/api/maintenance-tasks/",  List.of("ROLE_ADMIN")),
            new RouteRule("DELETE", "/api/maintenance-tasks/",  List.of("ROLE_ADMIN")),

            // Odrzavanje - maintenance logs
            new RouteRule("GET",    "/api/maintenance-logs/",   List.of("ROLE_ADMIN", "ROLE_HOST")),

            // Odrzavanje - planning
            new RouteRule("POST",   "/api/planning/",           List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("GET",    "/api/planning/",           List.of("ROLE_ADMIN", "ROLE_HOST")),

            // Odrzavanje - workers
            new RouteRule("GET",    "/api/workers/",    List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("POST",   "/api/workers/",    List.of("ROLE_ADMIN")),
            new RouteRule("PUT",    "/api/workers/",    List.of("ROLE_ADMIN")),
            new RouteRule("DELETE", "/api/workers/",    List.of("ROLE_ADMIN")),

            // Smestaj - facilities
            new RouteRule("GET",    "/api/facilities/", List.of("ROLE_ADMIN", "ROLE_GUEST", "ROLE_HOST")),
            new RouteRule("POST",   "/api/facilities/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PUT",    "/api/facilities/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("DELETE", "/api/facilities/", List.of("ROLE_ADMIN", "ROLE_HOST")),

            new RouteRule("DELETE", "/api/bookings/",  List.of("ROLE_ADMIN")),
            new RouteRule("POST",   "/api/bookings/",  List.of("ROLE_ADMIN", "ROLE_HOST", "ROLE_GUEST")),
            new RouteRule("GET",    "/api/bookings/",  List.of("ROLE_ADMIN", "ROLE_HOST", "ROLE_GUEST")),
            new RouteRule("PUT",    "/api/bookings/",  List.of("ROLE_ADMIN", "ROLE_HOST")),

            new RouteRule("GET",    "/api/booking-status-logs/",     List.of("ROLE_ADMIN", "ROLE_HOST")),

            new RouteRule("POST",   "/api/cancellation-policies/",   List.of("ROLE_ADMIN")),
            new RouteRule("GET",    "/api/cancellation-policies/",   List.of("ROLE_ADMIN", "ROLE_HOST", "ROLE_GUEST")),

            new RouteRule("POST",   "/api/guests/",    List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("GET",    "/api/guests/",    List.of("ROLE_ADMIN", "ROLE_HOST")),

            
            // Finances - transactions
            new RouteRule("POST",   "/api/transactions/",    List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("GET",    "/api/transactions/",    List.of("ROLE_ADMIN", "ROLE_HOST")),

            // Finances - invoices
            new RouteRule("POST",   "/api/invoices/",        List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("GET",    "/api/invoices/",        List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PATCH",  "/api/invoices/",        List.of("ROLE_ADMIN", "ROLE_HOST")),

            // Finances - payment methods
            new RouteRule("POST",   "/api/payment-methods/", List.of("ROLE_ADMIN")),
            new RouteRule("GET",    "/api/payment-methods/", List.of("ROLE_ADMIN", "ROLE_HOST")),
            new RouteRule("PATCH",  "/api/payment-methods/", List.of("ROLE_ADMIN")),

            // Finances - tax rates
            new RouteRule("POST",   "/api/tax-rates/",       List.of("ROLE_ADMIN")),

            new RouteRule("POST",   "/api/adventures/",List.of("ROLE_ADMIN", "ROLE_GUIDE")),
            new RouteRule(null,     "/",               List.of("ROLE_ADMIN","ROLE_GUEST","ROLE_GUIDE","ROLE_HOST","ROLE_SUPPORT"))
    );

    public boolean isAllowed(String method, String path, List<String> userRoles) {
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
            boolean pathMatch = p.startsWith(pathPrefix);
            return methodMatch && pathMatch;
        }
        List<String> getAllowedRoles() { return allowedRoles; }
    }
}
