package com.ecotravel.odrzavanjeservice.client

import com.ecotravel.odrzavanjeservice.client.dto.AvailabilityDto
import com.ecotravel.odrzavanjeservice.client.dto.FacilityDto
import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.config.FeignConfig
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@FeignClient(
    name = "smestaj-service",
    url = "\${unit.service.url:http://localhost:8087}",
    configuration = [FeignConfig::class]
)
interface SmestajClient {

    @GetMapping("/api/units/{id}")
    fun getUnit(@PathVariable id: Int): UnitDto

    @GetMapping("/api/facilities/{id}")
    fun getFacility(@PathVariable id: Int): FacilityDto

    @GetMapping("/api/units/{unitId}/availability")
    fun getAvailability(@PathVariable unitId: Int): List<AvailabilityDto>
}
