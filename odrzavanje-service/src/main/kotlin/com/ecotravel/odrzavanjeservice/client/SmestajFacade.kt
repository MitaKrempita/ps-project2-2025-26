package com.ecotravel.odrzavanjeservice.client

import com.ecotravel.odrzavanjeservice.client.dto.AvailabilityDto
import com.ecotravel.odrzavanjeservice.client.dto.FacilityDto
import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker
import io.github.resilience4j.retry.annotation.Retry
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class SmestajFacade(
    private val smestajClient: SmestajClient
) {

    private val log = LoggerFactory.getLogger(SmestajFacade::class.java)

    @CircuitBreaker(name = "smestajCb")
    @Retry(name = "smestajRetry", fallbackMethod = "fetchUnitFallback")
    fun fetchUnit(unitId: Int): UnitDto {
        log.debug("Pozivam smestaj-service GET /units/{}", unitId)
        return smestajClient.getUnit(unitId)
    }

    private fun fetchUnitFallback(unitId: Int, ex: Throwable): UnitDto {
        log.warn("Fallback fetchUnit(unitId={}), uzrok: {}", unitId, ex.javaClass.simpleName)
        return UnitDto(id = unitId, degraded = true)
    }

    @CircuitBreaker(name = "smestajCb")
    @Retry(name = "smestajRetry", fallbackMethod = "fetchFacilityFallback")
    fun fetchFacility(facilityId: Int): FacilityDto {
        log.debug("Pozivam smestaj-service GET /facilities/{}", facilityId)
        return smestajClient.getFacility(facilityId)
    }

    private fun fetchFacilityFallback(facilityId: Int, ex: Throwable): FacilityDto {
        log.warn("Fallback fetchFacility(facilityId={}), uzrok: {}", facilityId, ex.javaClass.simpleName)
        return FacilityDto(id = facilityId, degraded = true)
    }

    @CircuitBreaker(name = "smestajCb")
    @Retry(name = "smestajRetry", fallbackMethod = "fetchAvailabilityFallback")
    fun fetchAvailability(unitId: Int): List<AvailabilityDto> {
        log.debug("Pozivam smestaj-service GET /units/{}/availability", unitId)
        return smestajClient.getAvailability(unitId)
    }

    private fun fetchAvailabilityFallback(unitId: Int, ex: Throwable): List<AvailabilityDto> {
        log.warn("Fallback fetchAvailability(unitId={}), uzrok: {}", unitId, ex.javaClass.simpleName)
        return listOf(AvailabilityDto(unitId = unitId, degraded = true))
    }

    fun isPeriodBlocked(unitId: Int, from: LocalDate, to: LocalDate): Boolean {
        val blocked = fetchAvailability(unitId)
        if (blocked.any { it.degraded }) return true
        return blocked.any { entry ->
            val start = entry.startDate ?: return@any false
            val end = entry.endDate ?: return@any false
            !(to.isBefore(start) || from.isAfter(end))
        }
    }
}
