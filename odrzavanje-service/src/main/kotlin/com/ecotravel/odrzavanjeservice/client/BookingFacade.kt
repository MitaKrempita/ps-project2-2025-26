package com.ecotravel.odrzavanjeservice.client

import com.ecotravel.odrzavanjeservice.client.dto.BookingDto
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker
import io.github.resilience4j.retry.annotation.Retry
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.time.LocalDate

data class BookingLookupResult(
    val bookings: List<BookingDto>,
    val degraded: Boolean
)

@Component
class BookingFacade(
    private val bookingClient: BookingClient
) {

    private val log = LoggerFactory.getLogger(BookingFacade::class.java)

    @CircuitBreaker(name = "bookingCb")
    @Retry(name = "bookingRetry", fallbackMethod = "findForUnitFallback")
    fun findForUnit(unitId: Int, from: LocalDate, to: LocalDate): BookingLookupResult {
        val list = bookingClient.findBookings(unitId, from.toString(), to.toString(), null)
        return BookingLookupResult(list, degraded = false)
    }

    private fun findForUnitFallback(unitId: Int, from: LocalDate, to: LocalDate, ex: Throwable): BookingLookupResult {
        log.warn("Fallback findForUnit(unitId={}), uzrok: {}", unitId, ex.javaClass.simpleName)
        return BookingLookupResult(emptyList(), degraded = true)
    }
}
