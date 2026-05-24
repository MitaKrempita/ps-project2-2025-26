package org.raflab.gatewayservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${auth.service.url:http://localhost:8085}")
    private String authServiceUrl;

    @Bean
    public WebClient webClient() {
        return WebClient.builder().baseUrl(authServiceUrl).build();
    }
}
