package com.ecotravel.odrzavanjeservice.client

import com.ecotravel.odrzavanjeservice.client.dto.BookingDto
import com.ecotravel.odrzavanjeservice.config.FeignConfig
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(
    name = "booking-client",
    url = "\${booking.service.url:http://localhost:8082}",
    configuration = [FeignConfig::class]
)
interface BookingClient {

    @GetMapping("/api/bookings")
    fun findBookings(
        @RequestParam("unitId", required = false) unitId: Int?,
        @RequestParam("from", required = false) from: String?,
        @RequestParam("to", required = false) to: String?,
        @RequestParam("status", required = false) status: String?
    ): List<BookingDto>
}
