package com.ecotravel.smestajservice.controller

import com.ecotravel.smestajservice.dto.AvailabilityCreateDTO
import com.ecotravel.smestajservice.dto.AvailabilityResponseDTO
import com.ecotravel.smestajservice.security.RoleChecker
import com.ecotravel.smestajservice.service.AvailabilityCalendarService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/units/{unitId}/availability")
@CrossOrigin(origins = ["http://localhost:8080"])
class AvailabilityCalendarController(
    private val availabilityService: AvailabilityCalendarService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getBlockedDates(@PathVariable unitId: Int): ResponseEntity<List<AvailabilityResponseDTO>> =
        ResponseEntity.ok(availabilityService.getByUnitId(unitId))

    @PostMapping
    fun blockDates(
        @PathVariable unitId: Int,
        @Valid @RequestBody dto: AvailabilityCreateDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<AvailabilityResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(availabilityService.blockDates(unitId, dto))
    }

    @DeleteMapping("/{id}")
    fun unblockDates(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        availabilityService.unblockDates(id)
        return ResponseEntity.noContent().build()
    }
}
