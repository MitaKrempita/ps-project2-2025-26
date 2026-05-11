package org.raf.config;

import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.scope.refresh.RefreshScopeRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class RateLimiterRefreshListener {

    @Autowired
    private RateLimiterRegistry rateLimiterRegistry;

    @Autowired
    private Environment environment;

    @EventListener(RefreshScopeRefreshedEvent.class)
    public void onRefresh(RefreshScopeRefreshedEvent event) {
        updateRateLimiter("createAdventure", "resilience4j.ratelimiter.instances.createAdventure");
        updateRateLimiter("bookAdventure", "resilience4j.ratelimiter.instances.bookAdventure");
    }

    private void updateRateLimiter(String name, String configPath) {
        rateLimiterRegistry.find(name).ifPresent(rateLimiter -> {
            String limitKey = configPath + ".limit-for-period";
            String timeoutKey = configPath + ".timeout-duration";

            String limitStr = environment.getProperty(limitKey);
            if (limitStr != null) {
                int newLimit = Integer.parseInt(limitStr);
                rateLimiter.changeLimitForPeriod(newLimit);
                System.out.println(">>> REFRESH: RateLimiter [" + name + "] limit promenjen na: " + newLimit);
            }

            String timeoutStr = environment.getProperty(timeoutKey);
            if (timeoutStr != null) {
                try {
                    long timeoutMillis = Long.parseLong(timeoutStr.replaceAll("[^0-9]", ""));
                    rateLimiter.changeTimeoutDuration(Duration.ofMillis(timeoutMillis));
                } catch (Exception e) {
                    System.out.println(">>> Greška pri osvežavanju timeout-a za: " + name);
                }
            }
        });
    }
}
