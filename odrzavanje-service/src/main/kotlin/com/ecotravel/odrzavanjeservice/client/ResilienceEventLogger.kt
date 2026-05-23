package com.ecotravel.odrzavanjeservice.client

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry
import io.github.resilience4j.retry.RetryRegistry
import jakarta.annotation.PostConstruct
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class ResilienceEventLogger(
    private val circuitBreakerRegistry: CircuitBreakerRegistry,
    private val retryRegistry: RetryRegistry
) {

    private val log = LoggerFactory.getLogger(ResilienceEventLogger::class.java)

    @PostConstruct
    fun register() {
        circuitBreakerRegistry.getAllCircuitBreakers().forEach { cb ->
            cb.eventPublisher.onStateTransition { event ->
                log.info(
                    "[CB {}] tranzicija stanja {} -> {}",
                    event.circuitBreakerName,
                    event.stateTransition.fromState,
                    event.stateTransition.toState
                )
            }
            cb.eventPublisher.onCallNotPermitted { event ->
                log.warn("[CB {}] poziv odbijen (osigurac OPEN)", event.circuitBreakerName)
            }
        }

        retryRegistry.allRetries.forEach { retry ->
            retry.eventPublisher.onRetry { event ->
                log.info(
                    "[Retry {}] pokusaj #{}, uzrok: {}",
                    event.name,
                    event.numberOfRetryAttempts,
                    event.lastThrowable?.javaClass?.simpleName
                )
            }
        }
    }
}
